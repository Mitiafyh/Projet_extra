import json
import os
from pathlib import Path
import pika

from main import BASE_CDN_DIR, BASE_PATIENT_URL, build_qr_jpg

RABBIT_HOST = os.getenv("RABBIT_HOST", "localhost")
RABBIT_PORT = int(os.getenv("RABBIT_PORT", "5672"))
QUEUE_NAME = os.getenv("RABBIT_QUEUE", "patient.qrcode.queue")
CDN_DIR = Path(BASE_CDN_DIR)
PATIENT_URL = str(BASE_PATIENT_URL).rstrip("/")


def extract_id(body: bytes):
    raw = body.decode("utf-8").strip()
    if not raw:
        return None
    try:
        data = json.loads(raw)
        if isinstance(data, dict):
            for key in ("id", "idPatient", "patientId"):
                if data.get(key) is not None and str(data.get(key)).strip():
                    return str(data.get(key)).strip()
        if isinstance(data, (int, str)) and str(data).strip():
            return str(data).strip()
    except json.JSONDecodeError:
        return raw
    return None


def on_message(ch, method, properties, body: bytes) -> None:
    patient_id = extract_id(body)
    if patient_id is None:
        print(f"Message ignoré (ID absent) : {body!r}", flush=True)
        ch.basic_ack(delivery_tag=method.delivery_tag)
        return

    qr_file = CDN_DIR / patient_id / "qrcode" / f"{patient_id}-qrcode.jpg"
    qr_content = f"{PATIENT_URL}/{patient_id}/"

    try:
        build_qr_jpg(qr_content, qr_file)
        print(f"QR généré via RabbitMQ : {qr_file} -> {qr_content}", flush=True)
        ch.basic_ack(delivery_tag=method.delivery_tag)
    except Exception as exc:
        print(f"Erreur traitement patient {patient_id} : {exc}", flush=True)
        ch.basic_nack(delivery_tag=method.delivery_tag, requeue=True)


def main() -> None:
    params = pika.ConnectionParameters(
        host=RABBIT_HOST,
        port=RABBIT_PORT,
        heartbeat=60,
    )
    connection = pika.BlockingConnection(params)
    channel = connection.channel()

    channel.queue_declare(queue=QUEUE_NAME, durable=True)
    channel.basic_qos(prefetch_count=1)
    channel.basic_consume(queue=QUEUE_NAME, on_message_callback=on_message)

    print(f"En attente de messages sur '{QUEUE_NAME}' ({RABBIT_HOST}:{RABBIT_PORT})...", flush=True)
    try:
        channel.start_consuming()
    except KeyboardInterrupt:
        print("\nArrêt du consumer.", flush=True)
    finally:
        try:
            if channel.is_open:
                channel.stop_consuming()
                channel.close()
        except Exception:
            pass
        try:
            if connection.is_open:
                connection.close()
        except Exception:
            pass


if __name__ == "__main__":
    main()
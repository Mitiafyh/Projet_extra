import os
from pathlib import Path
import qrcode
import requests

API_HOST = os.getenv("API_HOST", "localhost")
API_PORT = os.getenv("API_PORT", "8080")
API_CONTEXT = os.getenv("API_CONTEXT", "/Projet_extra")
API_ROUTE = os.getenv("API_ROUTE", "/allPatient")

CDN_HOST = os.getenv("CDN_HOST", "localhost")
CDN_PORT = os.getenv("CDN_PORT", "77")
CDN_PATH_PREFIX = os.getenv("CDN_PATH_PREFIX", "/patient")
CDN_STORAGE_DIR = os.getenv("CDN_STORAGE_DIR", "/usr/local/cdn/patient")

API_URL = f"http://{API_HOST}:{API_PORT}{API_CONTEXT}{API_ROUTE}"
BASE_CDN_DIR = Path(CDN_STORAGE_DIR)
BASE_PATIENT_URL = f"http://{CDN_HOST}:{CDN_PORT}{CDN_PATH_PREFIX}"

# API_URL = "http://localhost:8080/Projet_extra/allPatient"  
# BASE_CDN_DIR = Path("/usr/local/cdn/patient")
# BASE_PATIENT_URL = "http://localhost:77/patient"


def extract_patients(payload):
    if isinstance(payload, list):
        return payload
    if isinstance(payload, dict):
        for key in ("patients", "data", "items", "content"):
            if isinstance(payload.get(key), list):
                return payload[key]
    raise ValueError("Format JSON inattendu pour la liste des patients.")


def build_qr_jpg(content: str, output_path: Path) -> None:
    output_path.parent.mkdir(parents=True, exist_ok=True)

    qr = qrcode.QRCode(
        version=1,
        error_correction=qrcode.constants.ERROR_CORRECT_M,
        box_size=10,
        border=4,
    )
    qr.add_data(content)
    qr.make(fit=True)

    img = qr.make_image(fill_color="black", back_color="white").convert("RGB")
    img.save(output_path, format="JPEG", quality=90)


def main() -> None:
    response = requests.get(API_URL, timeout=15)
    response.raise_for_status()

    patients = extract_patients(response.json())

    generated = 0
    skipped = 0

    for patient in patients:
        patient_id = patient.get("id")
        if patient_id is None:
            continue

        qr_file = BASE_CDN_DIR / str(patient_id) / "qrcode" / f"{patient_id}-qrcode.jpg"
        if qr_file.exists():
            skipped += 1
            continue

        qr_content = f"{BASE_PATIENT_URL}/{patient_id}/"
        build_qr_jpg(qr_content, qr_file)
        generated += 1
        print(f"Généré : {qr_file} -> {qr_content}")

    print(f"Terminé : {generated} généré(s), {skipped} déjà existant(s).")


if __name__ == "__main__":
    main()
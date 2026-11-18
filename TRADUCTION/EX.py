"""
Derja (Tunisian Arabic) -> French using Gemini only.

Setup:
    pip install google-genai

Run:
    python derja_gemini.py

 The script reads GEMINI_API_KEY from your environment or a local .env file.
If it isn't set, it asks you to type it (the key stays hidden and is never saved).
"""

import os
from getpass import getpass
from google import genai

MODEL = "gemini-3.8-flash"

def load_dotenv(path: str = ".env") -> None:
    """Load KEY=value entries from .env without overriding existing variables."""
    try:
        with open(path, encoding="utf-8") as env_file:
            for line in env_file:
                line = line.strip()
                if not line or line.startswith("#") or "=" not in line:
                    continue
                name, value = line.split("=", 1)
                name = name.strip()
                value = value.strip().strip("\"'")
                if name and name not in os.environ:
                    os.environ[name] = value
    except FileNotFoundError:
        pass


load_dotenv()
api_key = os.environ.get("GEMINI_API_KEY") or getpass("Paste your Gemini API key (hidden): ")
client = genai.Client(api_key=api_key)


def derja_to_french(text: str, context: str = "casual chat") -> str:
    prompt = (
        "Translate this Tunisian Arabic (Derja) text into natural French.\n"
        f"Context: {context}.\n"
        "The text may be in Arabic script or Latin letters (Arabizi).\n"
        "Return only the French translation, nothing else.\n\n"
        f"Derja text:\n{text}"
    )
    response = client.models.generate_content(model=MODEL, contents=prompt)
    return response.text.strip()


if __name__ == "__main__":
    print("Type or paste Derja text (empty line to quit).")
    while True:
        text = input("\nDerja: ").strip()
        if not text:
            break
        try:
            print("French:", derja_to_french(text))
        except Exception as e:
            print("Error:", e)

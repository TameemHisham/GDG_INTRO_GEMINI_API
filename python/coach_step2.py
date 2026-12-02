# Step 2: set the coach's personality with a system instruction
from google import genai
from google.genai import types
from dotenv import load_dotenv

load_dotenv()  # copies the key from .env into the environment
MODEL = "gemini-3.8-flash"
client = genai.Client()

COACH = """You are a friendly technical interview coach.
Ask one DSA question at a time. Keep feedback short."""

response = client.models.generate_content(
    model=MODEL,
    contents="Start the interview.",
    config=types.GenerateContentConfig(system_instruction=COACH)
)
print(response.text)

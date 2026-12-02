# Step 3 (final): add memory with a chat session
from google import genai
from google.genai import types
from dotenv import load_dotenv

load_dotenv()  # copies the key from .env into the environment
MODEL = "gemini-3.8-flash"
client = genai.Client()

COACH = """You are a friendly technical interview coach.
Ask one DSA question at a time. Keep feedback short."""

chat = client.chats.create(
    model=MODEL,
    config=types.GenerateContentConfig(system_instruction=COACH)
)

print("Coach:", chat.send_message("Start the interview.").text)

while True:
    answer = input("You: ")
    if answer.lower() in ("quit", "exit"):
        break
    reply = chat.send_message(answer)
    print("Coach:", reply.text)

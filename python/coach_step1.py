# Step 1: make the first call
from google import genai
from dotenv import load_dotenv

load_dotenv()  # copies the key from .env into the environment
MODEL = "gemini-3.8-flash"
client = genai.Client()

response = client.models.generate_content(
    model=MODEL,
    contents="Ask me one easy DSA interview question."
)
print(response.text)

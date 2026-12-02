from dotenv import load_dotenv
import os
from google import genai

load_dotenv()

GEMINI_API_KEY = os.getenv("GEMINI_API_KEY")

client = genai.Client(api_key=GEMINI_API_KEY)


def main():
    res = client.models.generate_content(
        # model="gemini-3.8-flash", contents="What is an API? answer in one line"
        # {
        #     "error": {
        #         "code": 503,
        #         "message": "This model is currently experiencing high demand. Spikes in demand are usually temporary. Please try again later.",
        #         "status": "UNAVAILABLE",
        #     }
        # }
        model="gemini-3.5-flash-lite",
        contents="What is an API? answer in one line",
    )
    # print(res)  # returns the Object
    print(res.text)


if __name__ == "__main__":
    main()

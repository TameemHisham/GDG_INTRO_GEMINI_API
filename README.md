# GDG Intro to Gemini API

Workshop code for getting started with the Google Gemini API — examples in Python, JavaScript, and Java.

## What's inside

| Folder | Stack |
|--------|-------|
| `python/` | Python + `google-genai` SDK |
| `javascript/` | Node.js ES modules |
| `java/` | Java + Maven |

Each folder has the same progression:

- **hello** — basic prompt/response
- **coach_step1** — system instructions
- **coach_step2** — multi-turn chat
- **coach** — full interview coach with memory

## Quick start (Python)

**Prerequisites:** Python 3.10+, [uv](https://docs.astral.sh/uv/)

```bash
cd python
cp .env.example .env        # add your GEMINI_API_KEY
uv sync
uv run hello.py
```

## Get a Gemini API key

[https://aistudio.google.com/apikey](https://aistudio.google.com/apikey)

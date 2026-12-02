import "dotenv/config"; // loads .env
import { GoogleGenAI } from "@google/genai";

// Reads GEMINI_API_KEY loaded from .env
const ai = new GoogleGenAI({});

const response = await ai.models.generateContent({
  model: "gemini-3.8-flash",
  contents: "What is an API? Answer in one line.",
});
console.log(response.text);

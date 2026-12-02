// Step 1: make the first call
import "dotenv/config"; // loads .env
import { GoogleGenAI } from "@google/genai";

const MODEL = "gemini-3.8-flash";
const ai = new GoogleGenAI({});

const response = await ai.models.generateContent({
  model: MODEL,
  contents: "Ask me one easy DSA interview question."
});
console.log(response.text);

// Step 2: set the coach's personality with a system instruction
import "dotenv/config"; // loads .env
import { GoogleGenAI } from "@google/genai";

const MODEL = "gemini-3.8-flash";
const ai = new GoogleGenAI({});

const COACH = `You are a friendly technical interview coach.
Ask one DSA question at a time. Keep feedback short.`;

const response = await ai.models.generateContent({
  model: MODEL,
  contents: "Start the interview.",
  config: { systemInstruction: COACH }
});
console.log(response.text);

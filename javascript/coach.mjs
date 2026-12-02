// Step 3: memory with a chat session (type quit to stop)
import "dotenv/config"; // loads .env
import { GoogleGenAI } from "@google/genai";
import readline from "node:readline/promises";

const MODEL = "gemini-3.8-flash";
const ai = new GoogleGenAI({});

const COACH = `You are a friendly technical interview coach.
Ask one DSA question at a time. Keep feedback short.`;

const chat = ai.chats.create({
  model: MODEL,
  config: { systemInstruction: COACH }
});

const first = await chat.sendMessage({ message: "Start the interview." });
console.log("Coach:", first.text);

const rl = readline.createInterface({ input: process.stdin, output: process.stdout });
while (true) {
  const answer = await rl.question("You: ");
  if (["quit", "exit"].includes(answer.trim().toLowerCase())) break;
  const reply = await chat.sendMessage({ message: answer });
  console.log("Coach:", reply.text);
}
rl.close();

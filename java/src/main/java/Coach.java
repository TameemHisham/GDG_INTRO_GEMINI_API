import com.google.genai.Chat;
import com.google.genai.Client;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;
import io.github.cdimascio.dotenv.Dotenv;
import java.util.Scanner;

// Step 3: memory with a chat session (type quit to stop)
public class Coach {
  static final String MODEL = "gemini-3.8-flash";
  static final String COACH = """
      You are a friendly technical interview coach.
      Ask one DSA question at a time. Keep feedback short.""";

  public static void main(String[] args) {
    Dotenv dotenv = Dotenv.load(); // reads .env
    Client client = Client.builder().apiKey(dotenv.get("GEMINI_API_KEY")).build();

    GenerateContentConfig config = GenerateContentConfig.builder()
        .systemInstruction(Content.fromParts(Part.fromText(COACH)))
        .build();
    Chat chat = client.chats.create(MODEL, config);

    System.out.println("Coach: " + chat.sendMessage("Start the interview.").text());

    Scanner in = new Scanner(System.in);
    while (true) {
      System.out.print("You: ");
      if (!in.hasNextLine()) break;
      String answer = in.nextLine().trim();
      if (answer.equalsIgnoreCase("quit") || answer.equalsIgnoreCase("exit")) break;
      GenerateContentResponse reply = chat.sendMessage(answer);
      System.out.println("Coach: " + reply.text());
    }
  }
}

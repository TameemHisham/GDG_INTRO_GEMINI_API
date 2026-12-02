import com.google.genai.Client;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;
import io.github.cdimascio.dotenv.Dotenv;

// Step 2: set the coach's personality with a system instruction
public class CoachStep2 {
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

    GenerateContentResponse response = client.models.generateContent(
        MODEL, "Start the interview.", config);
    System.out.println(response.text());
  }
}

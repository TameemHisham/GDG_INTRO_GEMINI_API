import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import io.github.cdimascio.dotenv.Dotenv;

// Step 1: make the first call
public class CoachStep1 {
  static final String MODEL = "gemini-3.8-flash";

  public static void main(String[] args) {
    Dotenv dotenv = Dotenv.load(); // reads .env
    Client client = Client.builder().apiKey(dotenv.get("GEMINI_API_KEY")).build();

    GenerateContentResponse response = client.models.generateContent(
        MODEL, "Ask me one easy DSA interview question.", null);
    System.out.println(response.text());
  }
}

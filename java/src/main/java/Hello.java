import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import io.github.cdimascio.dotenv.Dotenv;

public class Hello {
  public static void main(String[] args) {
    Dotenv dotenv = Dotenv.load(); // reads .env
    Client client = Client.builder().apiKey(dotenv.get("GEMINI_API_KEY")).build();
    GenerateContentResponse response = client.models.generateContent(
        "gemini-3.8-flash", "What is an API? Answer in one line.", null);
    System.out.println(response.text());
  }
}

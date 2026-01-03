import org.dreambot.api.script.AbstractScript;
import org.dreambot.api.script.Category;
import org.dreambot.api.script.ScriptManifest;
import java.io.IOException;
import java.net.URI; // Use URI instead of URL to avoid deprecation
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

@ScriptManifest(category = Category.MISC, name = "Proxy IP Checker", author = "User", version = 1.0)
public class hey extends AbstractScript {

    @Override
    public void onStart() {
        log("Initialising IP check...");
        String currentIP = fetchIP();
        log("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        log("CURRENT IP: " + currentIP);
        log("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    }

    private String fetchIP() {
        // URI.create().toURL() is the modern way to handle URLs in Java 20+
        try (Scanner s = new Scanner(URI.create("https://api.ipify.org").toURL().openStream(),
                StandardCharsets.UTF_8).useDelimiter("\\A")) {
            return s.next();
        } catch (IOException e) {
            return "Connection Error: " + e.getMessage();
        }
    }

    @Override
    public int onLoop() {
        return -1; // Stops the script loop after printing once
    }
}
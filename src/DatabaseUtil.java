import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatabaseUtil {
    // Connection settings come from environment variables, or from a .env file
    // (looked up in the current folder, then in src/). Real environment variables win.
    //   DB_URL      (optional, defaults to the local hospitalmanagement database)
    //   DB_USER     (optional, defaults to "root")
    //   DB_PASSWORD (required)
    private static final Map<String, String> dotEnv = loadDotEnv();

    private static Map<String, String> loadDotEnv() {
        Map<String, String> values = new HashMap<>();
        for (String location : new String[]{".env", "src/.env"}) {
            Path path = Paths.get(location);
            if (!Files.isRegularFile(path)) continue;
            try {
                List<String> lines = Files.readAllLines(path);
                for (String line : lines) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("#")) continue;
                    int eq = line.indexOf('=');
                    if (eq <= 0) continue;
                    String key = line.substring(0, eq).trim();
                    String value = line.substring(eq + 1).trim();
                    if (value.endsWith(";")) value = value.substring(0, value.length() - 1).trim();
                    if (value.length() >= 2
                            && ((value.startsWith("\"") && value.endsWith("\""))
                            || (value.startsWith("'") && value.endsWith("'")))) {
                        value = value.substring(1, value.length() - 1);
                    }
                    values.put(key, value);
                }
            } catch (Exception e) {
                System.err.println("Could not read " + location + ": " + e.getMessage());
            }
            break;
        }
        return values;
    }

    private static String setting(String name, String fallback) {
        String value = System.getenv(name);
        if (value == null || value.isEmpty()) value = dotEnv.get(name);
        return (value == null || value.isEmpty()) ? fallback : value;
    }

    public static Connection getConnection() {
        String url = setting("DB_URL", "jdbc:mysql://localhost:3306/hospitalmanagement");
        String user = setting("DB_USER", "root");
        String password = setting("DB_PASSWORD", null);
        if (password == null) {
            System.err.println("DB_PASSWORD is not set (environment variable or .env file).");
            return null;
        }
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

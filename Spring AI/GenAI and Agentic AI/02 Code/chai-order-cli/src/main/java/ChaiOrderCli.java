import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ChaiOrderCli {
    static void main() throws IOException {
        String item = "Masala Chai";
        int quantity = 2;

        System.out.println("Order item: " + item);
        System.out.println("Quantity: " + quantity);
        System.out.println("Maven project is ready!");

        Properties properties = new Properties();

        try (InputStream inputStream = ChaiOrderCli.class.getResourceAsStream("/application.properties")) {
            properties.load(inputStream);
        }

        System.out.println("Application props: " + properties.getProperty("app.environment"));
    }
}

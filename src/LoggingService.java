public class LoggingService {
    public void log(String message) {
        String connectionString = Config.DB_URL;
        System.out.println("Лог жазылды: " + message + " (База: " + connectionString + ")");
    }
}
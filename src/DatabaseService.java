public class DatabaseService {
    public void connect() {
        String connectionString = Config.DB_URL;
        System.out.println("Дерекқорға қосылу: " + connectionString);
    }
}
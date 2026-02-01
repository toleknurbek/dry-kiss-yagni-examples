public class Main {
    public static void main(String[] args) {
        DatabaseService db = new DatabaseService();
        db.connect();

        LoggingService ls = new LoggingService();
        ls.log("Жүйе жұмыс істеп тұр");

        Logger logger = new Logger();
        logger.log("error", "Күтпеген қате");
        NumberProcessor np = new NumberProcessor();
        np.processNumbers(new int[]{1, -2, 3, 0, 5});

        Calculator calc = new Calculator();
        System.out.println("Бөлу: " + calc.divide(10, 2));
        ReportGenerator report = new ReportGenerator();
        report.generatePdfReport();
    }
}
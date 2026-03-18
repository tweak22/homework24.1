public class Logger {
    private static Logger instance;

    private StringBuilder logHistory = new StringBuilder();

    private Logger() {
    }

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        logHistory.append(message).append("\n");
        System.out.println("[LOG]: " + message);
    }

    public void showLogHistory() {
        System.out.println("--- Full Log History ---");
        System.out.println(logHistory.toString());
    }
}
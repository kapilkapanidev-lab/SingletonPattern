import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Logger {

    private static Logger instance;

    List<Log> logMessages = new ArrayList<>();

    private Logger() {

    }
    public static synchronized  Logger getInstance() {
        if(instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        this.logMessages.add(new Log(message, new Date()));
    }

    public List<Log> getLogs() {
        return this.logMessages;
    }

    public void printLogs() {
        this.logMessages.forEach(log -> {
            System.out.println(log.timestamp + " - " + log.message);
        });
    }
}

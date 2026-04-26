import java.util.HashMap;
import java.util.Map;

public class AppConfig {
    private AppConfig() {

        properties.put("db","http..sss");
        properties.put("url","sadfsdf");
    }

    Map<String, String> properties = new HashMap<>();
    private static AppConfig instance;

    public static AppConfig getInstance() {
        if(instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public  String getProperty(String key) {
        return properties.get(key);
    }
}

package task2_3.t_lr5;

import java.util.Locale;
import java.util.ResourceBundle;

public enum ResourceManager {
    INSTANCE;
    private ResourceBundle resourceBundle;
    private final String resourceName = "location.text";
    ResourceManager() {
        resourceBundle = ResourceBundle.getBundle(resourceName, Locale.getDefault());
    }
    public void changeResource(Locale locale) {
        ResourceBundle.clearCache();
        resourceBundle = ResourceBundle.getBundle(resourceName, locale);
    }
    public String getString(String key) {
        try {
            return resourceBundle.getString(key);
        } catch (Exception e) {
            return "!!!" + key + "!!!";
        }
    }
}
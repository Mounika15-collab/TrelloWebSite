package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesManager
{
    private Properties properties;

    public PropertiesManager() throws IOException {
            String filePath = "src/test/resources/Config_CD.properties";
            FileInputStream file = new FileInputStream(filePath);

            properties = new Properties();
            properties.load(file);
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}

import config.ConfigReader;

public class ConfigReaderCheck {
    public static void main(String[] args){
        System.out.println(ConfigReader.getProperty("browser"));
        System.out.println(ConfigReader.getProperty("baseUrl"));
        System.out.println(ConfigReader.getProperty("headless"));
        System.out.println(ConfigReader.getProperty("timeout"));

    }
}

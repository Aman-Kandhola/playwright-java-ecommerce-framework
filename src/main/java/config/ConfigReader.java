package config;

import java.util.Properties;
import java.io.IOException;
import java.io.InputStream;

public class ConfigReader {

    private static final Properties properties = new Properties();
    static {
        loadProperties();
    }

   private static void loadProperties(){

     try(InputStream input  =  ConfigReader.class.getClassLoader().getResourceAsStream("config/config.properties")){
          if(input ==null){
              throw new RuntimeException("config.properties not found in classpath");
          }
           properties.load(input);
       }
       catch (IOException e){
           throw new RuntimeException("Unable to load config.properties", e);
       }
   }

   public static String getProperty(String key){
      String value = properties.getProperty(key);
      if(value == null || value.trim().isEmpty()){
          throw new RuntimeException("Missing or empty configuration property: "+key);
      }
      return value.trim();
   }
}

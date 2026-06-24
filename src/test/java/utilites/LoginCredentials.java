package utilites;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class LoginCredentials {

    public static Properties prop;

    public static FileInputStream file;

    static
    {
        try{
            prop = new Properties();

            file = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/configuration.properties");

            prop.load(file);

        }
       catch(Exception e)
       {
           e.printStackTrace();
       }
    }

    public static String loginUsername() throws IOException {

        return prop.getProperty("username");
    }

    public static String loginPassword() throws IOException {

        return prop.getProperty("password");
    }
}

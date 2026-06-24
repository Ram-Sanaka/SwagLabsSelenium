package utilites;

import BasePackage.BaseClass;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.apache.commons.io.FileUtils;

import javax.swing.text.DateFormatter;
import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Screenshot extends BaseClass {

    public String takingScreenShot(String testname) throws IOException {

        TakesScreenshot screenshot = (TakesScreenshot) getDriver();

        // temporary file
        File source = screenshot.getScreenshotAs(OutputType.FILE);


        // date

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

        LocalDateTime date = LocalDateTime.now();

        String currentDate = formatter.format(date);


        String filePath = (System.getProperty("user.dir")+"\\screenshots\\"+testname+"_"+currentDate+".png");

        // copying source file to destination

        File destination = new File(filePath);

        FileUtils.copyFile(source, destination);

        return filePath;
    }
}

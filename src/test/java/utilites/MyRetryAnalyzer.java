package utilites;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class MyRetryAnalyzer implements IRetryAnalyzer {

     int minCount = 0;

     int maxCount = 2;

    @Override
    public boolean retry(ITestResult result) {

        if(minCount < maxCount)
        {
            minCount++;

            return true;
        }
        return false;
    }
}

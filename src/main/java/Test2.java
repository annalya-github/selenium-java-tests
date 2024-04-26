import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.Test;

public class Test2 {
    @Test (retryAnalyzer = Retry.class)
    public void test2 () {
        System.out.println("test2");
        Assert.fail();
    }
}

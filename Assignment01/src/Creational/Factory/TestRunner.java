public class TestRunner {
    public static void main(String[] args) {
        WebDriver driver = DriverFactory.getDriver("edge");
        driver.launchBrowser();
    }
}

public class DriverFactory {
    public static WebDriver getDriver(String browserType) {
        switch (browserType.toLowerCase()) {
            case "chrome": return new ChromeDriver();
            case "firefox": return new FirefoxDriver();
            case "edge": return new EdgeDriver();
            default: throw new IllegalArgumentException("Unsupported browser: " + browserType);
        }
    }
}

package automation;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
@Tag("selenium")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class VitimexTest {

    static final String LOGIN_URL = "https://vitimex.com.vn/account/login";
    static final String SDT = System.getProperty("phone", "0987654321");   // <-- ĐỔI SỐ CỦA BẠN

    static final By INPUT_SDT   = By.cssSelector("input.vto-in[type='tel']");
    static final By BTN_TIEP_TUC = By.xpath("//button[contains(normalize-space(.),'TIẾP TỤC')]");
    static final By BTN_XAC_NHAN = By.xpath("//button[contains(normalize-space(.),'XÁC NHẬN')]");

    static WebDriver driver;
    static WebDriverWait wait;
    static WebDriverWait waitOtp;

    @BeforeAll
    static void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized", "--remote-allow-origins=*");
        driver = new ChromeDriver(options);            // Selenium Manager tự tải chromedriver
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        waitOtp = new WebDriverWait(driver, Duration.ofSeconds(120));
    }

    @AfterAll
    static void tearDown() {
        if (driver != null) driver.quit();
    }
    private void dangNhapHoacDangKyBangOtp() {
        driver.get(LOGIN_URL);

        WebElement o = wait.until(ExpectedConditions.visibilityOfElementLocated(INPUT_SDT));
        o.clear();
        o.sendKeys(SDT);

        WebElement tiepTuc = wait.until(ExpectedConditions.elementToBeClickable(BTN_TIEP_TUC));
        tiepTuc.click();

        System.out.println(">>> HÃY GÕ MÃ OTP 6 SỐ VÀO CỬA SỔ CHROME (có 120 giây) <<<");

        WebElement xacNhan = waitOtp.until(ExpectedConditions.elementToBeClickable(BTN_XAC_NHAN));
        xacNhan.click();

        wait.until(ExpectedConditions.or(
                ExpectedConditions.not(ExpectedConditions.urlContains("/account/login")),
                ExpectedConditions.invisibilityOfElementLocated(BTN_XAC_NHAN)
        ));
    }

    @Test
    @Order(1)
    @DisplayName("Đăng ký tài khoản bằng số điện thoại + OTP")
    void dangKy() {
        dangNhapHoacDangKyBangOtp();
        Assertions.assertTrue(driver.findElements(BTN_XAC_NHAN).stream().noneMatch(WebElement::isDisplayed),
                "Đăng ký không thành công, vẫn ở bước nhập OTP");
    }

    @Test
    @Order(2)
    @DisplayName("Đăng nhập lại bằng tài khoản vừa đăng ký")
    void dangNhapLai() {
        driver.manage().deleteAllCookies();
        ((JavascriptExecutor) driver).executeScript("window.localStorage.clear(); window.sessionStorage.clear();");

        driver.get(LOGIN_URL);
        Assertions.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(INPUT_SDT)).isDisplayed());

        dangNhapHoacDangKyBangOtp();
        Assertions.assertTrue(driver.findElements(BTN_XAC_NHAN).stream().noneMatch(WebElement::isDisplayed),
                "Đăng nhập không thành công, vẫn ở bước nhập OTP");
    }
}
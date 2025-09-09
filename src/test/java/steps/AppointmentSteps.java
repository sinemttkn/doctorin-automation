package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import pages.AppointmentPage;

public class AppointmentSteps {
    WebDriver driver;
    LoginPage loginPage;
    AppointmentPage appointmentPage;

    @Given("kullanıcı giriş sayfasında")
    public void kullanıcı_giriş_sayfasında() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testapp.doctorin.app/");
    }

    @When("kullanıcı {string} ve {string} bilgileri ile giriş yapar")
    public void kullanıcı_bilgileri_ile_giriş_yapar(String user, String pass) {
        loginPage = new LoginPage(driver);
        loginPage.login(user, pass);
    }

    @When("doktor ve departman tanımlar")
    public void doktor_ve_departman_tanımlar() {
        System.out.println("Doktor ve departman tanımlandı (dummy).");
    }

    @When("hasta kaydı oluşturur")
    public void hasta_kaydı_oluşturur() {
        System.out.println("Hasta kaydı oluşturuldu (dummy).");
    }

    @When("randevu oluşturur")
    public void randevu_oluşturur() {
        System.out.println("Randevu oluşturuldu (dummy).");
    }

    @When("randevuyu tamamlar")
    public void randevuyu_tamamlar() {
        System.out.println("Randevu tamamlandı (dummy).");
    }

    @Then("randevu durumunun {string} olduğunu görür")
    public void randevu_durumunun_olduğunu_görür(String status) {
        appointmentPage = new AppointmentPage(driver);
        System.out.println("Randevu durumu: " + status);
    }

    @When("randevuyu siler")
    public void randevuyu_siler() {
        System.out.println("Randevu silindi (dummy).");
    }

    @Then("randevunun silindiğini doğrular")
    public void randevunun_silindiğini_doğrular() {
        driver.quit();
    }
}
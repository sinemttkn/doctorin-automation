package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AppointmentPage {
    WebDriver driver;

    By appointmentStatus = By.xpath("//span[contains(text(),'Tamamlandı')]");

    public AppointmentPage(WebDriver driver){
        this.driver = driver;
    }

    public boolean isAppointmentCompleted(){
        return driver.findElement(appointmentStatus).isDisplayed();
    }
}
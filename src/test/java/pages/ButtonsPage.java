package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ButtonsPage extends BasePage {

    private final By doubleClickBtn = By.id("doubleClickBtn");
    private final By rightClickBtn = By.id("rightClickBtn");
    // обычная кнопка на DemoQA иногда без id, поэтому локатор по тексту:
    private final By clickMeBtn = By.xpath("//button[text()='Click Me']");

    private final By doubleClickMsg = By.id("doubleClickMessage");
    private final By rightClickMsg = By.id("rightClickMessage");
    private final By dynamicClickMsg = By.id("dynamicClickMessage");

    public ButtonsPage(WebDriver d, WebDriverWait w) { super(d, w); }

    @Step("Открыть страницу Buttons")
    public void open() { driver.get("https://demoqa.com/buttons"); }

    @Step("Double click по кнопке")
    public void doubleClick() {
        new Actions(driver).doubleClick(el(doubleClickBtn)).perform();
    }

    @Step("Right click по кнопке")
    public void rightClick() {
        new Actions(driver).contextClick(el(rightClickBtn)).perform();
    }

    @Step("Обычный click по кнопке Click Me")
    public void clickMe() {
        click(clickMeBtn);
    }

    public String doubleClickMessage() { return el(doubleClickMsg).getText(); }
    public String rightClickMessage()  { return el(rightClickMsg).getText(); }
    public String dynamicClickMessage(){ return el(dynamicClickMsg).getText(); }
}
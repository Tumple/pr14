package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Set;

public class BrowserWindowsPage extends BasePage {

    private final By newTabBtn = By.id("tabButton");
    private final By newWindowBtn = By.id("windowButton");

    public BrowserWindowsPage(WebDriver d, WebDriverWait w) { super(d, w); }

    @Step("Открыть страницу Browser Windows")
    public void open() { driver.get("https://demoqa.com/browser-windows"); }

    @Step("Открыть новую вкладку и переключиться на неё")
    public void openNewTabAndSwitch() {
        String parent = driver.getWindowHandle();
        click(newTabBtn);
        switchToNewWindow(parent);
    }

    @Step("Открыть новое окно и переключиться на него")
    public void openNewWindowAndSwitch() {
        String parent = driver.getWindowHandle();
        click(newWindowBtn);
        switchToNewWindow(parent);
    }

    private void switchToNewWindow(String parent) {
        for (int i = 0; i < 20; i++) {
            Set<String> handles = driver.getWindowHandles();
            if (handles.size() > 1) {
                for (String h : handles) {
                    if (!h.equals(parent)) {
                        driver.switchTo().window(h);
                        return;
                    }
                }
            }
            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
        }
        throw new RuntimeException("Не удалось дождаться нового окна/вкладки");
    }
}
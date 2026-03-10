package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BrowserWindowsPage;

@Epic("Alerts, Frame & Windows")
@Feature("Browser Windows")
public class BrowserWindowsTest extends BaseTest {

    @Test(description = "Новая вкладка открывается и содержит текст 'This is a sample page'")
    @Severity(SeverityLevel.NORMAL)
    @Owner("Воробьев К.Д.")
    public void shouldOpenNewTab() {
        var page = new BrowserWindowsPage(driver, wait);
        page.open();
        page.openNewTabAndSwitch();

        Assert.assertTrue(driver.getPageSource().contains("This is a sample page"),
                "Ожидали текст sample page в новой вкладке.");
    }
}
package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ButtonsPage;

@Epic("Elements")
@Feature("Buttons")
public class ButtonsTest extends BaseTest {

    @Test(description = "Double click должен показать корректное сообщение")
    @Severity(SeverityLevel.NORMAL)
    @Owner("Воробьев К.Д.")
    public void shouldShowDoubleClickMessage() {
        var page = new ButtonsPage(driver, wait);
        page.open();
        page.doubleClick();

        Assert.assertTrue(page.doubleClickMessage().toLowerCase().contains("double click"),
                "Ожидали сообщение про double click.");
    }

    @Test(description = "Right click и обычный click должны показать сообщения")
    @Severity(SeverityLevel.MINOR)
    @Owner("Воробьев К.Д.")
    public void shouldShowRightAndDynamicClickMessages() {
        var page = new ButtonsPage(driver, wait);
        page.open();
        page.rightClick();
        page.clickMe();

        Assert.assertTrue(page.rightClickMessage().toLowerCase().contains("right click"),
                "Ожидали сообщение про right click.");
        Assert.assertTrue(page.dynamicClickMessage().toLowerCase().contains("dynamic click"),
                "Ожидали сообщение про dynamic click.");
    }
}
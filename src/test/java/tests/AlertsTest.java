package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertsPage;

@Epic("Alerts, Frame & Windows")
@Feature("Alerts")
public class AlertsTest extends BaseTest {

    @Test(description = "Confirm: dismiss выводит корректный результат")
    @Severity(SeverityLevel.MINOR)
    @Owner("Воробьев К.Д.")
    public void shouldDismissConfirm() {
        var page = new AlertsPage(driver, wait);
        page.open();
        page.openConfirmAndDismiss();

        String text = page.confirmText().toLowerCase();
        Assert.assertTrue(text.contains("cancel"),
                "Ожидался текст о выборе Cancel. Получили: " + text);
    }

    @Test(description = "Prompt: введённый текст отражается в результате")
    @Severity(SeverityLevel.NORMAL)
    @Owner("Воробьев К.Д.")
    public void shouldAcceptPromptWithText() {
        var page = new AlertsPage(driver, wait);
        page.open();
        page.openPromptAndSend("demo");

        String text = page.promptText().toLowerCase();
        Assert.assertTrue(text.contains("demo"),
                "Ожидалось отображение введённого текста в результате. Получили: " + text);
    }
}
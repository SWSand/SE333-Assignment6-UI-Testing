package org.se333.playwrightTraditional;

import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.*;

import org.junit.jupiter.api.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@UsePlaywright
public class TestTraditional {
    @Test
void test(Browser browser) throws Exception {

    Path videosDir = Paths.get("videos/");
    Files.createDirectories(videosDir);

    try (BrowserContext context = browser.newContext(
            new Browser.NewContextOptions()
                .setRecordVideoDir(videosDir)
                .setRecordVideoSize(1280, 720));
        Page page = context.newPage()) {

        page.navigate("https://depaul.bncollege.com/");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search")).fill("earbuds");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search")).press("Enter");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("brand")).click();
        page.locator("#facet-brand").getByRole(AriaRole.LIST).getByText("brand JBL").click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Color")).click();
        page.getByText("Color Black").click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Price")).click();
        page.getByText("Price Over $").click();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("JBL Quantum True Wireless")).click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("JBL Quantum True Wireless")).click();
        page.getByText("668972707").nth(1).click();
        page.getByText("$164.98").click();
        page.getByText("Adaptive noise cancelling").click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to cart")).click();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Cart 1 items")).click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Your Shopping Cart(1 Item)")).click();
        page.getByText("JBL Quantum True Wireless Noise Cancelling Gaming Earbuds- Black qty: FAST In-").click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Quantity, edit and press")).click();
        page.getByText("$").first().click();
        page.getByText("FAST In-Store PickupDePaul").click();
        page.getByText("Subtotal $").click();
        page.locator(".js-cart-totals > div:nth-child(2)").click();
        page.getByText("Taxes TBD").click();
        page.getByText("Estimated Total $").click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Promo Code")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Promo Code")).fill("TEST");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Apply Promo Code")).click();
        page.getByText("The coupon code entered is").click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Proceed To Checkout")).first().click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Create Account")).click();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Proceed As Guest")).click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Contact Information")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name (required)")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name (required)")).fill("Jose");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name (required)")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name (required)")).fill("Sandoval");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email address (required)")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email address (required)")).fill("email@gmail.com");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Phone Number (required)")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Phone Number (required)")).fill("3128982112");
        page.getByText("Order Subtotal $").nth(1).click();
        page.locator(".bned-order-summary-container.bned-step-summary-inner-container > .bned-order-summary-order-totals > .subtotals > div:nth-child(2)").click();
        page.getByText("Tax TBD").nth(1).click();
        page.getByText("Total $167.98 167.98 $").nth(1).click();
        page.locator("div:nth-child(4) > .bned-order-summary-entries-wp > .bned-order-summary-entry > .bned-order-summary-entry-details-wp").click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Continue")).click();
        page.getByText("Order Subtotal $").nth(1).click();
        page.locator(".bned-order-summary-container.bned-step-summary-inner-container > .bned-order-summary-order-totals > .subtotals > div:nth-child(2)").click();
        page.getByText("Tax TBD").nth(1).click();
        page.getByText("Total $167.98 167.98 $").nth(1).click();
        page.locator("div:nth-child(4) > .bned-order-summary-entries-wp > .bned-order-summary-entry > .bned-order-summary-entry-details-wp").click();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Back to cart")).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Remove product JBL Quantum")).click();
        page.getByText("Product has been removed from").click();
        }
    }
}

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
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("JBL Quantum True Wireless")).first().click();
        page.getByText("668972707").nth(1).click();
        page.getByText("$164.98").click();
        page.getByText("Adaptive noise cancelling").click();
        String productName = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("JBL Quantum True Wireless")).first().innerText();
        org.junit.jupiter.api.Assertions.assertTrue(productName.toLowerCase().contains("jbl quantum"), "Product name should contain 'JBL Quantum'");
        String sku = page.getByText("668972707").nth(1).innerText();
        org.junit.jupiter.api.Assertions.assertTrue(sku.contains("668972707"), "SKU should be present on the page");
        String listedPrice = page.getByText("$164.98").first().innerText();
        org.junit.jupiter.api.Assertions.assertTrue(listedPrice.contains("$"), "Price text should contain dollar sign");
        String desc = page.getByText("Adaptive noise cancelling").first().innerText();
        org.junit.jupiter.api.Assertions.assertTrue(desc.toLowerCase().contains("adaptive"), "Description should mention 'adaptive'");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to cart")).click();
        page.waitForSelector("text=Cart 1 items", new Page.WaitForSelectorOptions().setTimeout(5000));
        org.junit.jupiter.api.Assertions.assertTrue(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Cart 1 items")).first().isVisible(), "Cart should show 1 items");
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Cart 1 items")).click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Your Shopping Cart(1 Item)")).first().click();
        org.junit.jupiter.api.Assertions.assertTrue(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Your Shopping Cart(1 Item)")).first().isVisible(), "Should be on 'Your Shopping Cart' page");
        org.junit.jupiter.api.Assertions.assertTrue(page.getByText("JBL Quantum True Wireless Noise Cancelling Gaming Earbuds- Black").count() > 0, "Expected product name in cart");
        org.junit.jupiter.api.Assertions.assertTrue(page.getByText("qty:").count() > 0 || page.getByText("Quantity").count() > 0, "Quantity info should be visible");
        page.getByText("JBL Quantum True Wireless Noise Cancelling Gaming Earbuds- Black qty: FAST In-").click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Quantity, edit and press")).click();
        page.getByText("$").first().click();
        page.getByText("FAST In-Store PickupDePaul").click();
        org.junit.jupiter.api.Assertions.assertTrue(page.getByText("Subtotal $").count() > 0 || page.getByText("Order Subtotal $").count() > 0, "Sidebar subtotal should be present");
        org.junit.jupiter.api.Assertions.assertTrue(page.getByText("Taxes TBD").count() > 0 || page.getByText("Tax TBD").count() > 0, "Taxes should be TBD");
        page.getByText("Subtotal $").click();
        page.locator(".js-cart-totals > div:nth-child(2)").click();
        page.getByText("Taxes TBD").click();
        page.getByText("Estimated Total $").click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Promo Code")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Promo Code")).fill("TEST");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Apply Promo Code")).click();
        page.getByText("The coupon code entered is").click();
        org.junit.jupiter.api.Assertions.assertTrue(page.getByText("The coupon code entered is").count() > 0, "Promo code rejection message should be visible");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Proceed To Checkout")).first().click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Create Account")).click();
        org.junit.jupiter.api.Assertions.assertTrue(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Create Account")).first().isVisible(), "Create Account heading should be present");
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Proceed As Guest")).click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Contact Information")).first()
            .waitFor(new com.microsoft.playwright.Locator.WaitForOptions()
                .setState(com.microsoft.playwright.options.WaitForSelectorState.VISIBLE)
                .setTimeout(15000));
        org.junit.jupiter.api.Assertions.assertTrue(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Contact Information")).first().isVisible(), "Contact Information heading should be present");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name (required)")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name (required)")).fill("Jose");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name (required)")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name (required)")).fill("Sandoval");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email address (required)")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email address (required)")).fill("email@gmail.com");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Phone Number (required)")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Phone Number (required)")).fill("3128982112");
        org.junit.jupiter.api.Assertions.assertTrue(page.getByText("Order Subtotal $").count() > 0 || page.getByText("Subtotal $").count() > 0, "Sidebar subtotal should still be present");
        page.getByText("Order Subtotal $").nth(1).click();
        page.locator(".bned-order-summary-container.bned-step-summary-inner-container > .bned-order-summary-order-totals > .subtotals > div:nth-child(2)").click();
        page.getByText("Tax TBD").nth(1).click();
        page.getByText("Total $167.98 167.98 $").nth(1).click();
        page.locator("div:nth-child(4) > .bned-order-summary-entries-wp > .bned-order-summary-entry > .bned-order-summary-entry-details-wp").click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Continue")).click();
        org.junit.jupiter.api.Assertions.assertTrue(page.getByText("Contact Information").count() > 0, "Contact Information label should be visible on pickup step");
        org.junit.jupiter.api.Assertions.assertTrue(page.getByText("DePaul").count() > 0 || page.getByText("Pick Up location").count() > 0, "Pickup location should mention DePaul");
        org.junit.jupiter.api.Assertions.assertTrue(page.getByText("I'll pick them up").count() > 0 || page.getByText("I’ll pick them up").count() > 0 || page.getByText("I'll pick").count() > 0, "Pickup person selection should be visible");
        page.getByText("Order Subtotal $").nth(1).click();
        page.locator(".bned-order-summary-container.bned-step-summary-inner-container > .bned-order-summary-order-totals > .subtotals > div:nth-child(2)").click();
        page.getByText("Tax TBD").nth(1).click();
        page.getByText("Total $167.98 167.98 $").nth(1).click();
        page.locator("div:nth-child(4) > .bned-order-summary-entries-wp > .bned-order-summary-entry > .bned-order-summary-entry-details-wp").click();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Back to cart")).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Remove product JBL Quantum")).click();
        page.waitForSelector("text=Product has been removed from", new Page.WaitForSelectorOptions().setTimeout(10000));
        org.junit.jupiter.api.Assertions.assertTrue(page.getByText("Product has been removed from").count() > 0, "Removal confirmation should appear");
        boolean emptyCart = page.getByText("Your Shopping Cart").count() > 0 && page.getByText("0 Items").count() > 0;
        org.junit.jupiter.api.Assertions.assertTrue(emptyCart || page.getByText("Product has been removed from").count() > 0, "Cart should be empty or show removal confirmation");
        }
    }
}

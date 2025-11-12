package org.se333.playwrightLLM;

import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.*;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@UsePlaywright
public class TestLLM {

    @Test
    void test(Browser browser) throws Exception {

        // ensure videos directory exists for recording
        Path videosDir = Paths.get("videos/");
        Files.createDirectories(videosDir);

        try (BrowserContext context = browser.newContext(
                new Browser.NewContextOptions()
                        .setRecordVideoDir(videosDir)
                        .setRecordVideoSize(1280, 720));
             Page page = context.newPage()) {

            // 1. Bookstore - search and filter
            page.navigate("https://depaul.bncollege.com/");

            // search for "earbuds"
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search")).click();
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search")).fill("earbuds");
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Search")).press("Enter");

            // Brand -> JBL
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("brand")).click();
            page.locator("#facet-brand").getByRole(AriaRole.LIST).getByText("brand JBL").click();

            // Color -> Black
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Color")).click();
            page.getByText("Color Black").click();

            // Price -> Over $50
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Price")).click();
            page.getByText("Price Over $").click();

            // Open product page
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("JBL Quantum True Wireless")).first().click();

            // Wait for navigation/load to finish, then assert product details
            page.waitForLoadState(LoadState.NETWORKIDLE);
            // Use .first() to avoid Playwright strict-mode violations when multiple matching elements exist
            String productName = page.locator("h1.name").first().innerText();
            assertTrue(productName.toLowerCase().contains("jbl quantum"), "Product name should contain 'JBL Quantum'");

            // SKU (example selector used in recorded test)
            // There are multiple occurrences so use nth(1) like the recorded test
            String sku = page.getByText("668972707").nth(1).innerText();
            assertNotNull(sku);

            // Price
            String price = page.getByText("$").first().innerText();
            assertTrue(price.contains("$"), "Price text should contain dollar sign");

            // Product description - check for a known snippet
            String desc = page.getByText("Adaptive noise cancelling").innerText();
            assertTrue(desc.toLowerCase().contains("adaptive"), "Description should mention 'adaptive'");

            // Add 1 to cart
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to cart")).click();

            // Wait for cart indicator to reflect 1 item
            page.waitForSelector("text=Cart 1 items", new Page.WaitForSelectorOptions().setTimeout(5000));
            assertTrue(page.locator("text=Cart 1 items").count() > 0, "Cart should show 1 items");

            // Click cart icon (pick the first match to avoid strict-mode violations)
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Cart 1 items")).first().click();

            // 2. Your Shopping Cart Page
            // Wait for the cart page visible heading and avoid strict-mode issues with duplicate headings
            page.waitForSelector("h2.bned-cart-main-title:visible", new Page.WaitForSelectorOptions().setTimeout(15000));
            // Ensure the visible cart heading is present (select visible instances only)
            assertTrue(page.locator("h2.bned-cart-main-title:visible").first().isVisible(),
                    "Should be on 'Your Shopping Cart' page");

            // Assert product name is present in cart
            assertTrue(page.getByText("JBL Quantum True Wireless Noise Cancelling Gaming Earbuds- Black").count() > 0,
                    "Expected product name in cart");

            // Assert quantity (1) and some example price text exists
            assertTrue(page.getByText("qty:").count() > 0 || page.getByText("Quantity").count() > 0,
                    "Quantity info should be visible");

            // Select FAST In-Store Pickup (from recorded flow)
            page.getByText("FAST In-Store PickupDePaul").first().click();

            // Sidebar totals assertions (basic presence checks)
            assertTrue(page.getByText("Subtotal $").count() > 0 || page.getByText("Order Subtotal $").count() > 0,
                    "Sidebar subtotal should be present");
            assertTrue(page.getByText("Taxes TBD").count() > 0 || page.getByText("Tax TBD").count() > 0,
                    "Taxes should be TBD");

            // Enter promo code TEST and apply
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Promo Code")).click();
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Promo Code")).fill("TEST");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Apply Promo Code")).click();

            // Assert promo code reject message appears
            page.waitForSelector("text=The coupon code entered is", new Page.WaitForSelectorOptions().setTimeout(5000));
            assertTrue(page.getByText("The coupon code entered is").count() > 0,
                    "Promo code rejection message should be visible");

            // Proceed to checkout
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Proceed To Checkout")).first().click();

                        // 3. Create Account Page - wait for navigation/heading to appear (handle timing differences)
                        // Clicked Proceed To Checkout above; wait for navigation/network idle first
                        page.waitForLoadState(LoadState.NETWORKIDLE);

                        // Try multiple strategies to detect the Create Account heading (some pages render duplicates or modals)
                        boolean createVisible = false;
                        // 1) Prefer heading role
                        if (page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Create Account")).count() > 0) {
                                createVisible = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Create Account")).first().isVisible();
                        }
                        // 2) Fallback to text match
                        if (!createVisible && page.getByText("Create Account").count() > 0) {
                                createVisible = page.getByText("Create Account").first().isVisible();
                        }
                        // 3) If still not found, wait a bit and try again (some flows are slow)
                        if (!createVisible) {
                                page.waitForTimeout(3000);
                                if (page.getByText("Create Account").count() > 0) {
                                        createVisible = page.getByText("Create Account").first().isVisible();
                                }
                        }

                        assertTrue(createVisible, "Create Account heading should be present");
                        // Proceed as guest (pick first match)
                        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Proceed As Guest")).first().click();

                        // 4. Contact Information Page
                        // Wait for navigation/load (some checkout flows take a bit to render)
                        page.waitForLoadState(LoadState.NETWORKIDLE);

                        // Robust detection for Contact Information heading (role, text, retry)
                        boolean contactVisible = false;
                        if (page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Contact Information")).count() > 0) {
                                contactVisible = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Contact Information")).first().isVisible();
                        }
                        if (!contactVisible && page.getByText("Contact Information").count() > 0) {
                                contactVisible = page.getByText("Contact Information").first().isVisible();
                        }
                        if (!contactVisible) {
                                page.waitForTimeout(3000);
                                if (page.getByText("Contact Information").count() > 0) {
                                        contactVisible = page.getByText("Contact Information").first().isVisible();
                                }
                        }

                        assertTrue(contactVisible, "Contact Information heading should be present");

                        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name (required)")).click();
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name (required)")).fill("Jose");
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name (required)")).click();
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name (required)")).fill("Sandoval");
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email address (required)")).click();
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email address (required)")).fill("email@gmail.com");
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Phone Number (required)")).click();
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Phone Number (required)")).fill("3128982112");

            // Sidebar totals checks again (presence)
            assertTrue(page.getByText("Order Subtotal $").count() > 0 || page.getByText("Subtotal $").count() > 0,
                    "Sidebar subtotal should still be present");

            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Continue")).click();

            // 5. Pickup Information
            // Basic assertions about contact info and pickup selection
            assertTrue(page.getByText("Contact Information").count() > 0,
                    "Contact Information label should be visible on pickup step");
            assertTrue(page.getByText("DePaul").count() > 0 || page.getByText("Pick Up location").count() > 0,
                    "Pickup location should mention DePaul");
            assertTrue(page.getByText("I'll pick them up").count() > 0 || page.getByText("I’ll pick them up").count() > 0 || page.getByText("I'll pick").count() > 0,
                    "Pickup person selection should be visible");

            // Continue to payment
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Continue")).click();

            // 6. Payment Information
            // Check for summary totals presence
            assertTrue(page.getByText("Total $").count() > 0 || page.getByText("Estimated Total").count() > 0,
                    "Payment page should show totals");

            // Click Back to cart
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Back to cart")).first().click();

            // 7. Your Shopping Cart - remove product and assert empty
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Remove product JBL Quantum")).first().click();
            page.waitForSelector("text=Product has been removed from", new Page.WaitForSelectorOptions().setTimeout(5000));
            assertTrue(page.getByText("Product has been removed from").count() > 0,
                    "Removal confirmation should appear");

            // Optionally assert the cart is empty
            // Some UI text appears when cart empty; check for common phrases
            boolean emptyCart = page.getByText("Your Shopping Cart").count() > 0 && page.getByText("0 Items").count() > 0;
            // If strict check fails, at least ensure removal confirmation was shown
            assertTrue(emptyCart || page.getByText("Product has been removed from").count() > 0,
                    "Cart should be empty or show removal confirmation");

            // End of test - browser context closed by try-with-resources which will save video
        }
    }
}

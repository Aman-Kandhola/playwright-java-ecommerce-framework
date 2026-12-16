import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Playwright;


import com.microsoft.playwright.*;

    public class FirstPlaywrightTest {

        public static void main(String[] args) {

            // Step 1: Create Playwright instance
            Playwright playwright = Playwright.create();

            // Step 2: Launch Chromium
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
            );

            // Step 3: Create a new page
            Page page = browser.newPage();

            // Step 4: Navigate to Google
            page.navigate("https://www.google.com");

            // Step 5: Print page title
            System.out.println("Page title: " + page.title());

            // Step 6: Close browser
            browser.close();

            // Step 7: Close Playwright
            playwright.close();
        }
    }



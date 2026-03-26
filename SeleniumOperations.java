package sit707_week1;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Selenium operations for SIT333 Task 1.2P
 * Student: Agastya Kapoor | ID: 225139135
 */
public class SeleniumOperations {

    // Helper: sleep for given seconds
    public static void sleep(int sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * Case 1: Open Chrome and close.
     */
    public static void open_chrome_and_close() {
        System.out.println("Fire up chrome browser.");
        WebDriver driver = new ChromeDriver();
        System.out.println("Driver info: " + driver);
        sleep(2);
        driver.close();
        System.out.println("Closed chrome browser.");
    }

    /**
     * Case 2: Open Chrome, maximise, and close.
     */
    public static void open_chrome_maximize_close() {
        System.out.println("Fire up chrome browser.");
        WebDriver driver = new ChromeDriver();
        System.out.println("Driver info: " + driver);
        sleep(2);
        driver.manage().window().maximize();
        System.out.println("Maximised chrome window.");
        sleep(2);
        driver.close();
        System.out.println("Closed chrome browser.");
    }

    /**
     * Case 3: Open Chrome, load a web page, and close.
     */
    public static void load_web_page_close() {
        System.out.println("Fire up chrome browser.");
        WebDriver driver = new ChromeDriver();
        System.out.println("Driver info: " + driver);
        sleep(2);

        driver.get("https://www.google.com");
        System.out.println("Loaded page: " + driver.getCurrentUrl());
        sleep(2);

        driver.close();
        System.out.println("Closed chrome browser.");
    }

    /**
     * Case 4 (TASK): Open Chrome, load page, resize, then close.
     *
     * Steps:
     *   A. Print hello with student ID and full name.
     *   B. Open https://www.google.com
     *   C. Resize to 640x480 and sleep 2 sec.
     *   D. Resize to 1280x960 (double) and sleep 2 sec.
     *   E. Close driver.
     */
    public static void open_chrome_loadpage_resize_close() {

        // Step A: Personal identification message
        System.out.println("Hello from 225139135, Agastya Kapoor");

        // Step 1: Locate chromedriver on the local machine.
        // Update this path to match your chromedriver installation location.
        System.setProperty("webdriver.chrome.driver",
                "/home/mahabib/java_lib/chromedriver-linux64/chromedriver");

        // Step 2: Launch Chromium browser via ChromeDriver.
        System.out.println("Fire up chrome browser.");
        WebDriver driver = new ChromeDriver();
        System.out.println("Driver info: " + driver);
        sleep(2);

        // Step B: Load Google homepage using Selenium's get() API.
        System.out.println("Loading URL: https://www.google.com");
        driver.get("https://www.google.com");
        System.out.println("Page title: " + driver.getTitle());
        System.out.println("Current URL: " + driver.getCurrentUrl());
        sleep(2);

        // Step C: Resize browser window to 640x480 pixels and wait 2 seconds.
        // Selenium API: driver.manage().window().setSize(new Dimension(width, height))
        System.out.println("Resizing browser window to 640x480.");
        driver.manage().window().setSize(new Dimension(640, 480));
        System.out.println("Window size set to: "
                + driver.manage().window().getSize());
        sleep(2);

        // Step D: Resize to double — 1280x960 pixels — and wait 2 seconds.
        System.out.println("Resizing browser window to 1280x960.");
        driver.manage().window().setSize(new Dimension(1280, 960));
        System.out.println("Window size set to: "
                + driver.manage().window().getSize());
        sleep(2);

        // Final sleep before closing
        sleep(2);

        // Close the ChromeDriver session and browser window.
        driver.close();
        System.out.println("Chrome browser closed. Task 1.2P complete.");
    }
}
package sit707_week1;

/**
 * Main entry point — SIT333 Task 1.2P
 * Agastya Kapoor | 225139135
 *
 * Set choice = 4 to run the Task 1.2P function.
 */
public class Main {

    /*
     * Hello world!
     */

    public static void main(String[] args) {

        int choice = 4;   // <-- Task requirement: run case 4

        switch (choice) {
            case 1: SeleniumOperations.open_chrome_and_close();           break;
            case 2: SeleniumOperations.open_chrome_maximize_close();      break;
            case 3: SeleniumOperations.load_web_page_close();             break;
            case 4: SeleniumOperations.open_chrome_loadpage_resize_close(); break;
            default: System.out.println("Invalid choice."); break;
        }
    }
}
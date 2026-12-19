package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PatientPage {

    private WebDriver driver;

    public PatientPage(WebDriver driver) {
        this.driver = driver;
    }

    // Patient dropdown toggle
    private By patientMenu = By.xpath(
        "//div[@class='menuLabel px-1 dropdown-toggle oe-dropdown-toggle' and normalize-space()='Patient']"
    );

    // New/Search option
    private By newSearchOption = By.xpath(
        "//div[@class='menuLabel px-1' and normalize-space()='New/Search']"
    );

    // Patient form fields (inside iframe)
    private By firstNameField = By.id("form_fname");
    private By lastNameField = By.id("form_lname");
    private By dobField = By.id("form_DOB");
    private By genderDropdown = By.id("form_sex");

    private By saveButton = By.id("create");

    public WebElement getPatientMenu() {
        return menuEntry(driver, "Patient");
    }

    public WebElement getNewSearchOption() {
        return menuEntry(driver, "New/Search");
    }

    public void clickPatientMenu() {
        getPatientMenu().click();
    }

    public void clickNewSearch() {
        getNewSearchOption().click();
    }

    public WebElement getFirstNameField() {
        return driver.findElement(firstNameField);
    }

    public void enterFirstName(String fname) {
        driver.findElement(firstNameField).sendKeys(fname);
    }

    public void enterLastName(String lname) {
        driver.findElement(lastNameField).sendKeys(lname);
    }

    public void enterDOB(String dob) {
        driver.findElement(dobField).sendKeys(dob);
    }

    public void selectGender(String gender) {
        Select select = new Select(driver.findElement(genderDropdown));
        select.selectByVisibleText(gender);
    }

    public WebElement getSaveButton() {
        return driver.findElement(saveButton);
    }

    public void clickSave() {
        driver.findElement(saveButton).click();
    }

    /** Finds a top-menu entry by its text, whatever extra CSS classes the OpenEMR version adds.
     *  If it is missing, the error lists the menu entries that are there (the demo site changes). */
    static WebElement menuEntry(WebDriver driver, String text) {
        By by = By.xpath("//div[contains(concat(' ', normalize-space(@class), ' '), ' menuLabel ') and normalize-space()='" + text + "']");
        java.util.List<WebElement> found = driver.findElements(by);
        if (!found.isEmpty()) {
            return found.get(0);
        }
        java.util.List<String> labels = new java.util.ArrayList<>();
        for (WebElement e : driver.findElements(By.xpath("//div[contains(@class,'menuLabel')]"))) {
            labels.add(e.getText().trim());
        }
        throw new org.openqa.selenium.NoSuchElementException("Menu entry '" + text + "' not found. Menu entries on the page: " + labels
                + " (url: " + driver.getCurrentUrl() + ", title: " + driver.getTitle() + ")");
    }
}

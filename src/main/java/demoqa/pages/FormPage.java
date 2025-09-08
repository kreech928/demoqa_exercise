package demoqa.pages;

import demoqa.core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.Keys;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FormPage extends BasePage {
    public static final String PATH = "/automation-practice-form";

    @FindBy(id = "firstName")
    private WebElement firstNameInput;

    @FindBy(id = "lastName")
    private WebElement lastNameInput;

    @FindBy(id = "userEmail")
    private WebElement emailInput;

    @FindBy(id = "userNumber")
    private WebElement mobileInput;

    @FindBy(id = "dateOfBirthInput")
    private WebElement dobInput;

    @FindBy(id = "subjectsInput")
    private WebElement subjectsInput;

    @FindBy(id = "uploadPicture")
    private WebElement uploadInput;

    @FindBy(id = "currentAddress")
    private WebElement addressInput;

    @FindBy(id = "react-select-3-input")
    private WebElement stateInput;

    @FindBy(id = "react-select-4-input")
    private WebElement cityInput;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(css = ".modal-content")
    private List<WebElement> modal;

    @FindBy(id = "example-modal-sizes-title-lg")
    private List<WebElement> modalTitle;

    private final WebDriver driver;

    public FormPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public FormPage openAt(String baseUrl) {
        open(baseUrl + PATH);
        return this;
    }

    public FormPage fillFirstName(String v) {
        firstNameInput.clear();
        firstNameInput.sendKeys(v);
        return this;
    }

    public FormPage fillLastName(String v) {
        lastNameInput.clear();
        lastNameInput.sendKeys(v);
        return this;
    }

    public FormPage fillEmail(String v) {
        emailInput.clear();
        emailInput.sendKeys(v);
        return this;
    }

    public FormPage selectGender(String label) {
        driver.findElement(
                org.openqa.selenium.By.xpath("//label[normalize-space()='" + label + "']")
        ).click();
        return this;
    }

    public FormPage fillMobile(String v) {
        mobileInput.clear();
        mobileInput.sendKeys(v);
        return this;
    }

    public FormPage setDob(int y, int m, int d) {
        dobInput.click();
        dobInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        LocalDate date = LocalDate.of(y, m, d);
        dobInput.sendKeys(date.format(DateTimeFormatter.ofPattern("dd MMM yyyy")));
        dobInput.sendKeys(Keys.ENTER);
        return this;
    }

    public FormPage addSubject(String subject) {
        subjectsInput.sendKeys(subject);
        subjectsInput.sendKeys(Keys.ENTER);
        return this;
    }

    public FormPage tickHobby(String label) {
        driver.findElement(
                org.openqa.selenium.By.xpath("//label[normalize-space()='" + label + "']")
        ).click();
        return this;
    }

    public FormPage uploadPicture(String path) {
        uploadInput.sendKeys(path);
        return this;
    }

    public FormPage fillAddress(String v) {
        addressInput.clear();
        addressInput.sendKeys(v);
        return this;
    }

    public FormPage selectState(String state) {
        stateInput.sendKeys(state + Keys.ENTER);
        return this;
    }

    public FormPage selectCity(String city) {
        cityInput.sendKeys(city + Keys.ENTER);
        return this;
    }

    public FormPage submit() {
        removeObstructions();
        submitButton.click();
        return this;
    }

    public boolean isSuccessModalVisible() {
        return !modal.isEmpty() && modal.get(0).isDisplayed()
                && !modalTitle.isEmpty() && modalTitle.get(0).isDisplayed();
    }
}

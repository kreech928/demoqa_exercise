package demoqa.tests;

import demoqa.BaseTest;
import demoqa.pages.FormPage;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class FormTest extends BaseTest {

    @Test
    void shouldSubmitFormSuccessfully() {
        FormPage page = new FormPage(driver).openAt(baseUrl);
        page
                .fillFirstName("Jan")
                .fillLastName("Kowalski")
                .fillEmail("jan.kowalski@demoqa.com")
                .selectGender("Male")
                .fillMobile("5012345678")
                .setDob(1995, 7, 12)
                .addSubject("Maths")
                .addSubject("English")
                .tickHobby("Sports")
                .tickHobby("Reading")
                .fillAddress("ul. Testowa 1, 00-000 Warszawa")
                .selectState("NCR")
                .selectCity("Delhi")
                .submit();
        assertThat(page.isSuccessModalVisible()).isTrue();
    }

    @Test
    void shouldNotSubmitWithInvalidData() {
        FormPage page = new FormPage(driver).openAt(baseUrl);
        page
                .fillFirstName("Ala")
                .fillLastName("Makota")
                .fillEmail("not-an-email")
                .fillMobile("123")
                .submit();
        assertThat(page.isSuccessModalVisible()).isFalse();
    }
}

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.Assert.assertEquals;

import com.microsoft.playwright.options.WaitUntilState;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Keyboard.TypeOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import io.cucumber.java.BeforeAll;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.Before;
import io.cucumber.java.After;

public class StepDifinitions {
    private static Browser browser;
    private static Page page;
    private String actualDialogSendMessage;
    private String actualDialogNoSendMessage;
    private String actualDialogProductAdded;
    private String actualDialogCreditCard;

    String homepageURL = "https://www.demoblaze.com/index.html";
    String firstSelectedProductLocator = "Samsung galaxy s6";
    String secondSelectedProductLocator = "Sony vaio i7";
    String thirdSelectedProductLocator = "Samsung galaxy s7";
    String firstSelectedProductURL = "https://www.demoblaze.com/prod.html?idp_=1";
    String secondSelectedProductURL = "https://www.demoblaze.com/prod.html?idp_=9";
    String thirdSelectedProductURL = "https://www.demoblaze.com/prod.html?idp_=4";
    String homebuttonLocator = "li.nav-item.active"; //index 0
    String cartbuttonLocator = "a#cartur.nav-link";
    String needlessProductLocator = "tr.success";

    @BeforeAll
    public static void beforeAll() {
        Playwright playwright = Playwright.create();
        LaunchOptions LaunchOptions = new BrowserType.LaunchOptions().setHeadless(false);
        browser = playwright.chromium().launch(LaunchOptions);
    }

    @Before
    public void before() {
        page =  browser.newPage();
    }

    @After
    public void after() {
        page.close();
    }

    @Given("customer entered products store page")
    public void customer_entered_products_store_page() {
        page.navigate(homepageURL, new Page.NavigateOptions().setWaitUntil(WaitUntilState.LOAD));
    }

    @And("customer clicked Contact button")
    public void customer_clicked_Contact_button() {
        page.locator("a.nav-link").nth(1).click();
    }

    @And("customer clicked product name")
    public void customer_clicked_product_name() {
        customer_click_product_name_to_read_full_details();
    }

    @And("customer added product to cart")
    public void customer_added_product_to_cart() {
        page.getByText(firstSelectedProductLocator).nth(0).click();
        page.waitForSelector("a.btn.btn-success.btn-lg").click();
        page.waitForTimeout(10000);
    }

    @And("customer added three product to cart") 
    public void customer_added_three_product_to_cart() {
        page.onDialog(dialog -> {
            actualDialogProductAdded = dialog.message();
            // System.out.println(actualDialogSendMessage);
            dialog.accept();
        });
        // add first product
        page.getByText(firstSelectedProductLocator).nth(0).click();
        page.waitForSelector("a.btn.btn-success.btn-lg").click();
        page.waitForTimeout(10000);
        page.locator(homebuttonLocator).nth(0).click();
        // add second product
        page.getByText(secondSelectedProductLocator).nth(0).click();
        page.waitForSelector("a.btn.btn-success.btn-lg").click();
        page.waitForTimeout(10000);
        page.locator(homebuttonLocator).nth(0).click();
        // add third product
        page.getByText(thirdSelectedProductLocator).nth(0).click();
        page.waitForSelector("a.btn.btn-success.btn-lg").click();
        page.waitForTimeout(10000);
    }

    @And("customer clicked cart button")
    public void customer_clicked_cart_button() {
        page.locator(cartbuttonLocator).click();
        page.waitForSelector("tr.success");
        page.waitForTimeout(5000);
    }

    @And("customer clicked place order button")
    public void customer_clicked_place_order_button() {
        page.locator("button.btn.btn-success").click();
    }

    @When("customer click product name to read full details")
    public void customer_click_product_name_to_read_full_details() {
        page.getByText(firstSelectedProductLocator).nth(0).click();
        page.waitForSelector("a.btn.btn-success.btn-lg");
    }

    @When("customer click next button to see more products")
    public void customer_click_next_button_to_see_more_products() {
        page.waitForSelector("a.hrefch");
        page.locator("button#next2.page-link").click();
        page.waitForTimeout(10000); //if error please incress number
    }

    @When("customer click previous button to see previous products")
    public void customer_click_previous_button_to_see_previous_products() {
        page.waitForSelector("a.hrefch");
        page.locator("button#prev2.page-link").click();
        page.waitForTimeout(10000); //if error please incress number
    }

    @When("customer field contact {string} {string} {string} infomation and cliclk send message")
    public void customer_field_contact_infomation_and_cliclk_send_message(String email, String name, String message) {
        page.onDialog(dialog -> {
            actualDialogSendMessage = dialog.message();
            // System.out.println(actualDialogSendMessage);
            dialog.accept();
        });

        page.locator("input#recipient-email.form-control").click();
        page.keyboard().type(email, new TypeOptions().setDelay(50));
        page.locator("input#recipient-name.form-control").click();
        page.keyboard().type(name, new TypeOptions().setDelay(50));
        page.locator("textarea#message-text.form-control").click();
        page.keyboard().type(message, new TypeOptions().setDelay(50));
        page.locator("button.btn.btn-primary").nth(0).click();
    }

    @When("customer field some contact {string} {string} {string} infomation and cliclk send message")
    public void customer_field_some_contact_infomation_and_cliclk_send_message(String email, String name, String message) {
        page.onDialog(dialog -> {
            actualDialogProductAdded = dialog.message();
            // System.out.println(actualDialogNoSendMessage);
            dialog.accept();
        });

        page.locator("input#recipient-email.form-control").click();
        page.keyboard().type(email, new TypeOptions().setDelay(50));
        page.locator("input#recipient-name.form-control").click();
        page.keyboard().type(name, new TypeOptions().setDelay(50));
        page.locator("textarea#message-text.form-control").click();
        page.keyboard().type(message, new TypeOptions().setDelay(50));
        page.locator("button.btn.btn-primary").nth(0).click();
    }

    @When("customer click close button")
    public void customer_click_close_button() {
        page.locator("button.btn.btn-secondary").nth(0).click();
    }

    @When("customer click phones button")
    public void customer_click_phones_button() {
        page.locator("a#itemc.list-group-item").nth(0).click();
        page.waitForTimeout(10000);
    }

    @When("customer click laptops button")
    public void customer_click_laptops_button() {
        page.locator("a#itemc.list-group-item").nth(1).click();
        page.waitForTimeout(10000);
    }

    @When("customer click monitors button")
    public void customer_click_monitors_button() {
        page.locator("a#itemc.list-group-item").nth(2).click();
        page.waitForTimeout(10000);
    }

    @When("customer click add to cart button")
    public void customer_click_add_to_cart_button() {
        page.onDialog(dialog -> {
            actualDialogProductAdded = dialog.message();
            System.out.println(actualDialogProductAdded);
            dialog.accept();
        });
        page.locator("a.btn.btn-success.btn-lg").click();
        page.waitForTimeout(10000);
    }

    @When("customer click delete needless product")
    public void customer_click_delete_needless_product() {
        page.getByText("Delete").nth(0).click();
        page.waitForTimeout(10000);
    }

    @When("customer field valid {string} {string} {string} {string} {string} {string} information and purchase")
    public void customer_field_valid_information_and_purchase(String name, String country, String city, String creditCard, String month, String year) {     
        //fill name
        page.locator("input#name.form-control").click();
        page.keyboard().type(name, new TypeOptions().setDelay(50));
        //fill country
        page.locator("input#country.form-control").click();
        page.keyboard().type(country, new TypeOptions().setDelay(50));
        //fill city
        page.locator("input#city.form-control").click();
        page.keyboard().type(city, new TypeOptions().setDelay(50));
        //fill credit card
        page.locator("input#card.form-control").click();
        page.keyboard().type(creditCard, new TypeOptions().setDelay(50));
        //fill month
        page.locator("input#month.form-control").click();
        page.keyboard().type(month, new TypeOptions().setDelay(50));
        //fill year
        page.locator("input#year.form-control").click();
        page.keyboard().type(year, new TypeOptions().setDelay(50));
        page.locator("button.btn.btn-primary").nth(2).click();
        page.waitForTimeout(10000);
    }

    @When("customer field invalid {string} {string} {string} {string} {string} {string} credit card information and purchase")
    public void customer_field_invalid_credit_card_information_and_purchase(String name, String country, String city, String creditCard, String month, String year) {     
        page.onDialog(dialog -> {
            actualDialogCreditCard = dialog.message();
            System.out.println(actualDialogCreditCard);
            dialog.accept();
        });

        //fill name
        page.locator("input#name.form-control").click();
        page.keyboard().type(name, new TypeOptions().setDelay(50));
        //fill country
        page.locator("input#country.form-control").click();
        page.keyboard().type(country, new TypeOptions().setDelay(50));
        //fill city
        page.locator("input#city.form-control").click();
        page.keyboard().type(city, new TypeOptions().setDelay(50));
        //fill credit card
        page.locator("input#card.form-control").click();
        page.keyboard().type(creditCard, new TypeOptions().setDelay(50));
        //fill month
        page.locator("input#month.form-control").click();
        page.keyboard().type(month, new TypeOptions().setDelay(50));
        //fill year
        page.locator("input#year.form-control").click();
        page.keyboard().type(year, new TypeOptions().setDelay(50));
        page.locator("button.btn.btn-primary").nth(2).click();
        page.waitForTimeout(10000);
    }

    @When("customer field some {string} {string} {string} {string} {string} {string} information and purchase")
    public void customer_field_some__information_and_purchase(String name, String country, String city, String creditCard, String month, String year) {           
        // page.offDialog(dialog -> {});
        // page.onceDialog(dialog -> {
        //     actualDialogMissRequestField = dialog.message();
        //     System.out.println(actualDialogMissRequestField);
        //     dialog.accept();
        // });

        //fill name
        page.locator("input#name.form-control").click();
        page.keyboard().type(name, new TypeOptions().setDelay(50));
        //fill country
        page.locator("input#country.form-control").click();
        page.keyboard().type(country, new TypeOptions().setDelay(50));
        //fill city
        page.locator("input#city.form-control").click();
        page.keyboard().type(city, new TypeOptions().setDelay(50));
        //fill credit card
        page.locator("input#card.form-control").click();
        page.keyboard().type(creditCard, new TypeOptions().setDelay(50));
        //fill month
        page.locator("input#month.form-control").click();
        page.keyboard().type(month, new TypeOptions().setDelay(50));
        //fill year
        page.locator("input#year.form-control").click();
        page.keyboard().type(year, new TypeOptions().setDelay(50));
        page.locator("button.btn.btn-primary").nth(2).click();
        // page.waitForCondition(() -> actualDialogMissRequestField != null);
        page.waitForTimeout(10000);
    }

    @Then("customer should navigate to products details page")
    public void customer_should_navigate_to_products_details_page() {
        assertThat(page).hasURL(firstSelectedProductURL);
    }

    @Then("display should next products")
    public void display_should_next_products() {
        String expectnextpageProduct1 = "Apple monitor 24";
        String expectnextpageProduct2 = "MacBook air";
        String expectnextpageProduct3 = "Dell i7 8gb";
        String expectnextpageProduct4 = "2017 Dell 15.6 Inch";
        String expectnextpageProduct5 = "ASUS Full HD";
        String expectnextpageProduct6 = "MacBook Pro";
        assertThat(page.locator("a.hrefch").nth(0)).containsText(expectnextpageProduct1);
        assertThat(page.locator("a.hrefch").nth(1)).containsText(expectnextpageProduct2);
        assertThat(page.locator("a.hrefch").nth(2)).containsText(expectnextpageProduct3);
        assertThat(page.locator("a.hrefch").nth(3)).containsText(expectnextpageProduct4);
        assertThat(page.locator("a.hrefch").nth(4)).containsText(expectnextpageProduct5);
        assertThat(page.locator("a.hrefch").nth(5)).containsText(expectnextpageProduct6);
    }

    @Then("display should previous products")
    public void display_should_previous_products() {
        String expectnextpageProduct1 = "Nokia lumia 1520";
        String expectnextpageProduct2 = "Nexus 6";
        String expectnextpageProduct3 = "Samsung galaxy s7";
        String expectnextpageProduct4 = "Iphone 6 32gb";
        String expectnextpageProduct5 = "Sony xperia z5";
        String expectnextpageProduct6 = "HTC One M9";
        String expectnextpageProduct7 = "Sony vaio i5";
        String expectnextpageProduct8 = "Sony vaio i7";
        assertThat(page.locator("a.hrefch").nth(0)).containsText(expectnextpageProduct1);
        assertThat(page.locator("a.hrefch").nth(1)).containsText(expectnextpageProduct2);
        assertThat(page.locator("a.hrefch").nth(2)).containsText(expectnextpageProduct3);
        assertThat(page.locator("a.hrefch").nth(3)).containsText(expectnextpageProduct4);
        assertThat(page.locator("a.hrefch").nth(4)).containsText(expectnextpageProduct5);
        assertThat(page.locator("a.hrefch").nth(5)).containsText(expectnextpageProduct6);
        assertThat(page.locator("a.hrefch").nth(6)).containsText(expectnextpageProduct7);
        assertThat(page.locator("a.hrefch").nth(7)).containsText(expectnextpageProduct8);
    }

    @Then("message should be send")
    public void message_should_be_send() {
        String expectMessage = "Thanks for the message!!";
        assertEquals(expectMessage, actualDialogSendMessage);
        assertThat(page.locator("div.modal-content").nth(0)).isHidden();
    }

    @Then("message should not send")
    public void message_should_not_send() {
        String expectMessage = "Please fill out the form!!";
        assertEquals(expectMessage, actualDialogNoSendMessage);
        assertThat(page.locator("div.modal-content").nth(0)).isHidden();
    }

    @Then("new message should hidden")
    public void new_message_should_hidden() {
        assertThat(page.locator("h5#exampleModalLabel.modal-title")).isHidden();
    }

    @Then("display should show only phones product")
    public void display_should_show_only_phones_product() {
        String expectnextpageProduct1 = "Samsung galaxy s6";
        String expectnextpageProduct2 = "Nokia lumia 1520";
        String expectnextpageProduct3 = "Nexus 6";
        String expectnextpageProduct4 = "Samsung galaxy s7";
        String expectnextpageProduct5 = "Iphone 6 32gb";
        String expectnextpageProduct6 = "Sony xperia z5";
        String expectnextpageProduct7 = "HTC One M9";
        assertThat(page.locator("a.hrefch").nth(0)).containsText(expectnextpageProduct1);
        assertThat(page.locator("a.hrefch").nth(1)).containsText(expectnextpageProduct2);
        assertThat(page.locator("a.hrefch").nth(2)).containsText(expectnextpageProduct3);
        assertThat(page.locator("a.hrefch").nth(3)).containsText(expectnextpageProduct4);
        assertThat(page.locator("a.hrefch").nth(4)).containsText(expectnextpageProduct5);
        assertThat(page.locator("a.hrefch").nth(5)).containsText(expectnextpageProduct6);
        assertThat(page.locator("a.hrefch").nth(6)).containsText(expectnextpageProduct7);
    }

    @Then("display should show only laptops product")
    public void display_should_show_only_laptops_product() {
        String expectnextpageProduct1 = "Sony vaio i5";
        String expectnextpageProduct2 = "Sony vaio i7";
        String expectnextpageProduct3 = "MacBook air";
        String expectnextpageProduct4 = "Dell i7 8gb";
        String expectnextpageProduct5 = "2017 Dell 15.6 Inch";
        String expectnextpageProduct6 = "MacBook Pro";
        assertThat(page.locator("a.hrefch").nth(0)).containsText(expectnextpageProduct1);
        assertThat(page.locator("a.hrefch").nth(1)).containsText(expectnextpageProduct2);
        assertThat(page.locator("a.hrefch").nth(2)).containsText(expectnextpageProduct3);
        assertThat(page.locator("a.hrefch").nth(3)).containsText(expectnextpageProduct4);
        assertThat(page.locator("a.hrefch").nth(4)).containsText(expectnextpageProduct5);
        assertThat(page.locator("a.hrefch").nth(5)).containsText(expectnextpageProduct6);
    }

    @Then("display should show only monitors product")
    public void display_should_show_only_monitors_product() {
        String expectnextpageProduct1 = "Apple monitor 24";
        String expectnextpageProduct2 = "ASUS Full HD";
        assertThat(page.locator("a.hrefch").nth(0)).containsText(expectnextpageProduct1);
        assertThat(page.locator("a.hrefch").nth(1)).containsText(expectnextpageProduct2);
    }

    @Then("display should show product added massage")
    public void display_should_show_product_added_massage() {
        String expectMessage = "Product added";
        assertEquals(expectMessage, actualDialogProductAdded);
    }

    @Then("the product should be remove")
    public void the_product_should_be_remove() {
        assertThat(page.locator(needlessProductLocator)).isHidden();
    }

    @Then("total amount should cacutalte correctly")
    public void total_amount_should_cacutalte_correctly() {
        String TotalAmountLocator = "h3#totalp.panel-title";
        String firstProductPrice = page.locator("td").nth(6).textContent();
        String secondProductPrice = page.locator("td").nth(2).textContent();
        String thirdProductPrice = page.locator("td").nth(10).textContent();
        double expectTotalAmout = Double.parseDouble(firstProductPrice) + Double.parseDouble(secondProductPrice) + Double.parseDouble(thirdProductPrice);
        double actualTotalAmount = Double.parseDouble(page.locator(TotalAmountLocator).textContent());
        assertEquals(expectTotalAmout, actualTotalAmount, 0);
    }

    @Then("display should show purshase complete")
    public void display_should_show_purshase_complete() {
        assertThat(page.locator("div.sweet-alert.showSweetAlert.visible")).isVisible();
        page.locator("button.confirm.btn.btn-lg.btn-primary").click();
        assertThat(page).hasURL(homepageURL);
    }

    @Then("display should show credit card error message")
    public void display_should_show_credit_card_error_message() {
        String expectMessage = "Credit Card number must be a numeric value!";
        assertEquals(expectMessage, actualDialogCreditCard);
    }

    @Then("display should show miss request information error message")
    public void display_should_show_miss_request_information_error_message() {
        // String expectMessage = "Please fill out request information.";
        // System.out.println("Expected: " + expectMessage);
        // System.out.println("Actual: " + actualDialogMissRequestField);
        // assertEquals(expectMessage, actualDialogMissRequestField);
        assertThat(page.locator("div.sweet-alert.showSweetAlert.visible")).isHidden();
    }
}
 
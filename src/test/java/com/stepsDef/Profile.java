package com.stepsDef;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.pages.Cartpage;
import com.pages.Dellbasepage;
import com.pages.Delldesktoppage;
import com.pages.Dellgaminglaptoppage;
import com.pages.HPbasepage;
import com.pages.HomePage;
import com.pages.Hplaptopspage;
import com.pages.Lenovobasepage;
import com.pages.Lenovolaptoppage;
import com.parameters.ExcelReader;
import com.setup.BaseSteps;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Profile {
	WebDriver driver;
	HomePage homepage;
	HPbasepage hpbase;
	Lenovobasepage lenovobase;
	Lenovolaptoppage lenovolaptop;
	Dellbasepage dellbase;
	Delldesktoppage delldesktop;
	Cartpage cart;
	Dellgaminglaptoppage dellgaming;
	ExcelReader excel;
	Hplaptopspage hplaptops;
	//BackGround
	@Given("User is on the home page of the Best Buy application")
	public void user_is_on_the_home_page_of_the_best_buy_application() {
		driver = BaseSteps.chromedriver();
		homepage=new HomePage(driver);
	}
	@When("User click on menu")
	public void user_click_on_menu() {
	    homepage.menuclick();
	}
	@When("User click on brands option")
	public void user_click_on_brands_option() {
	    homepage.brandsclick();
	}
	//Scenario 1
	//Created By:Urvi Gupta
	//Reviewed By:SME
	//Motive:TO validate the navigation from home page to HP monitors Page
	@Given("User is brands option for Hp brand")
	public void user_is_brands_option_for_hp_brand() {
		hpbase=new HPbasepage(driver);
	}
	@When("click on HP brand option")
	public void click_on_hp_brand_option() {
		homepage.hpclick();
	}
	@When("click on US country option")
	public void click_on_us_country_option() {
	    homepage.usclick();
	}
	@When("click on HP monitors")
	public void click_on_hp_monitors() {
	    hpbase.hpmonitorclick();
	}
	@Then("It should be on HP monitors page successfully")
	public void it_should_be_on_hp_monitors_page_successfully() {
	   hpbase.verifyhpmonitorpage();
	}
	//Scenario 2
	//Created By:Urvi Gupta
	//Reviewed By:SME
	//Motive:TO validate the Exchange & Return policy link is working properly for Lenovo laptops
	@Given("User is on brands option for lenovo brand")
	public void user_is_on_brands_option_for_lenovo_brand() {
		homepage=new HomePage(driver);
		lenovobase=new Lenovobasepage(driver);
	    lenovolaptop=new Lenovolaptoppage(driver);
	}
	@When("click on lenovo brand option")
	public void click_on_lenovo_brand_option() {
	    homepage.lenovoclick();
	}
	@When("click on lenovo laptops")
	public void click_on_lenovo_laptops() {
		lenovobase.clicklenovolaptop();
	}
	@When("click on lenovo laptop product")
	public void click_on_lenovo_laptop_product() {
		lenovolaptop.lenovoproductclick();
	}
	@When("click on exchange and return policy link")
	public void click_on_exchange_and_return_policy_link() {
		lenovolaptop.returnclick();
	}
	@Then("It should navigate to its exchange and return policy page")
	public void it_should_navigate_to_its_exchange_and_return_policy_page() {
		 lenovolaptop.verifyreturnpolicypage();
	}
	//Scenario 3
	//Created By:Urvi Gupta
	//Reviewed By:SME
	//Motive:TO validate add to cart Functionality is working properly for Dell Desktops
	@Given("User is on brands option for dell brand")
	public void user_is_on_brands_option_for_dell_brand() {
	    dellbase=new Dellbasepage(driver);
	    delldesktop=new Delldesktoppage(driver);
	    cart=new Cartpage(driver);
	}
	@When("click on dell brand option")
	public void click_on_dell_brand_option() {
	    homepage.dellclick();
	}
	@When("click on dell desktops")
	public void click_on_dell_desktops() {
	    dellbase.delldesktopclick();
	}
	@When("click on dell desktop product")
	public void click_on_dell_desktop_product() {
	    delldesktop.delldesktopclick();
	}
	@When("click on add to cart button")
	public void click_on_add_to_cart_button() {
	    delldesktop.addtocartclick();
	}
	@When("click on go to cart button")
	public void click_on_go_to_cart_button() {
	    delldesktop.gotocartclick();
	}
	@Then("dell product should be added the cart")
	public void dell_product_should_be_added_the_cart() {
	    cart.verifyproductaddedtocart();
	}
	//Scenario 4
	//Created By:Urvi Gupta
	//Reviewed By:SME
	//Motive:TO validate remove from cart Functionality is working properly for Lenovo Gaming laptops
	@Given("User is on brand option for lenovo brand")
	public void user_is_on_brand_option_for_lenovo_brand() {
		lenovobase=new Lenovobasepage(driver);
	    lenovolaptop=new Lenovolaptoppage(driver);
	    cart=new Cartpage(driver);
	}
	@When("click on lenovo gaming laptops")
	public void click_on_lenovo_gaming_laptops() {
	    lenovobase.clicklenovogaminglaptop();
	}
	@When("click on lenovo gaming laptop product")
	public void click_on_lenovo_gaming_laptop_product() {
	    lenovolaptop.lenovogamingproductclick();
	}
	@When("click on add to cart button for lenovo")
	public void click_on_add_to_cart_button_for_lenovo() {
	   lenovolaptop.addtocartclick();
	}
	@When("click on go to cart button lenovo")
	public void click_on_go_to_cart_button_lenovo() {
	    lenovolaptop.gotocartclick();
	}
	@When("click on remove button")
	public void click_on_remove_button() {
	    cart.removeclick();
	}
	@Then("lenovo product should be removed from the cart")
	public void lenovo_product_should_be_removed_from_the_cart() {
	   cart.verifyproductremovedfromcart();
	}
	//Scenario 5
	//Created By:Urvi Gupta
	//Reviewed By:SME
	//Motive:TO validate Min and max price range filter is working properly for invalid input for Dell Gaming Laptops
	@Given("User is on brand option for dell brand")
	public void user_is_on_brand_option_for_dell_brand() {
		dellbase=new Dellbasepage(driver);
	    delldesktop=new Delldesktoppage(driver);
	    dellgaming=new Dellgaminglaptoppage(driver);
	    excel=new ExcelReader();
	}
	@When("click on dell gaming laptops")
	public void click_on_dell_gaming_laptops() {
	    dellbase.dellgaminglaptopclick();
	}
	@When("enter invalid min and max price range")
	public void enter_invalid_min_and_max_price_range(io.cucumber.datatable.DataTable dataTable) throws IOException {
		List<String> list=dataTable.asList();
		String[] cred=excel.loginReader(list.get(0));
		dellgaming.pricerange(cred[0], cred[1]);
	}
	@When("click on set button")
	public void click_on_set_button() {
	    dellgaming.settnclick();
	}
	@Then("error message will be displayed")
	public void error_message_will_be_displayed() {
	    dellgaming.verifyerrormessage();
	}
	//Scenario 6
	//Created By:Urvi Gupta
	//Reviewed By:SME
	//Motive:TO validate features input is working properlt for invalid input for HP Laptops
	@Given("User is brand option for Hp brand")
	public void user_is_brand_option_for_hp_brand() {
		hpbase=new HPbasepage(driver);
		hplaptops=new Hplaptopspage(driver);
		excel=new ExcelReader();
	}
	@When("click on hp laptops")
	public void click_on_hp_laptops() {
		hpbase.hplaptopclick();
	}
	@When("User enters the {int} and {int}")
	public void user_enters_the_and(Integer int1, Integer int2) throws IOException {
		String[] data=excel.getCred(int1, int2);
	    hplaptops.input(data[0]);
	}
	@Then("desired features products should be displayed {int} and {int}")
	public void desired_features_products_should_be_displayed_and(Integer int1, Integer int2) throws IOException {
		String[] data=excel.getCred(int1, int2);
		hplaptops.verifyfeaturesapplid(data[0]);
	}
	//ScreenShot Method
	@After
	public void tearDown(Scenario scenario) {
		final byte[] screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
		scenario.attach(screenshot, "image/png", scenario.getName());
	}
}

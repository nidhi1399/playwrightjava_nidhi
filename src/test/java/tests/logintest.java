package tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import base.basetest;

public class logintest extends basetest {
	@Test
	
	public void test() {
	    page.navigate("https://www.raynatours.com/");
	    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Visas Visas")).click();
	    page.navigate("https://www.raynatours.com/visas");
	    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Dubai Visa 5 (1 Reviews)")).click();
	    page.navigate("https://www.raynatours.com/visas/dubai-visa");
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("English / INR")).click();
	    page.getByText("Arab Emirate Dirham").click();
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Book Now")).click();
	    page.getByTestId("ResidencyInput.div[1]").getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Select")).click();
	    page.getByTestId("BaseTextInput.input").click();
	    page.getByTestId("BaseTextInput.input").fill("ind");
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("India").setExact(true)).click();
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Select")).click();
	    page.getByTestId("BaseTextInput.input").click();
	    page.getByTestId("BaseTextInput.input").fill("ind");
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Indian")).click();
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("More dates")).click();
	    page.getByTestId("DateInputVisa.button[1]").click();
	    page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("June")).click();
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("25")).nth(2).click();
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Normal")).click();
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("14 Days Dubai Single Entry")).click();
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Proceed to pay")).click();
	    page.getByPlaceholder("Enter your full name").click();
	    page.getByPlaceholder("Enter your full name").fill("nidhi test");
	    page.getByPlaceholder("Enter your email").click();
	    page.getByPlaceholder("Enter your email").fill("nidhi.k@technoheaven.net");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").click();
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("PageUp");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("PageUp");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("PageUp");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("PageUp");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("PageUp");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").click();
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("ArrowRight");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("ArrowRight");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("ArrowRight");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("ArrowRight");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("ArrowUp");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("ArrowUp");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("ArrowUp");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("ArrowUp");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("ArrowUp");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("Home");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("ArrowRight");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("ArrowRight");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("ArrowRight");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("ArrowRight");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("ArrowRight");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").press("NumLock");
	    page.getByTestId("PhoneNumberInput.div[2]").getByTestId("BaseTextInput.input").fill("4444444444");
	  }
	}



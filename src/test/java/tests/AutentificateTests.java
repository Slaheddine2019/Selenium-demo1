package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.AuthentificationPage;
import utils.CommandsUtils;
import utils.Setup;

public class AutentificateTests extends Setup {

	public AutentificateTests() throws IOException {

		super();

	}

	AuthentificationPage authentificationPage;
	CommandsUtils commands;
	

	@Test(priority = 2)
	public void loginWithValidCredentiels() throws IOException {

		authentificationPage = new AuthentificationPage();
		commands = new CommandsUtils();
		//utilisation des commandes utiles paramétrées 
		commands.WriteText(AuthentificationPage.username, prop.getProperty("valid.home.login"));
		commands.WriteText(AuthentificationPage.password, prop.getProperty("valid.home.password"));
		commands.clickButton(AuthentificationPage.LoginButton);
		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = "https://www.saucedemo.com/inventory.html";
		Assert.assertEquals(actualUrl, expectedUrl);

	}

	@Test(priority = 1)
	public void loginWithInValidCredentiels() throws IOException {

		authentificationPage = new AuthentificationPage();
		commands = new CommandsUtils();
		//utilisation des commandes utiles paramétrées 
		commands.WriteText(AuthentificationPage.username, prop.getProperty("Invalid.home.login"));
		commands.WriteText(AuthentificationPage.password, prop.getProperty("Invalid.home.password"));
		commands.clickButton(AuthentificationPage.LoginButton);
		String actualUrl = driver.getCurrentUrl();
		//J'ai mis un expected result erronné juste pour declencher une erreur
		String expectedUrl = "https://www.saucedemo.com";
		Assert.assertEquals(actualUrl, expectedUrl);

	}

}

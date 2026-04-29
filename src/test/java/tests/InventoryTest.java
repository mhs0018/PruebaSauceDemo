package test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.InventoryPage;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.*;

public class InventoryTest {

    private WebDriver driver;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void anadirUnProductoAlCarrito() {
        loginPage.login("standard_user", "secret_sauce");

        inventoryPage.anadirProductoAlCarrito("sauce-labs-backpack");

        assertEquals(1, inventoryPage.obtenerNumeroProductosCarrito(),
                "El contador del carrito debería mostrar 1");
    }

    @Test
    void anadirDosProductosAlCarrito() {
        loginPage.login("standard_user", "secret_sauce");

        inventoryPage.anadirProductoAlCarrito("sauce-labs-backpack");
        inventoryPage.anadirProductoAlCarrito("sauce-labs-bike-light");

        assertEquals(2, inventoryPage.obtenerNumeroProductosCarrito(),
                "El contador del carrito debería mostrar 2");
    }

    @Test
    void botonCambiaTrasAnadirProducto() {
        loginPage.login("standard_user", "secret_sauce");

        inventoryPage.anadirProductoAlCarrito("sauce-labs-backpack");

        // Tras añadir el producto, el botón cambia su ID a "remove-..." y su texto a "Remove"
        boolean botonRemoveAparece = inventoryPage.botonOTextoAparece("remove-sauce-labs-backpack");
        assertTrue(botonRemoveAparece, "El botón de Remove debería aparecer tras añadir el producto");

        String textoBoton = inventoryPage.obtenerTextoBoton("remove-sauce-labs-backpack");
        assertEquals("Remove", textoBoton, "El botón debe mostrar el texto 'Remove'");
    }
}

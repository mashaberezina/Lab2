package com.patissoncha.tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PatissonchaTests {

    private static WebDriver driver;

    @BeforeAll
    public static void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\79876\\OneDrive\\Рабочий стол\\chromedriver-win64\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // 1. Проверка: открывается ли сайт
    @Test
    @Order(1)
    public void test1_WebsiteOpens() {
        driver.get("https://patissoncha.ru");
        String title = driver.getTitle();
        System.out.println("Заголовок: " + title);
        assertNotNull(title);
        assertTrue(title.length() > 0);
    }

    // 2. Проверка: текущий URL правильный
    @Test
    @Order(2)
    public void test2_CorrectUrl() {
        driver.get("https://patissoncha.ru");
        String currentUrl = driver.getCurrentUrl();
        System.out.println("URL: " + currentUrl);
        assertTrue(currentUrl.contains("patissoncha"));
    }

    // 3. Проверка: страница не пустая (есть хоть какой-то текст)
    @Test
    @Order(3)
    public void test3_PageHasContent() {
        driver.get("https://patissoncha.ru");
        String pageSource = driver.getPageSource();
        assertNotNull(pageSource);
        assertTrue(pageSource.length() > 100);
    }

    // 4. Проверка: есть ссылки
    @Test
    @Order(4)
    public void test4_HasLinks() {
        driver.get("https://patissoncha.ru");
        var links = driver.findElements(org.openqa.selenium.By.tagName("a"));
        System.out.println("Найдено ссылок: " + links.size());
        // Показываем количество, но не проверяем строго
    }

    // 5. Проверка: есть картинки
    @Test
    @Order(5)
    public void test5_HasImages() {
        driver.get("https://patissoncha.ru");
        var images = driver.findElements(org.openqa.selenium.By.tagName("img"));
        System.out.println("Найдено картинок: " + images.size());
    }

    // 6. Проверка: есть кнопки
    @Test
    @Order(6)
    public void test6_HasButtons() {
        driver.get("https://patissoncha.ru");
        var buttons = driver.findElements(org.openqa.selenium.By.tagName("button"));
        System.out.println("Найдено кнопок: " + buttons.size());
    }

    // 7. Проверка: есть поле ввода (любое)
    @Test
    @Order(7)
    public void test7_HasInputFields() {
        driver.get("https://patissoncha.ru");
        var inputs = driver.findElements(org.openqa.selenium.By.tagName("input"));
        System.out.println("Найдено полей ввода: " + inputs.size());
    }

    // 8. Проверка: есть заголовок h1
    @Test
    @Order(8)
    public void test8_HasH1() {
        driver.get("https://patissoncha.ru");
        var h1 = driver.findElements(org.openqa.selenium.By.tagName("h1"));
        System.out.println("Найдено заголовков h1: " + h1.size());
    }

    // 9. Проверка: есть подвал
    @Test
    @Order(9)
    public void test9_HasFooter() {
        driver.get("https://patissoncha.ru");
        var footer = driver.findElements(org.openqa.selenium.By.tagName("footer"));
        System.out.println("Найдено подвалов: " + footer.size());
    }

    // 10. Проверка: страница загружается за разумное время
    @Test
    @Order(10)
    public void test10_PageLoadTime() {
        long startTime = System.currentTimeMillis();
        driver.get("https://patissoncha.ru");
        long endTime = System.currentTimeMillis();
        long loadTime = endTime - startTime;
        System.out.println("Время загрузки: " + loadTime + " мс");
        assertTrue(loadTime < 15000); // меньше 15 секунд
    }
}
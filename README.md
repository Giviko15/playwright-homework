
# Homework 1 - Playwright Getting Started

ტექნოლოგიები: Java, Maven, Playwright, TestNG, GitHub

პროექტი მოიცავს Playwright-ის საბაზისო სავარჯიშო ტესტებს (CommandsTest - pageTitleTest და searchTest,
NavigationTest, BrowserContextTest),
Constants კლასს და pom.xml კონფიგურაციას gettingStarted ბრენჩზე.

# პროექტის სტრუქტურა

- pom.xml` — Maven კონფიგურაცია (Playwright Java, TestNG და პლაგინები).
- src/main/java/ge/tbc/testautomation/data/Constants.java - URL-ები და მოსალოდნელი ტექსტური მნიშვნელობები.
- src/test/java/ge/tbc/testautomation/CommandsTest.java - BeforeClass, BeforeMethod, AfterClass, AfterMethod
- src/test/java/ge/tbc/testautomation/Tests.java - pageTitleTest და searchTest.
- src/test/java/ge/tbc/testautomation/NavigationTest.java - navigationTest`.
- src/test/java/ge/tbc/testautomation/BrowserContextTest.java - multipleContextsTest.
# Browser Launch Options და Chromium ფლაგები

- setHeadless(false): ხსნის Chromium-ს ვიზუალურ რეჟიმში, რომ ბრაუზერის ფანჯარა გამოჩნდეს.
- setSlowMo(200): თითოეულ მოქმედებას 200 მილიწამიან დაყოვნებას უმატებს, რათა მოქმედებების შესრულება გამოჩნდეს.
- setArgs(List.of("--window-size=1280,800")): Chromium-ს გადასცემს --window-size=1280,800, რითაც ბრაუზერის გარე ფანჯრის ზომა 1280×800-ზე დგება.

# ბრაუზერის ფანჯრის ზომა (Window Size) vs. გვერდის Viewport
Browser Window Size: ბრაუზერის მთლიანი გარე ფანჯრის ზომა - ჩარჩოებით,ტაბებით, მისამართის ველითა და სხვა ბრაუზერის პანელებით.
Page Viewport:უშუალოდ ვებგვერდის შიდა სამუშაო არე,ბრაუზერის პანელებისა და ფანჯრის ჩარჩოების გარეშე.
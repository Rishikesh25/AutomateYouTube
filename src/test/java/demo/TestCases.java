package demo;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Cell;


import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.time.Duration;
import java.util.List;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider{ // Lets us read the data
        ChromeDriver driver;
        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */
        @Test
public void testCase01() throws InterruptedException{
    
       // Assert you are on the correct URL
       String URL = "https://www.youtube.com/" ;
       driver.navigate().to(URL);
       Thread.sleep(1000);
       if(driver.getCurrentUrl().equals(URL)){
        System.out.println("You're on the correct URL");
        
       }  else
       System.out.println(("You're on wrong URL"));
               WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(14));

      WebElement ikonBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//yt-icon-button[@id='guide-button']")));
       ikonBtn.click();
// Thread.sleep(4500);
       
       WebElement about = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div//a[@href=\"https://www.youtube.com/about/\"]"))) ;
      // about.click();
   //Scroll into view
((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", about);
   // Wait until it’s actually clickable
about = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//a[@href='https://www.youtube.com/about/']")));

about.click();

     //  WebElement  message = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//p[@class=\"lb-font-display-3 lb-font-color-text-primary\"])[1]")));
      //section[@class="ytabout__content"]
  WebElement  message = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//section[@class=\"ytabout__content\"]")));

       System.out.println(message.getText());


                }

              @Test
public void testCase02() throws InterruptedException {
    String URL = "https://www.youtube.com/" ;
    driver.navigate().to(URL);

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

    // Open side menu (guide button)
    WebElement ikonBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("(//yt-icon-button[@id='guide-button'])[1]")));
    try {
        ikonBtn.click();
    } catch (Exception e) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", ikonBtn);
    }

    // Navigate to Movies/Films tab
    WebElement films = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[contains(@title,'Movies') or contains(@title,'Films')]")));
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", films);
    films.click();

    SoftAssert softAssert = new SoftAssert();

    
    WebElement topSellingSection = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//ytd-shelf-renderer[.//span[text()='Top selling']]")));
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", topSellingSection);

    // Scroll extreme right
    WebElement rightArrow = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[@aria-label='Next']")));
    for (int i = 0; i < 10; i++) {
        try {
            rightArrow.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", rightArrow);
        }
        Thread.sleep(600);
    }

    // Capture last movie card
    List<WebElement> movies = topSellingSection.findElements(By.xpath(".//ytd-grid-movie-renderer"));
    WebElement lastMovie = movies.get(movies.size() - 1);

    // Extract maturity rating
    String maturityRating = "NOT FOUND";
    try {
        maturityRating = lastMovie.findElement(By.xpath(".//span[contains(@class,'badge-style-type-simple')]")).getText();
    } catch (NoSuchElementException ignored) {}
    System.out.println("Maturity Rating: " + maturityRating);
    softAssert.assertTrue(!maturityRating.equalsIgnoreCase("A"),
            "Movie is not marked as 'A' Mature!");

    // Extract category/genre
    String category = "NOT FOUND";
    try {
        category = lastMovie.findElement(By.xpath(".//yt-formatted-string[@class='style-scope ytd-grid-movie-renderer']")).getText();
    } catch (NoSuchElementException ignored) {}
    System.out.println("Category: " + category);
    softAssert.assertTrue(
            !category.equalsIgnoreCase("Comedy") ||
            !category.equalsIgnoreCase("Animation") ||
            !category.equalsIgnoreCase("Drama"),
            "Category is not one of Comedy/Animation/Drama!"
    );

    // Assert all
    softAssert.assertAll();
}
        
   @Test        
public void testCase03() throws InterruptedException {
    String URL = "https://www.youtube.com/";
    driver.navigate().to(URL);

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    SoftAssert softAssert = new SoftAssert();
    JavascriptExecutor js = (JavascriptExecutor) driver;

    // Verify navigation
    softAssert.assertEquals(driver.getCurrentUrl(), URL, "Unexpected URL after navigation!");

    // Navigate to Music tab
    WebElement musicTab = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@id='endpoint' and @title='Music']")));
    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", musicTab);
    musicTab.click();

    // First shelf (section) under Music
    WebElement firstSection = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("(//div[@id='dismissible' and @class='style-scope ytd-rich-shelf-renderer'])[1]")));
    js.executeScript("arguments[0].scrollIntoView(true);", firstSection);

    // Find all playlist cards inside this section
    List<WebElement> playlists = firstSection.findElements(
            By.xpath(".//ytd-rich-item-renderer//yt-lockup-view-model"));

    // Assert that at least 1 playlist exists
    softAssert.assertTrue(playlists.size() > 0, "No playlists found in the first Music section!");

    // Get the last (rightmost in DOM order) playlist
    WebElement lastPlaylist = playlists.get((playlists.size() - 1));
    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", lastPlaylist);
        Thread.sleep(10000);
    // Extract playlist name
    WebElement titleElement = lastPlaylist.findElement(
            By.xpath("//h3//span[contains(@class,'yt-core-attributed-string yt-core-attributed-string--white-space-pre-wrap')]"));
    wait.until(driver -> !titleElement.getText().trim().isEmpty());
    String playlistName = titleElement.getText().trim();
    System.out.println("Rightmost Playlist Name: " + playlistName);

    // Extract track info (e.g. "50 songs")
    String trackInfo = "0";
    try {
        WebElement trackElement = lastPlaylist.findElement(
                By.xpath(".//span[contains(text(),'song')]"));
        wait.until(driver -> !trackElement.getText().trim().isEmpty());
        trackInfo = trackElement.getText().trim();
    } catch (NoSuchElementException ignored) {}

    System.out.println("Track Info: " + trackInfo);

    // Parse number from the text
    int trackCount = 0;
    try {
        trackCount = Integer.parseInt(trackInfo.replaceAll("[^0-9]", ""));
    } catch (Exception ignored) {}

    System.out.println("Parsed Track Count: " + trackCount);

    // Soft Assert → tracks <= 50
    softAssert.assertTrue(trackCount <= 50,
            "Track count exceeds 50! Found: " + trackCount);

    // Final assert
    softAssert.assertAll();
}


@Test
public void testCase04() throws InterruptedException {
    String URL = "https://www.youtube.com/";
    driver.navigate().to(URL);

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    SoftAssert softAssert = new SoftAssert();
    JavascriptExecutor js = (JavascriptExecutor) driver;

    // Verify navigation
    softAssert.assertTrue(driver.getCurrentUrl().startsWith(URL), "Unexpected URL after navigation!");

    // Accept consent dialogs if present
    try {
        WebElement agree = wait.withTimeout(Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button//*[normalize-space()='I agree']/ancestor::button")));
        agree.click();
    } catch (Exception ignored) {}

    // Navigate to News tab
    WebElement newsTab = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@title='News' or @aria-label='News' or normalize-space(text())='News']")));
    js.executeScript("arguments[0].scrollIntoView({block:'center'});", newsTab);
    newsTab.click();

    // Scroll to trigger lazy load
    js.executeScript("window.scrollBy(0, 2000);");
    Thread.sleep(2000);

    // Wait for Latest News Posts section
    wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//ytd-rich-item-renderer//ytd-post-renderer")));

    // Collect first 3 posts
    List<WebElement> newsPosts = driver.findElements(
            By.xpath("(//ytd-rich-item-renderer//ytd-post-renderer)[position()<=3]"));
    softAssert.assertTrue(newsPosts.size() > 0, "No news posts found!");

    int totalLikes = 0;

    for (int i = 0; i < newsPosts.size(); i++) {
        WebElement post = newsPosts.get(i);

        // Scroll post into view
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", post);

        // Wait for post content to appear (retry loop)
        String postText = "";
        int retries = 0;
        while (retries < 15) { // retry up to 15 seconds
            try {
                List<WebElement> titleEls = post.findElements(By.xpath(".//yt-formatted-string[@id='content-text']"));
                if (!titleEls.isEmpty() && !titleEls.get(0).getText().trim().isEmpty()) {
                    postText = titleEls.get(0).getText().trim();
                    break;
                }
            } catch (StaleElementReferenceException ignored) {}
            Thread.sleep(1000);
            retries++;
        }

        // Use same text for title and body (YouTube posts often have no separate body)
        String title = postText;
        String body = postText;

        // Likes
        int likes = 0;
        try {
            List<WebElement> likeEls = post.findElements(
                    By.xpath(".//span[@id='vote-count-middle'] | .//button[contains(@aria-label,'like')]"));
            if (!likeEls.isEmpty()) {
                String likesText = likeEls.get(0).getText().trim();
                if (likesText.isEmpty()) {
                    likesText = likeEls.get(0).getAttribute("aria-label");
                }
                if (likesText != null && !likesText.isEmpty()) {
                    likes = parseLikes(likesText);
                }
            }
        } catch (Exception ignored) {}

        totalLikes += likes;

        System.out.println("News Post " + (i + 1) + ":");
        System.out.println("Title: " + title);
        System.out.println("Body: " + body);
        System.out.println("Likes: " + likes);
        System.out.println("----------------------------");
    }

    System.out.println("Total Likes of first 3 posts: " + totalLikes);
    softAssert.assertAll();
}

/**
 * Helper to parse YouTube-style likes ("1.2K", "3M", "450")
 */
private int parseLikes(String text) {
    text = text.toUpperCase().replaceAll("[^0-9KM\\.]", "");
    if (text.endsWith("K")) return (int)(Double.parseDouble(text.replace("K","")) * 1000);
    if (text.endsWith("M")) return (int)(Double.parseDouble(text.replace("M","")) * 1_000_000);
    if (!text.isEmpty()) return Integer.parseInt(text);
    return 0;
}
@Test
  public void testCase05() throws Exception {
    JavascriptExecutor js = (JavascriptExecutor) driver;
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    // Step 1: Read search items from Excel
    List<String> searchItems = readExcel("src/test/resources/data.xlsx");

    // Step 2: Iterate over each search item
    for (String item : searchItems) {
        driver.get("https://www.youtube.com/");

        // Locate search box and enter keyword
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("search_query"))
        );
        searchBox.clear();
        searchBox.sendKeys(item);

        WebElement searchButton = driver.findElement(By.xpath("(//button[@aria-label=\"Search\"])[1]"));
        searchButton.click();

        // Wait until videos load
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//ytd-video-renderer | //ytd-grid-video-renderer")
        ));

        long totalViews = 0;
        int scrollCount = 0;
        int videoCount = 0;
        Set<String> seen = new HashSet<>();

        System.out.println("\n Searching for: " + item);

        // Keep scrolling until totalViews >= 10Cr or no new videos
        while (totalViews < 100_000_000 && scrollCount < 100) {
            List<WebElement> videos = driver.findElements(By.xpath("//ytd-video-renderer"));

            if (videos.isEmpty()) {
                System.out.println(" No videos found after scroll. Stopping.");
                break;
            }

            boolean newVideoFound = false;

            for (WebElement video : videos) {
                try {
                    String title = video.findElement(By.id("video-title")).getText().trim();
                    if (seen.contains(title)) continue; // skip duplicates
                    seen.add(title);

                    WebElement viewElement = video.findElement(
                            By.xpath(".//div[@id='metadata-line']/span[contains(text(),'views')]")
                    );
                    String text = viewElement.getText(); // e.g. "2.3M views"
                    long views = parseViews(text);

                    totalViews += views;
                    videoCount++;
                    newVideoFound = true;

                    System.out.println("   Video #" + videoCount +
                                       " | Title: " + title +
                                       " | Views: " + views +
                                       " | Total So Far: " + totalViews);

                    if (totalViews >= 100_000_000) break;
                } catch (Exception ignore) {
                    // skip ads, movies, etc.
                }
            }

            if (totalViews >= 100_000_000) break;

            if (!newVideoFound) {
                System.out.println(" No new videos loaded, stopping scroll.");
                break;
            }

            // Scroll down to the last video
            WebElement lastVideo = videos.get(videos.size() - 1);
            js.executeScript("arguments[0].scrollIntoView(true);", lastVideo);

            Thread.sleep(2000); // wait for new results
            scrollCount++;
            System.out.println("   ⬇ Scrolled " + scrollCount + " times...");
        }

        System.out.println(" Finished search for: " + item +
                           " | Total Videos Counted: " + videoCount +
                           " | Total Views: " + totalViews +
                           " | Scrolls Used: " + scrollCount);
    }
}

    // --- Helper Methods ---

    

private long parseViews(String text) {
    try {
        // Remove everything except numbers, dots, and K/M/B
        text = text.toUpperCase().replaceAll("[^0-9\\.KMB]", "").trim();

        if (text.endsWith("K")) {
            return (long)(Double.parseDouble(text.replace("K","").trim()) * 1_000);
        } else if (text.endsWith("M")) {
            return (long)(Double.parseDouble(text.replace("M","").trim()) * 1_000_000);
        } else if (text.endsWith("B")) {
            return (long)(Double.parseDouble(text.replace("B","").trim()) * 1_000_000_000);
        } else {
            return Long.parseLong(text.replaceAll("[^0-9]", ""));
        }
    } catch (Exception e) {
        System.out.println("Failed to parse views from: '" + text + "'");
        return 0; // fail gracefully
    }
}



    private List<String> readExcel(String path) throws Exception {
    List<String> items = new ArrayList<>();
    FileInputStream fis = new FileInputStream(new File(path));
    Workbook wb = new XSSFWorkbook(fis);
    org.apache.poi.ss.usermodel.Sheet sheet = wb.getSheetAt(0);

    boolean isFirstRow = true;
    for (Row row : sheet) {
        if (isFirstRow) {  // skip header row
            isFirstRow = false;
            continue;
        }
        org.apache.poi.ss.usermodel.Cell cell = row.getCell(0);
        if (cell != null) {
            items.add(cell.getStringCellValue().trim());
        }
    }
    wb.close();
    fis.close();
    return items;
}




                 

        
        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();
        }

       @AfterTest
public void endTest() {
    if (driver != null) {
        driver.close();
        driver.quit();
        driver = null; // mark driver as destroyed
    }
}
}
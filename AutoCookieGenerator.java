package com.frogking.chromedriver;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

/**
 * Tự động tạo cookie hợp lệ cho trang thangtech.com
 */
public class AutoCookieGenerator {

    public static List<Cookie> generateValidCookies() {
        List<Cookie> cookies = new ArrayList<>();
        Random rand = new Random();

        // Cookie session
        String sessionId = randomAlphaNum(32, rand);
        cookies.add(new Cookie.Builder("PHPSESSID", sessionId)
                .domain("thangtech.com")
                .path("/")
                .isHttpOnly(true)
                .isSecure(false)
                .expiresOn(new Date(System.currentTimeMillis() + 86400000)) // 1 ngày
                .build());

        // Cookie user login (nếu có)
        String userId = String.valueOf(rand.nextInt(1000000) + 1000);
        cookies.add(new Cookie.Builder("user_id", userId)
                .domain("thangtech.com")
                .path("/")
                .isHttpOnly(false)
                .isSecure(false)
                .expiresOn(new Date(System.currentTimeMillis() + 86400000))
                .build());

        // Cookie tracking
        String visitorId = randomAlphaNum(16, rand);
        cookies.add(new Cookie.Builder("visitor_id", visitorId)
                .domain("thangtech.com")
                .path("/")
                .isHttpOnly(false)
                .isSecure(false)
                .expiresOn(new Date(System.currentTimeMillis() + 2592000 * 1000)) // 30 ngày
                .build());

        // Cookie Google Analytics (nếu trang có)
        String gaVal = "GA1.2." + rand.nextInt(999999999) + "." + (System.currentTimeMillis() / 1000);
        cookies.add(new Cookie.Builder("_ga", gaVal)
                .domain("thangtech.com")
                .path("/")
                .expiresOn(new Date(System.currentTimeMillis() + 63072000 * 1000)) // 2 năm
                .build());

        // Cookie anti-bot phổ biến
        String abid = randomAlphaNum(24, rand);
        cookies.add(new Cookie.Builder("abid", abid)
                .domain("thangtech.com")
                .path("/")
                .isHttpOnly(true)
                .isSecure(false)
                .expiresOn(new Date(System.currentTimeMillis() + 86400000))
                .build());

        return cookies;
    }

    public static void addCookiesToDriver(WebDriver driver, List<Cookie> cookies, String url) {
        driver.get(url); // Truy cập trang để khởi tạo context
        for (Cookie cookie : cookies) {
            driver.manage().addCookie(cookie);
        }
        driver.navigate().refresh(); // Tải lại trang để cookie có hiệu lực
    }

    private static String randomAlphaNum(int len, Random rand) {
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            sb.append(chars.charAt(rand.nextInt(chars.length())));
        }
        return sb.toString();
    }
}
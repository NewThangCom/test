package com.frogking.chromedriver;

import com.frogking.chromedriver.ChromeDriverBuilder;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.Cookie;
import java.util.Map;
import java.util.List;

public class Test {

    public static void main(String[] args) {

        String driver_home = "/home/thang/Desktop/tiktok/driver/chromedriver-linux64/chromedriver";
        System.setProperty("webdriver.chrome.driver", driver_home);
        String targetUrl = "https://bot.sannysoft.com/";
        String userAgentFile = "/home/thang/Desktop/popads/user-agent";

        ChromeOptions chrome_options = new ChromeOptions();
        chrome_options.addArguments("--window-size=1920,1080");
        chrome_options.addArguments("--disable-blink-features=AutomationControlled");
        chrome_options.addArguments("--disable-dev-shm-usage");
        chrome_options.addArguments("--disable-infobars");
        chrome_options.addArguments("--no-sandbox");

        // --- User-Agent ---
        String fakeUserAgent = fakeFunction.getRandomUserAgent(userAgentFile);
        if (!fakeUserAgent.isEmpty()) {
            chrome_options.addArguments("--user-agent=" + fakeUserAgent);
        } else {
            System.out.println("Không có user-agent nào được chọn!");
        }

        ChromeDriver chromeDriver1 = new ChromeDriverBuilder()
                .build(chrome_options, driver_home);
     // Patch plugins/mimeTypes đúng chuẩn Chrome thật
        chromeDriver1.executeScript(
            "function FakePluginArray(){this.length=2;" +
            "this[0]={name:'Chrome PDF Viewer', filename:'internal-pdf-viewer', description:'Portable Document Format', length:1};" +
            "this[1]={name:'Native Client', filename:'internal-nacl-plugin', description:'Native Client Executable', length:1};}" +
            "FakePluginArray.prototype = Object.create(Array.prototype);" +
            "Object.defineProperty(navigator, 'plugins', {get: function(){ return new FakePluginArray(); }});" +
            "function FakeMimeTypeArray(){this.length=2;" +
            "this[0]={type:'application/pdf', description:'Portable Document Format', suffixes:'pdf', enabledPlugin:navigator.plugins[0]};" +
            "this[1]={type:'application/x-nacl', description:'Native Client Executable', suffixes:'', enabledPlugin:navigator.plugins[1]};}" +
            "FakeMimeTypeArray.prototype = Object.create(Array.prototype);" +
            "Object.defineProperty(navigator, 'mimeTypes', {get: function(){ return new FakeMimeTypeArray(); }});"
        );

        // Patch platform cho đúng với userAgent
        String ua = chromeDriver1.executeScript("return navigator.userAgent;").toString().toLowerCase();
        String platform = "Win32";
        if (ua.contains("linux")) platform = "Linux x86_64";
        else if (ua.contains("macintosh")) platform = "MacIntel";
        chromeDriver1.executeScript("Object.defineProperty(navigator, 'platform', {get: () => '" + platform + "'});");

        // Patch webdriver thành undefined
        chromeDriver1.executeScript("Object.defineProperty(navigator, 'webdriver', {get: () => undefined});");

        // Patch window.chrome đầy đủ, không lỗi
        chromeDriver1.executeScript(
            "if (!window.chrome) window.chrome = {};" +
            "window.chrome.runtime = {connect: function(){}, sendMessage: function(){}};" +
            "window.chrome.webstore = {onInstallStageChanged: {}, onDownloadProgress: {}, install: function(){}};" +
            "window.chrome.app = {isInstalled: false};" +
            "window.chrome.csi = function(){};" +
            "window.chrome.loadTimes = function(){};"
        );

        // Patch Canvas fingerprint random hóa
        chromeDriver1.executeScript(
            "if(window.HTMLCanvasElement && HTMLCanvasElement.prototype){" +
            "HTMLCanvasElement.prototype.toDataURL=function(){return 'data:image/png;base64,'+(Math.random().toString(36).substr(2,32));};}"
        );

        // --- Fake các HTTP headers ---
        Map<String, Object> headers = fakeFunction.getFakeHeaders();
        chromeDriver1.executeCdpCommand("Network.setExtraHTTPHeaders", Map.of("headers", headers));

        chromeDriver1.get(targetUrl);

        // --- Patch fingerprint & Fake toàn bộ navigator, screen, chrome, touch, ... ---
        fakeFunction.fakeNavigatorProperties(chromeDriver1, fakeUserAgent);

        // --- Fake Cookies sử dụng AutoCookieGenerator ---
        List<Cookie> cookies = AutoCookieGenerator.generateValidCookies();
        for (Cookie cookie : cookies) {
            chromeDriver1.manage().addCookie(cookie);
        }

        // --- Đặt lại các thuộc tính sau khi refresh ---
        chromeDriver1.navigate().refresh();
        fakeFunction.fakeAfterRefresh(chromeDriver1, fakeUserAgent);

        // --- Thực hiện thao tác tự nhiên ---
        try { Thread.sleep(3000); } catch (Exception e) {}
        // Di chuyển chuột, cuộn, click tự nhiên hơn
        chromeDriver1.executeScript(
            "for(let i=0;i<10;i++){setTimeout(()=>window.dispatchEvent(new MouseEvent('mousemove',{clientX:Math.random()*window.innerWidth,clientY:Math.random()*window.innerHeight,bubbles:true})),i*200);}" +
            "for(let i=0;i<3;i++){setTimeout(()=>window.dispatchEvent(new MouseEvent('click',{clientX:Math.random()*window.innerWidth,clientY:Math.random()*window.innerHeight,bubbles:true})),i*500);}" +
            "for(let i=0;i<3;i++){setTimeout(()=>window.scrollTo(0,Math.random()*window.innerHeight),i*700);}"
        );
        try { Thread.sleep(5000); } catch (Exception e) {}

        String pageTitle = chromeDriver1.getTitle();
        System.out.println("Title trang: " + pageTitle);
        chromeDriver1.quit();
    }
    
    
    
    
    
    
    
    
    
    
    
}
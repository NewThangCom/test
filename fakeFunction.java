package com.frogking.chromedriver;


import java.util.List;
import java.util.Random;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;

import java.util.Map;
import java.util.HashMap;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;

public class fakeFunction {

    public static String getRandomUserAgent(String filePath) {
        try {
            List<String> agents = Files.readAllLines(Paths.get(filePath), StandardCharsets.UTF_8);
            agents.removeIf(String::isBlank);
            if (agents.isEmpty()) return "";
            Random rand = new Random();
            return agents.get(rand.nextInt(agents.size()));
        } catch (Exception e) {
            System.out.println("Không đọc được file user-agent.txt: " + e.getMessage());
            return "";
        }
    }

    public static ChromeDriverService getChromeDriverService(String driver_home) {
        return new org.openqa.selenium.chrome.ChromeDriverService.Builder()
            .usingDriverExecutable(new java.io.File(driver_home))
            .usingAnyFreePort()
            .build();
    }

    public static Map<String, Object> getFakeHeaders() {
        Map<String, Object> headers = new HashMap<>();
        headers.put("Referer", "https://www.google.com/");
        headers.put("Accept-Language", getRandomAcceptLanguage());
        headers.put("Accept-Encoding", getRandomAcceptEncoding());
        headers.put("Connection", getRandomConnection());
        return headers;
    }

    public static String getRandomAcceptLanguage() {
        String[] langs = {
            "vi-VN,vi;q=0.9,en-US;q=0.8,en;q=0.7",
            "vi;q=0.9,en;q=0.8",
            "vi,en-US;q=0.9,en;q=0.8",
            "vi-VN;q=0.8,en-US;q=0.7,en;q=0.6",
            "vi,en;q=0.9"
        };
        Random rand = new Random();
        return langs[rand.nextInt(langs.length)];
    }

    public static String getRandomAcceptEncoding() {
        String[] encodings = {
            "gzip, deflate, br",
            "gzip, deflate",
            "gzip, br",
            "gzip"
        };
        Random rand = new Random();
        return encodings[rand.nextInt(encodings.length)];
    }

    public static String getRandomConnection() {
        String[] connections = {
            "keep-alive",
            "close",
            "Keep-Alive"
        };
        Random rand = new Random();
        return connections[rand.nextInt(connections.length)];
    }


    public static int getRandomHardwareConcurrency() {
        int[] cores = {4, 6, 8};
        return cores[new Random().nextInt(cores.length)];
    }

    public static int getRandomDeviceMemory() {
        int[] mems = {4, 6, 8};
        return mems[new Random().nextInt(mems.length)];
    }

    public static int[][] getScreenSizesForUserAgent(String userAgent) {
        userAgent = userAgent.toLowerCase();
        if (userAgent.contains("windows")) {
            return new int[][]{
                {1366, 768}, {1920, 1080}, {1600, 900}, {1440, 900}, {1280, 1024}, {1536, 864},
                {2560, 1440}, {1680, 1050}, {1024, 768}, {1920, 1200}, {3840, 2160}
            };
        } else if (userAgent.contains("macintosh") || userAgent.contains("mac os x")) {
            return new int[][]{
                {1440, 900}, {1280, 800}, {2560, 1600}, {2880, 1800}, {2304, 1440},
                {1680, 1050}, {1920, 1080}, {2560, 1440}, {5120, 2880}
            };
        } else if (userAgent.contains("linux")) {
            return new int[][]{
                {1366, 768}, {1920, 1080}, {1600, 900}, {1440, 900}, {1280, 1024},
                {2560, 1440}, {1024, 768}, {3840, 2160}
            };
        } else if (userAgent.contains("android")) {
            return new int[][]{
                {360, 640}, {412, 915}, {480, 800}, {1080, 1920}, {720, 1280}, {1440, 2560}
            };
        } else if (userAgent.contains("iphone") || userAgent.contains("ipad")) {
            return new int[][]{
                {375, 667}, {414, 896}, {390, 844}, {768, 1024}, {1024, 1366},
                {828, 1792}, {1242, 2688}
            };
        } else {
            // Mặc định: tất cả PC phổ biến
            return new int[][]{
                {1366, 768}, {1920, 1080}, {1600, 900}, {1440, 900},
                {1280, 800}, {1280, 1024}, {1536, 864}, {2560, 1440},
                {1680, 1050}, {1024, 768}, {1920, 1200}, {3840, 2160}
            };
        }
    }

    public static double[] getDevicePixelRatiosForUserAgent(String userAgent) {
        userAgent = userAgent.toLowerCase();
        if (userAgent.contains("windows") || userAgent.contains("linux")) {
            return new double[]{1.0, 1.25, 1.5, 2.0};
        } else if (userAgent.contains("macintosh") || userAgent.contains("mac os x")) {
            return new double[]{1.0, 2.0, 2.5, 3.0};
        } else if (userAgent.contains("android") || userAgent.contains("iphone") || userAgent.contains("ipad")) {
            return new double[]{2.0, 2.5, 3.0, 1.5};
        } else {
            return new double[]{1.0, 1.25, 1.5, 2.0};
        }
    }

    public static int[] getRandomScreenSizeByUserAgent(String userAgent) {
        int[][] sizes = getScreenSizesForUserAgent(userAgent);
        Random rand = new Random();
        return sizes[rand.nextInt(sizes.length)];
    }

    public static double getRandomDevicePixelRatioByUserAgent(String userAgent) {
        double[] ratios = getDevicePixelRatiosForUserAgent(userAgent);
        Random rand = new Random();
        return ratios[rand.nextInt(ratios.length)];
    }

    public static boolean isMobileUserAgent(String userAgent) {
        userAgent = userAgent.toLowerCase();
        return userAgent.contains("android") ||
               userAgent.contains("iphone") ||
               userAgent.contains("ipad") ||
               userAgent.contains("mobile");
    }

    public static String getPluginScript() {
        return
            "function FakePluginArray(){" +
            "  this.length=3;" +
            "  this[0]={name:'Chrome PDF Plugin', filename:'internal-pdf-viewer', description:'Portable Document Format', length:1};" +
            "  this[1]={name:'Chrome PDF Viewer', filename:'mhjfbmdgcfjbbpaeojofohoefgiehjai', description:'', length:1};" +
            "  this[2]={name:'Native Client', filename:'internal-nacl-plugin', description:'', length:1};" +
            "}" +
            "FakePluginArray.prototype = Object.create(Array.prototype);" +
            "Object.defineProperty(navigator, 'plugins', {get: function(){ return new FakePluginArray(); }});" +
            "function FakeMimeTypeArray(){" +
            "  this.length=3;" +
            "  this[0]={type:'application/pdf', description:'Portable Document Format', suffixes:'pdf', enabledPlugin:navigator.plugins[0]};" +
            "  this[1]={type:'application/x-google-chrome-pdf', description:'Portable Document Format', suffixes:'pdf', enabledPlugin:navigator.plugins[1]};" +
            "  this[2]={type:'application/x-nacl', description:'Native Client Executable', suffixes:'', enabledPlugin:navigator.plugins[2]};" +
            "}" +
            "FakeMimeTypeArray.prototype = Object.create(Array.prototype);" +
            "Object.defineProperty(navigator, 'mimeTypes', {get: function(){ return new FakeMimeTypeArray(); }});";
    }

    public static String getScreenScript(String userAgent) {
        int[] screenSize = getRandomScreenSizeByUserAgent(userAgent);
        double devicePixelRatio = getRandomDevicePixelRatioByUserAgent(userAgent);
        return
            "Object.defineProperty(window.screen, 'width', {get: function(){return " + screenSize[0] + ";}});" +
            "Object.defineProperty(window.screen, 'height', {get: function(){return " + screenSize[1] + ";}});" +
            "Object.defineProperty(window, 'devicePixelRatio', {get: function(){return " + devicePixelRatio + ";}});";
    }

    public static String getTouchScript(String userAgent) {
        if (!isMobileUserAgent(userAgent)) return "";
        return
            "window.ontouchstart = true;" +
            "window.ontouchend = true;" +
            "document.ontouchstart = true;" +
            "document.ontouchend = true;" +
            "if (typeof window.TouchEvent === 'undefined') {" +
            "  window.TouchEvent = function(){};" +
            "}" +
            "Object.defineProperty(navigator, 'maxTouchPoints', {get: () => 5});";
    }

    public static String getChromeObjectScript() {
        return
            "if (!window.chrome) window.chrome = {};" +
            "window.chrome.runtime = {};" +
            "window.chrome.loadTimes = function(){};" +
            "window.chrome.csi = function(){};" +
            "window.chrome.app = {isInstalled: false};";
    }

    public static String getHistoryScript() {
        // Giá trị lịch sử khác 0, ví dụ cho phổ biến là 2-5 (random)
        int historyLen = 2 + new Random().nextInt(4); // từ 2 đến 5
        return "Object.defineProperty(window.history, 'length', {get: function(){return " + historyLen + ";}});";
    }

// ... các function khác giữ nguyên




 // ... phần đầu và các function khác giữ nguyên

    // Fake LocalStorage, SessionStorage với dữ liệu truy cập thật giả lập
    public static String getStorageScript() {
        // Dữ liệu truy cập thật thường là token, visited, language, lastLogin, userId, ...
        return ""
            + "try {"
            + "  localStorage.setItem('visited', 'true');"
            + "  localStorage.setItem('token', 'fake_token_1234567890');"
            + "  localStorage.setItem('lastLogin', '" + System.currentTimeMillis() + "');"
            + "  localStorage.setItem('lang', 'vi-VN');"
            + "  sessionStorage.setItem('session_id', 'sess_" + (100000 + new java.util.Random().nextInt(900000)) + "');"
            + "  sessionStorage.setItem('auth', 'yes');"
            + "} catch (e) {}";
    }

    // Fake IndexedDB với 1 object store có dữ liệu
    public static String getIndexedDBScript() {
        // Tạo database 'appdb', objectStore 'user', lưu mẫu user info
        return ""
            + "try {"
            + "  var req = indexedDB.open('appdb', 1);"
            + "  req.onupgradeneeded = function(event) {"
            + "    var db = event.target.result;"
            + "    if (!db.objectStoreNames.contains('user')) {"
            + "      var store = db.createObjectStore('user', {keyPath: 'id'});"
            + "      store.createIndex('name', 'name', {unique: false});"
            + "    }"
            + "  };"
            + "  req.onsuccess = function(event) {"
            + "    var db = event.target.result;"
            + "    var tx = db.transaction('user', 'readwrite');"
            + "    var store = tx.objectStore('user');"
            + "    store.put({id: 1, name: 'thang', lastLogin: '" + System.currentTimeMillis() + "', lang: 'vi-VN'});"
            + "  };"
            + "} catch (e) {}";
    }


// ... phần còn lại giữ nguyên
    
    
 // ... các function khác giữ nguyên

    // Fake WebGL fingerprint (renderer, vendor, kết quả render) theo user-agent và thông số màn hình, devicePixelRatio
    public static String getWebGLScript(String userAgent) {
        userAgent = userAgent.toLowerCase();
        java.util.Random rand = new java.util.Random();

        // Chọn vendor & renderer theo loại thiết bị
        String vendor = "Google Inc.";
        String renderer = "ANGLE (Google Inc., OpenGL)";
        if (userAgent.contains("windows")) {
            vendor = "NVIDIA Corporation";
            renderer = "NVIDIA GeForce GTX 1050/PCIe/SSE2";
        } else if (userAgent.contains("macintosh") || userAgent.contains("mac os x")) {
            vendor = "Apple Inc.";
            renderer = "Apple M1";
        } else if (userAgent.contains("linux")) {
            vendor = "Intel Inc.";
            renderer = "Mesa Intel(R) UHD Graphics 620 (KBL GT2)";
        } else if (userAgent.contains("android")) {
            vendor = "Qualcomm";
            renderer = "Adreno (TM) 640";
        } else if (userAgent.contains("iphone") || userAgent.contains("ipad")) {
            vendor = "Apple Inc.";
            renderer = "Apple A14 GPU";
        }

        // Lấy các thông số màn hình/dpr đã fake ở trên
        int[] screenSize = getRandomScreenSizeByUserAgent(userAgent);
        double devicePixelRatio = getRandomDevicePixelRatioByUserAgent(userAgent);

        // Kết quả giả lập getParameter sẽ phụ thuộc vào user-agent và các giá trị trên
        return ""
            + "try {"
            + "  var getWebGLContext = function(canvas) {"
            + "    return canvas.getContext('webgl') || canvas.getContext('experimental-webgl');"
            + "  };"
            + "  var _origGetParameter;"
            + "  var _fakeWebGLVendor = '" + vendor + "';"
            + "  var _fakeWebGLRenderer = '" + renderer + " [" + screenSize[0] + "x" + screenSize[1] + "@" + devicePixelRatio + "]';"
            + "  var _fakeWebGLUnmaskedVendor = _fakeWebGLVendor;"
            + "  var _fakeWebGLUnmaskedRenderer = _fakeWebGLRenderer;"
            + "  [window.WebGLRenderingContext, window.WebGL2RenderingContext].forEach(function(ctx) {"
            + "    if (ctx && ctx.prototype) {"
            + "      if (!_origGetParameter) {"
            + "        _origGetParameter = ctx.prototype.getParameter;"
            + "      }"
            + "      ctx.prototype.getParameter = function(param) {"
            + "        // WebGL debug extension constants"
            + "        if (param === 37445) return _fakeWebGLUnmaskedVendor;"    // UNMASKED_VENDOR_WEBGL"
            + "        if (param === 37446) return _fakeWebGLUnmaskedRenderer;" // UNMASKED_RENDERER_WEBGL"
            + "        if (param === 7936) return _fakeWebGLVendor;"           // VENDOR"
            + "        if (param === 7937) return _fakeWebGLRenderer;"         // RENDERER"
            + "        return _origGetParameter.apply(this, arguments);"
            + "      };"
            + "    }"
            + "  });"
            + "  // Fake buffer, shader precision, v.v."
            + "  if (window.WebGLRenderingContext && window.WebGLRenderingContext.prototype) {"
            + "    window.WebGLRenderingContext.prototype.getShaderPrecisionFormat = function() {"
            + "      return {rangeMin: 127, rangeMax: 255, precision: 23};"
            + "    };"
            + "    window.WebGLRenderingContext.prototype.bufferData = function() {"
            + "      return undefined;"
            + "    };"
            + "  }"
            + "} catch (e) {}";
    }


// ... phần còn lại giữ nguyên
 // ... các function khác giữ nguyên

    // Fake Canvas fingerprint (toDataURL/toBlob/getImageData) ngẫu nhiên, tuân theo user-agent và các giá trị trước đó


// ... phần còn lại giữ nguyên
    
 // ... các function khác giữ nguyên

    // Fake AudioContext fingerprint (createAnalyser, getFloatFrequencyData, sampleRate...) ngẫu nhiên, tuân theo user-agent và các giá trị trước đó
    public static String getAudioContextScript(String userAgent) {
        userAgent = userAgent.toLowerCase();
        java.util.Random rand = new java.util.Random();

        // Chọn sampleRate theo loại thiết bị
        int sampleRate = 44100;
        if (userAgent.contains("windows")) sampleRate = 48000;
        else if (userAgent.contains("macintosh") || userAgent.contains("mac os x")) sampleRate = 44100;
        else if (userAgent.contains("linux")) sampleRate = 48000;
        else if (userAgent.contains("android")) sampleRate = 44100;
        else if (userAgent.contains("iphone") || userAgent.contains("ipad")) sampleRate = 44100;

        // Sinh buffer fingerprint ngẫu nhiên nhưng nhất quán cho user-agent
        int fakeBufferVal = Math.abs((userAgent + sampleRate + rand.nextInt(100000)).hashCode()) % 1000 + 100;
        float fakeFloatVal = (float) (rand.nextDouble() * 2 - 1); // giá trị float [-1, 1]

        return ""
            + "try {"
            + "  var ctxs = [window.AudioContext, window.webkitAudioContext];"
            + "  ctxs.forEach(function(ctx) {"
            + "    if (ctx && ctx.prototype) {"
            + "      // Fake sampleRate"
            + "      Object.defineProperty(ctx.prototype, 'sampleRate', {get: function(){return " + sampleRate + ";}});"
            + "      // Fake createAnalyser"
            + "      var origCreateAnalyser = ctx.prototype.createAnalyser;"
            + "      ctx.prototype.createAnalyser = function() {"
            + "        var analyser = origCreateAnalyser ? origCreateAnalyser.apply(this, arguments) : {};"
            + "        // Fake getFloatFrequencyData"
            + "        analyser.getFloatFrequencyData = function(arr) {"
            + "          for (var i = 0; i < arr.length; ++i) arr[i] = " + fakeFloatVal + ";"
            + "        };"
            + "        // Fake fingerprint buffer"
            + "        analyser.frequencyBinCount = " + fakeBufferVal + ";"
            + "        return analyser;"
            + "      };"
            + "    }"
            + "  });"
            + "} catch (e) {}";
    }


// ... phần còn lại giữ nguyên
    
 // ... các function khác giữ nguyên

    // Fake Timezone (Intl.DateTimeFormat().resolvedOptions().timeZone và Date.getTimezoneOffset)
    // Ngẫu nhiên, phù hợp với user-agent và IP/location (ở đây sẽ lấy phổ biến cho từng quốc gia user-agent)
    public static String getTimezoneScript(String userAgent) {
        userAgent = userAgent.toLowerCase();
        java.util.Random rand = new java.util.Random();

        // Chọn múi giờ phổ biến theo user-agent/location
        String[] timezones;
        int[] offsets;
        if (userAgent.contains("windows") || userAgent.contains("linux") || userAgent.contains("macintosh") || userAgent.contains("mac os x")) {
            // Mặc định giả lập IP Việt Nam
            timezones = new String[]{"Asia/Ho_Chi_Minh", "Asia/Bangkok", "Asia/Phnom_Penh"};
            offsets = new int[]{-420, -420, -420}; // UTC+7:00
        } else if (userAgent.contains("android") || userAgent.contains("iphone") || userAgent.contains("ipad")) {
            // Di động giả lập Đông Nam Á
            timezones = new String[]{"Asia/Ho_Chi_Minh", "Asia/Jakarta", "Asia/Bangkok"};
            offsets = new int[]{-420, -420, -420};
        } else {
            // fallback: UTC+7
            timezones = new String[]{"Asia/Ho_Chi_Minh"};
            offsets = new int[]{-420};
        }
        int idx = rand.nextInt(timezones.length);
        String tz = timezones[idx];
        int offset = offsets[idx];

        return ""
            + "try {"
            + "  // Fake Intl.DateTimeFormat().resolvedOptions().timeZone"
            + "  if (window.Intl && window.Intl.DateTimeFormat) {"
            + "    var orig = Intl.DateTimeFormat.prototype.resolvedOptions;"
            + "    Intl.DateTimeFormat.prototype.resolvedOptions = function() {"
            + "      var options = orig.apply(this, arguments);"
            + "      options.timeZone = '" + tz + "';"
            + "      return options;"
            + "    };"
            + "  }"
            + "  // Fake Date.prototype.getTimezoneOffset"
            + "  Date.prototype._getTimezoneOffset = Date.prototype.getTimezoneOffset;"
            + "  Date.prototype.getTimezoneOffset = function() {"
            + "    return " + offset + ";"
            + "  };"
            + "} catch (e) {}";
    }


// ... phần còn lại giữ nguyên
    
    
 // ... các function khác giữ nguyên

    // Fake font detection (giả lập danh sách font phổ biến của máy thật, ngẫu nhiên theo user-agent và các giá trị đã fake trước đó)
    public static String getFontScript(String userAgent) {
        userAgent = userAgent.toLowerCase();
        java.util.Random rand = new java.util.Random();

        // Chọn font theo user-agent
        String[] windowsFonts = {
            "Arial", "Calibri", "Cambria", "Courier New", "Georgia",
            "Segoe UI", "Times New Roman", "Trebuchet MS", "Verdana", "Tahoma"
        };
        String[] macFonts = {
            "Arial", "Helvetica", "Menlo", "Geneva", "Monaco",
            "Times", "Verdana", "Trebuchet MS", "Comic Sans MS", "Lucida Grande"
        };
        String[] linuxFonts = {
            "DejaVu Sans", "Liberation Sans", "Ubuntu", "FreeSans", "Nimbus Sans",
            "Arial", "Verdana", "Times New Roman", "Courier New"
        };
        String[] mobileFonts = {
            "Roboto", "Arial", "Droid Sans", "Helvetica Neue", "San Francisco",
            "Segoe UI", "Verdana", "Tahoma"
        };

        String[] fonts;
        if (userAgent.contains("windows")) {
            fonts = windowsFonts;
        } else if (userAgent.contains("macintosh") || userAgent.contains("mac os x")) {
            fonts = macFonts;
        } else if (userAgent.contains("linux")) {
            fonts = linuxFonts;
        } else if (userAgent.contains("android") || userAgent.contains("iphone") || userAgent.contains("ipad")) {
            fonts = mobileFonts;
        } else {
            fonts = windowsFonts;
        }

        // Chọn ngẫu nhiên 6-9 fonts
        int fontCount = 6 + rand.nextInt(4);
        StringBuilder fontList = new StringBuilder();
        java.util.List<String> fontPool = java.util.Arrays.asList(fonts);
        java.util.Collections.shuffle(fontPool, rand);
        for (int i = 0; i < fontCount; ++i) {
            fontList.append("'").append(fontPool.get(i)).append("',");
        }
        if (fontList.length() > 0) fontList.setLength(fontList.length() - 1); // bỏ dấu phẩy cuối

        // Fake kết quả font detection qua window.navigator.fonts (nếu có) hoặc script phổ biến
        return ""
            + "try {"
            + "  // Fake navigator.fonts nếu trình duyệt hỗ trợ (Chrome mới)"
            + "  if (navigator.fonts) {"
            + "    navigator.fonts.query = function() {"
            + "      return Promise.resolve([" + fontList.toString() + "]);"
            + "    };"
            + "  }"
            + "  // Fake font detection qua script phổ biến: window._fakeFontList"
            + "  window._fakeFontList = [" + fontList.toString() + "];"
            + "  // Có thể bổ sung hook cho các thư viện phát hiện font (custom script tùy web)"
            + "} catch(e) {}";
    }



// ... phần còn lại giữ nguyên
    
 // ... các function khác giữ nguyên

    // Fake Permission API (notification, camera, microphone) ngẫu nhiên, tuân theo user-agent và các giá trị đã fake trước đó
    public static String getPermissionScript(String userAgent) {
        userAgent = userAgent.toLowerCase();
        java.util.Random rand = new java.util.Random();

        // Sinh trạng thái ngẫu nhiên cho từng permission
        String[] states = {"granted", "denied", "prompt"};
        String notificationStatus = states[rand.nextInt(states.length)];
        String cameraStatus = states[rand.nextInt(states.length)];
        String micStatus = states[rand.nextInt(states.length)];

        // Có thể tuân theo user-agent: desktop thường prompt/denied, mobile thường prompt/granted
        if (isMobileUserAgent(userAgent)) {
            cameraStatus = states[0 + rand.nextInt(2)]; // granted hoặc denied
            micStatus = states[0 + rand.nextInt(2)];
        }

        return ""
            + "try {"
            + "  if (window.navigator && window.navigator.permissions) {"
            + "    var origQuery = window.navigator.permissions.query;"
            + "    window.navigator.permissions.query = function(params) {"
            + "      var name = params && params.name;"
            + "      if (name === 'notifications') {"
            + "        return Promise.resolve({state: '" + notificationStatus + "'});"
            + "      }"
            + "      if (name === 'camera') {"
            + "        return Promise.resolve({state: '" + cameraStatus + "'});"
            + "      }"
            + "      if (name === 'microphone') {"
            + "        return Promise.resolve({state: '" + micStatus + "'});"
            + "      }"
            + "      // fallback: gọi hàm gốc"
            + "      return origQuery.apply(window.navigator.permissions, arguments);"
            + "    };"
            + "  }"
            + "} catch (e) {}";
    }


// ... phần còn lại giữ nguyên
    
    
 // ... các function khác giữ nguyên

    // Fake Behavioral Data: mô phỏng thao tác chuột, cuộn trang, click, thời gian ở trang (random, tuân theo user-agent)

    
    
    
    
 // ... các function khác giữ nguyên

    // Fake Behavioral Data: mô phỏng thao tác chuột, cuộn trang, click, thời gian ở trang (random, tuân theo user-agent)
    public static String getBehaviorScript(String userAgent) {
        userAgent = userAgent.toLowerCase();
        java.util.Random rand = new java.util.Random();

        // Thời gian ở trang (giả lập từ 5s - 120s)
        int timeOnPage = 5 + rand.nextInt(116);

        // Số thao tác chuột (di chuyển, click, cuộn) ngẫu nhiên
        int mouseMoves = 10 + rand.nextInt(30);
        int clicks = 1 + rand.nextInt(5);
        int scrolls = 1 + rand.nextInt(4);

        // Tọa độ click (tuân theo loại thiết bị & kích thước màn hình đã random trước đó)
        int[] screenSize = getRandomScreenSizeByUserAgent(userAgent);
        int maxX = screenSize[0] - 1;
        int maxY = screenSize[1] - 1;

        StringBuilder mouseMoveEvents = new StringBuilder();
        for (int i = 0; i < mouseMoves; i++) {
            int x = rand.nextInt(maxX + 1);
            int y = rand.nextInt(maxY + 1);
            mouseMoveEvents.append("setTimeout(function(){window.dispatchEvent(new MouseEvent('mousemove',{clientX:")
                .append(x).append(",clientY:").append(y).append(",bubbles:true}));},").append(100*i).append(");");
        }

        StringBuilder clickEvents = new StringBuilder();
        for (int i = 0; i < clicks; i++) {
            int x = rand.nextInt(maxX + 1);
            int y = rand.nextInt(maxY + 1);
            clickEvents.append("setTimeout(function(){window.dispatchEvent(new MouseEvent('click',{clientX:")
                .append(x).append(",clientY:").append(y).append(",bubbles:true}));},").append(300*i).append(");");
        }

        StringBuilder scrollEvents = new StringBuilder();
        for (int i = 0; i < scrolls; i++) {
            int y = rand.nextInt(screenSize[1]);
            scrollEvents.append("setTimeout(function(){window.scrollTo(0,").append(y).append(");},").append(500*i).append(");");
        }

        // Fake thời gian ở trang (page visibility + unload)
        String pageTimeScript =
            "window._fakeTimeOnPage = " + timeOnPage + ";"
            + "window._fakePageEnter = Date.now();"
            + "window._fakePageLeave = null;"
            + "window.addEventListener('beforeunload',function(){window._fakePageLeave=Date.now();window._fakePageDuration=window._fakePageLeave-window._fakePageEnter;});";

        return ""
            + "try {"
            + mouseMoveEvents.toString()
            + clickEvents.toString()
            + scrollEvents.toString()
            + pageTimeScript
            + "} catch (e) {}";
    }


// ... phần còn lại giữ nguyên
    
    
 // ... các function khác giữ nguyên

    // Fake extension, font, device info (ngẫu nhiên, tuân theo user-agent và các giá trị đã fake trước đó)
    public static String getExtraAttributesScript(String userAgent) {
        userAgent = userAgent.toLowerCase();
        java.util.Random rand = new java.util.Random();

        // Extension info: số lượng extension cài đặt, tên ngẫu nhiên
        int numExt = 1 + rand.nextInt(6);
        String[] extNames = {"Adblock", "DarkReader", "Grammarly", "Honey", "uBlock", "MetaMask", "LastPass", "Pocket", "Bitwarden"};
        java.util.Collections.shuffle(java.util.Arrays.asList(extNames), rand);
        StringBuilder extList = new StringBuilder();
        for (int i = 0; i < numExt; ++i) {
            extList.append("'").append(extNames[i]).append("',");
        }
        if (extList.length() > 0) extList.setLength(extList.length() - 1);

        // Font info đã có nhưng có thể bổ sung số lượng font, font mặc định
        int fontCount = 5 + rand.nextInt(5);
        String[] allFonts = {
            "Arial", "Verdana", "Tahoma", "Times New Roman", "Courier New",
            "Roboto", "Segoe UI", "Geneva", "Menlo", "Ubuntu", "San Francisco"
        };
        java.util.Collections.shuffle(java.util.Arrays.asList(allFonts), rand);
        StringBuilder fontDetails = new StringBuilder();
        for (int i = 0; i < fontCount; ++i) {
            fontDetails.append("'").append(allFonts[i]).append("',");
        }
        if (fontDetails.length() > 0) fontDetails.setLength(fontDetails.length() - 1);

        // Device info: deviceMemory, hardwareConcurrency, platform, model, vendor
        int deviceMemory = getRandomDeviceMemory();
        int hardwareConcurrency = getRandomHardwareConcurrency();
        String platform = getPlatformFromUserAgent(userAgent);
        String[] models = {"SM-G991B", "iPhone13,4", "Pixel 7 Pro", "MacBookPro16,1", "ThinkPad X1"};
        String[] vendors = {"Samsung", "Apple", "Google", "Lenovo", "Dell"};
        String model = models[rand.nextInt(models.length)];
        String vendor = vendors[rand.nextInt(vendors.length)];
        String deviceType = isMobileUserAgent(userAgent) ? "mobile" : "desktop";

        return ""
            + "try {"
            // Fake extension attributes
            + "window._fakeExtensions = [" + extList.toString() + "];"
            + "Object.defineProperty(navigator, 'extensions', {get: function(){return window._fakeExtensions;}});"
            // Fake font attributes
            + "window._fakeFontDetails = [" + fontDetails.toString() + "];"
            + "Object.defineProperty(navigator, 'fontCount', {get: function(){return " + fontCount + ";}});"
            + "Object.defineProperty(navigator, 'defaultFont', {get: function(){return '" + allFonts[0] + "';}});"
            // Fake device info
            + "Object.defineProperty(navigator, 'deviceMemory', {get: function(){return " + deviceMemory + ";}});"
            + "Object.defineProperty(navigator, 'hardwareConcurrency', {get: function(){return " + hardwareConcurrency + ";}});"
            + "Object.defineProperty(navigator, 'platform', {get: function(){return '" + platform + "';}});"
            + "window._fakeDeviceInfo = {"
            + "type: '" + deviceType + "',"
            + "model: '" + model + "',"
            + "vendor: '" + vendor + "',"
            + "platform: '" + platform + "',"
            + "memory: " + deviceMemory + ","
            + "cpu: " + hardwareConcurrency
            + "};"
            + "} catch (e) {}";
    }


// ... phần còn lại giữ nguyên
    public static void patchWebDriverDetection(ChromeDriver driver) {
        // Fake navigator.webdriver, window.webdriver, window.selenium, document.$cdc_asdjflasutopfhvcZLmcfl_, window.chrome, etc.
        driver.executeScript("Object.defineProperty(navigator, 'webdriver', {get: () => undefined});");
        driver.executeScript("window.webdriver = undefined; window.selenium = undefined;");
        driver.executeScript("try { delete window.cdc_asdjflasutopfhvcZLmcfl_; } catch(e) {}");
        driver.executeScript("try { delete document.$cdc_asdjflasutopfhvcZLmcfl_; } catch(e) {}");
        driver.executeScript("Object.defineProperty(window, 'chrome', {get: function(){return {runtime:{},app:{isInstalled:false},csi:function(){},loadTimes:function(){}}}});");
        driver.executeScript("Object.defineProperty(window, 'external', {get: function(){return undefined;}});");
        driver.executeScript("Object.defineProperty(window, 'domAutomation', {get: function(){return undefined;}});");
        driver.executeScript("Object.defineProperty(window, 'domAutomationController', {get: function(){return undefined;}});");
        driver.executeScript("Object.defineProperty(window, 'navigator', {get: function(){return navigator;}});");
        driver.executeScript("Object.defineProperty(window, 'navigator', {value: navigator});");
    }

    // PATCH Chrome object các thuộc tính thường lỗi
    public static void patchChromeObject(ChromeDriver driver) {
        // Bổ sung object/fake các thuộc tính Chrome thường lỗi
        driver.executeScript(
            "if (!window.chrome) window.chrome = {};" +
            "window.chrome.runtime = {connect: function(){}, sendMessage: function(){}};" +
            "window.chrome.webstore = {onInstallStageChanged: {}, onDownloadProgress: {}, install: function(){}};" +
            "window.chrome.app = {isInstalled: false};" +
            "window.chrome.csi = function(){};" +
            "window.chrome.loadTimes = function(){};"
        );
    }

    // PATCH các lỗi native code/resOverflow
    public static void patchNativeCode(ChromeDriver driver) {
        // Fake function toString trả về [native code]
        driver.executeScript(
            "window._nativeCode = function(){}; window._nativeCode.toString = function(){ return 'function () { [native code] }';};"
        );
    }

    // PATCH DevToolsActivePort dấu vết
    public static void patchDevToolsPort(ChromeDriver driver) {
        // Xóa dấu vết file DevToolsActivePort (chỉ làm được nếu tự launch Chrome)
        // Nếu cần, launch Chrome với --disable-dev-shm-usage, --disable-blink-features=AutomationControlled
    }

    // PATCH extension detection
    public static void patchExtensionDetection(ChromeDriver driver) {
        // Xóa dấu vết extension
        driver.executeScript("Object.defineProperty(navigator, 'extensions', {get: function(){return undefined;}});");
    }

    // PATCH geolocation, connection, battery, mediaDevices
    public static void patchExtraFingerprint(ChromeDriver driver) {
        // Geolocation
        driver.executeScript(
            "navigator.geolocation.getCurrentPosition = function(success, error){success({coords:{latitude:10.762622,longitude:106.660172,accuracy:100}});};"
        );
        // Connection
        driver.executeScript(
            "Object.defineProperty(navigator, 'connection', {get: function(){return {effectiveType: '4g', downlink: 10, rtt: 50}}});"
        );
        // Battery
        driver.executeScript(
            "navigator.getBattery = function(){return Promise.resolve({charging:true,level:1});};"
        );
        // MediaDevices
        driver.executeScript(
            "Object.defineProperty(navigator, 'mediaDevices', {get: function(){return {enumerateDevices:function(){return Promise.resolve([{kind:'videoinput'},{kind:'audioinput'}]);}}}});"
        );
    }

    // PATCH window properties
    public static void patchWindowProperties(ChromeDriver driver) {
        driver.executeScript("Object.defineProperty(document, 'hasFocus', {get: function(){return function(){return true;}}});");
    }

    // Call tất cả patch trên
    public static void patchAll(ChromeDriver driver) {
        patchWebDriverDetection(driver);
        patchChromeObject(driver);
        patchNativeCode(driver);
        patchExtensionDetection(driver);
        patchDevToolsPort(driver);
        patchExtraFingerprint(driver);
        patchWindowProperties(driver);
    }

    // Fake toàn bộ properties như cũ + patch nâng cao

    
    
    


    // Hàm chính để fake toàn bộ fingerprint, gọi các patch và các hàm fake đặc biệt

    
    
    
    

    // PATCH fingerprint nâng cao

    // Hàm chính để fake fingerprint, gọi các patch và fake khác

    // Gọi lại fake fingerprint sau khi refresh trang
    
    
    

    // PATCH fingerprint nâng cao

    // Hàm chính để fake fingerprint, gọi các patch và fake khác

    // Gọi lại fake fingerprint sau khi refresh trang

    
    
    
    
    

    // PATCH fingerprint nâng cao

    // Hàm chính để fake fingerprint, gọi các patch và fake khác
    public static void fakeNavigatorProperties(ChromeDriver driver, String fakeUserAgent) {
        patchAll(driver, fakeUserAgent);

        // Các đoạn fake fingerprint khác
        driver.executeScript(getPluginScript());
        driver.executeScript(getScreenScript(fakeUserAgent));
        driver.executeScript(getHistoryScript());
        if (isMobileUserAgent(fakeUserAgent)) {
            driver.executeScript(getTouchScript(fakeUserAgent));
        }
        driver.executeScript("Object.defineProperty(navigator, 'hardwareConcurrency', {get: () => " + getRandomHardwareConcurrency() + "});");
        driver.executeScript("Object.defineProperty(navigator, 'deviceMemory', {get: () => " + getRandomDeviceMemory() + "});");
        driver.executeScript(getStorageScript());
        driver.executeScript(getIndexedDBScript());
        driver.executeScript(getWebGLScript(fakeUserAgent));
        driver.executeScript(getCanvasScript(fakeUserAgent));
        driver.executeScript(getAudioContextScript(fakeUserAgent));
        driver.executeScript(getTimezoneScript(fakeUserAgent));
        driver.executeScript(getFontScript(fakeUserAgent));
        driver.executeScript(getPermissionScript(fakeUserAgent));
        driver.executeScript(getBehaviorScript(fakeUserAgent));
        driver.executeScript(getExtraAttributesScript(fakeUserAgent));
    }

    public static void fakeAfterRefresh(ChromeDriver driver, String fakeUserAgent) {
        fakeNavigatorProperties(driver, fakeUserAgent);
    }
    
    
    
    
    
    
    
    
    
    
    
    
    


// Sửa lại cho đúng loại plugin/mimeType, KHÔNG liệt kê nhiều loại PDF Viewer, chỉ đúng với Chrome thật

// Sửa lại patchAll: đồng bộ platform với userAgent, patch webdriver luôn là undefined, không để true/false
public static void patchAll(ChromeDriver driver, String fakeUserAgent) {
    // 1. Xóa triệt để các dấu vết Selenium/WebDriver và patch webdriver là undefined
    driver.executeScript(
        "Object.defineProperty(navigator, 'webdriver', {get: () => undefined});" +
        "window.webdriver=undefined; window.selenium=undefined;" +
        "try{delete window.cdc_asdjflasutopfhvcZLmcfl_;}catch(e){};" +
        "try{delete document.$cdc_asdjflasutopfhvcZLmcfl_;}catch(e){};"
    );
    // 2. Patch Chrome object & các hàm, tránh TypeError cho detailChrome
    driver.executeScript(
        "if (!window.chrome) window.chrome = {};" +
        "window.chrome.runtime = {" +
        "  connect: function(){return {constructor:function(){}};}, " +
        "  sendMessage: function(){return {constructor:function(){}};}, " +
        "  id: '', " +
        "  constructor: function(){}" +
        "};" +
        "window.chrome.webstore = {" +
        "  onInstallStageChanged: {}, " +
        "  onDownloadProgress: {}, " +
        "  install: function(){return {constructor:function(){}};}, " +
        "  constructor: function(){}" +
        "};" +
        "window.chrome.app = {isInstalled: false, constructor: function(){}};" +
        "window.chrome.csi = function(){return function(){};};" +
        "window.chrome.loadTimes = function(){return function(){};};"
    );
    // 3. Patch platform cho đúng với userAgent (nếu UA là Windows thì platform phải Win32, Linux thì Linux x86_64...)
    String platform = getPlatformFromUserAgent(fakeUserAgent);
    driver.executeScript("Object.defineProperty(navigator, 'platform', {get: () => '" + platform + "'});");
    // 4. Patch languages cho tự nhiên
    driver.executeScript("Object.defineProperty(navigator, 'languages', {get: () => ['vi-VN','en-US','en']});");
    // 5. Patch fingerprint nâng cao khác (không patch sâu prototype)
    driver.executeScript(
        "navigator.geolocation.getCurrentPosition = function(success, error){success({coords:{latitude:10.762622,longitude:106.660172,accuracy:100}});};" +
        "Object.defineProperty(navigator, 'connection', {get: function(){return {effectiveType: '4g', downlink: 10, rtt: 50}}});" +
        "navigator.getBattery = function(){return Promise.resolve({charging:true,level:1});};" +
        "Object.defineProperty(navigator, 'mediaDevices', {get: function(){return {enumerateDevices:function(){return Promise.resolve([{kind:'videoinput'},{kind:'audioinput'}]);}}}});" +
        "Object.defineProperty(document, 'hasFocus', {get: function(){return function(){return true;}}});"
    );
}

// Sửa lại Canvas fingerprint: random hóa, không phải toàn số 0
public static String getCanvasScript(String userAgent) {
    userAgent = userAgent.toLowerCase();
    java.util.Random rand = new java.util.Random();

    int[] screenSize = getRandomScreenSizeByUserAgent(userAgent);
    double devicePixelRatio = getRandomDevicePixelRatioByUserAgent(userAgent);

    // Sinh dữ liệu ngẫu nhiên nhưng nhất quán cho user-agent (ví dụ một chuỗi base64 giả lập)
    String fakeHash = Integer.toHexString((userAgent + screenSize[0] + screenSize[1] + devicePixelRatio + rand.nextInt(100000)).hashCode());
    String fakeDataURL = "data:image/png;base64," + fakeHash + "ZmFrZV9jYW52YXNfZmluZ2VycHJpbnQ=";

    return ""
        + "try {"
        + "  [HTMLCanvasElement].forEach(function(elem) {"
        + "    if (elem && elem.prototype) {"
        + "      // Fake toDataURL"
        + "      elem.prototype._toDataURL = elem.prototype.toDataURL;"
        + "      elem.prototype.toDataURL = function() {"
        + "        return '" + fakeDataURL + "';"
        + "      };"
        + "      // Fake toBlob"
        + "      elem.prototype._toBlob = elem.prototype.toBlob;"
        + "      elem.prototype.toBlob = function(callback) {"
        + "        var arr = atob('" + fakeHash + "ZmFrZV9jYW52YXNfZmluZ2VycHJpbnQ=');"
        + "        var blob = new Blob([arr], {type: 'image/png'});"
        + "        callback(blob);"
        + "      };"
        + "    }"
        + "  });"
        + "  // Fake getImageData"
        + "  if (window.CanvasRenderingContext2D && window.CanvasRenderingContext2D.prototype) {"
        + "    window.CanvasRenderingContext2D.prototype._getImageData = window.CanvasRenderingContext2D.prototype.getImageData;"
        + "    window.CanvasRenderingContext2D.prototype.getImageData = function(x, y, w, h) {"
        + "      var imgData = this._getImageData ? this._getImageData(x, y, w, h) : {data: []};"
        + "      for (var i = 0; i < w * h * 4; ++i) { imgData.data[i] = " + (rand.nextInt(256)) + "; }"
        + "      return imgData;"
        + "    };"
        + "  }"
        + "} catch (e) {}";
}

// Sửa getPlatformFromUserAgent: trả về đúng platform cho từng loại user-agent
public static String getPlatformFromUserAgent(String userAgent) {
    userAgent = userAgent.toLowerCase();
    if (userAgent.contains("windows")) return "Win32";
    if (userAgent.contains("linux")) return "Linux x86_64";
    if (userAgent.contains("macintosh") || userAgent.contains("mac os x")) return "MacIntel";
    if (userAgent.contains("android")) return "Linux armv7l";
    if (userAgent.contains("iphone") || userAgent.contains("ipad")) return "iPhone";
    return "Win32";
}



    
}
# MovieDay 電影院線上訂票系統

## 專案介紹（Project Overview）

使用 Vue 3、Spring Boot、Spring Security 與 Oracle Database 開發的電影院線上訂票系統。

本專案採用前後端分離架構，模擬電影院官方網站及完整線上訂票流程，提供電影資訊瀏覽、場次查詢、票種選擇、座位選擇、模擬付款、會員管理及歷史訂單查詢等功能。

後端採用 Controller、Service、Repository 分層架構，並整合會員身分驗證、密碼加密、資料驗證、全域例外處理及後端票價計算機制。

此外，使用 JUnit 5 與 Mockito 進行單元測試，並透過 Swagger UI 與 OpenAPI 建立 RESTful API 文件。

---

## 專案功能（Features）

### 官網首頁

- MovieDay 官網首頁
- 活動輪播
- 熱映電影海報輪播
- 電影介紹與場次資訊導航
- 使用 Swiper 製作輪播效果

### 電影介紹

- 顯示目前熱映電影
- 顯示電影海報、中文片名、英文片名、分級及上映日期
- 電影詳細資訊頁面
- 顯示導演、演員、類型、片長及電影介紹
- 電影預告片播放
- 可從電影詳細資訊頁前往訂票

### 最新消息

- 顯示影城最新活動與公告
- 顯示活動圖片、標題及日期
- 最新消息詳細資訊頁面

### 電影場次

- 顯示電影名稱、海報、影城及日期
- 顯示不同語言版本及播放時間
- 自動判斷已過期的電影場次
- 點擊場次後進入訂票流程
- 預覽目前場次的座位狀態

### 票種選擇

- 支援一般票及電影套票
- 調整不同票種的購買數量
- 自動計算購票張數
- 自動計算票價及網路訂票手續費
- 未選擇票種時禁止進入下一步

### 座位選擇

- 視覺化影廳座位圖
- 區分一般座位、輪椅座位、已選座位及已售座位
- 限制選取座位數量不得超過購票張數
- 顯示已選座位及剩餘待選數量
- 根據電影、影城、日期及時間顯示對應的已售座位
- 進入座位頁面時重新取得已售座位資訊

### 購票人與發票資料

- 填寫姓名、手機及電子信箱
- 支援雲端發票及公司發票選擇
- 支援會員載具及手機條碼載具
- 驗證手機號碼、電子信箱及統一編號格式
- 購票須知確認機制

### 模擬付款功能

- 信用卡付款操作介面
- 信用卡號自動每四碼分組
- 信用卡號自動遮罩
- 依卡號顯示信用卡類型
- 驗證有效期限及安全碼
- 訂票成功後顯示訂單編號及付款狀態

※ 本專案為模擬付款流程，尚未串接第三方金流服務。

### 會員系統

- 會員註冊
- 會員登入與登出
- 使用 BCrypt 進行密碼雜湊
- 使用 Spring Security 進行身分驗證
- 使用 Session 與 JSESSIONID 管理登入狀態
- Navbar 動態顯示會員登入資訊
- 會員中心
- 修改會員姓名、電子信箱及電話
- 查詢個人歷史訂單
- 防止重複註冊帳號及電子信箱

### 訂單管理

- 使用 Fetch API 傳送訂票資料
- 使用 Oracle Database 儲存訂單
- 訂單與會員 ID 建立關聯
- 查詢個人歷史訂票紀錄
- 根據場次查詢已售座位
- 訂票成功後更新座位狀態

### 後端票價計算與座位驗證

- 由後端統一計算票價
- 由後端計算網路訂票手續費及訂單總金額
- 不採用前端傳送的金額作為最終訂單金額
- 驗證票種是否有效
- 驗證購買數量是否合法
- 驗證票數與座位數量是否一致
- 防止單筆訂單內重複選擇座位
- 檢查相同場次的座位是否已被其他訂單購買

### 關於影城

- 戲院介紹
- 影城特色介紹
- 隱私權保護政策
- 線上訂票須知
- 電影分級制度說明

### 頁面導航

- 使用 Vue currentPage 控制頁面內容
- 使用 history.pushState() 更新網址
- 使用 popstate 處理瀏覽器上一頁與下一頁
- 重新整理頁面時依網址參數恢復對應頁面

---

## 使用技術（Tech Stack）

### 前端（Frontend）

- HTML5
- CSS3
- JavaScript
- Vue 3（CDN）
- Fetch API
- Swiper
- Font Awesome

### 後端（Backend）

- Java 21
- Spring Boot 4.0.5
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate
- RESTful API
- Jakarta Bean Validation
- BCrypt
- Maven

### 資料庫（Database）

- Oracle Database XE
- Oracle SQL Developer
- Docker（Oracle 資料庫執行環境）

### 測試工具（Testing）

- JUnit 5
- Mockito
- Postman
- Maven Surefire Plugin

### API 文件（API Documentation）

- Springdoc OpenAPI
- OpenAPI 3.1
- Swagger UI

### 開發工具（Development Tools）

- Visual Studio Code
- Spring Tool Suite
- Git
- GitHub

---

## 後端架構（Backend Architecture）

本專案採用分層架構，將 API 請求處理、商業邏輯及資料庫存取分離，以提升程式的可維護性及可測試性。

| Layer             | Description                                |
| ----------------- | ------------------------------------------ |
| Controller        | 接收 HTTP Request 並回傳 Response          |
| Service           | 處理商業邏輯、會員管理、票價計算及座位驗證 |
| Repository        | 透過 Spring Data JPA 存取資料庫            |
| Entity            | 定義資料庫資料表對應的 Java 物件           |
| DTO               | 定義前後端傳輸的資料結構                   |
| Config            | Spring Security 與 OpenAPI 設定            |
| Exception Handler | 統一處理例外及錯誤訊息                     |

### Dependency Injection（依賴注入）

- 使用 Constructor Injection（建構子注入）
- 透過 Spring IoC Container 管理依賴物件
- 降低 Controller、Service 與 Repository 之間的耦合
- 提升程式的可維護性及單元測試便利性

### DTO 與資料驗證

- 使用 Request DTO 接收前端資料
- 使用 Response DTO 回傳指定資料
- 使用 Jakarta Bean Validation 驗證請求欄位
- 使用 @Valid 啟動 DTO 資料驗證
- 使用 @NotBlank、@NotNull、@NotEmpty、@Email、@Min 等驗證機制

### Global Exception Handling（全域例外處理）

- 使用 @RestControllerAdvice
- 使用 @ExceptionHandler
- 統一處理資料驗證失敗
- 統一處理重複帳號及電子信箱
- 處理 ResponseStatusException
- 回傳對應的 HTTP Status Code 與錯誤訊息

---

## 系統架構（System Architecture）

```mermaid
flowchart TD
    A["Frontend - Vue 3 / HTML / CSS / JavaScript"]
    B["RESTful API - Fetch API"]
    C["Spring Security"]
    D["Controller"]
    E["Service"]
    F["Repository - Spring Data JPA"]
    G[("Oracle Database")]

    A --> B
    B --> C
    C --> D
    D --> E
    E --> F
    F --> G
```

---

## 安全機制（Security）

### 會員身分驗證

- 使用 Spring Security 管理會員身分
- 使用 BCrypt 儲存密碼雜湊值
- 使用 Session 維持會員登入狀態
- 使用 SecurityContext 取得目前登入會員
- 根據登入會員身分建立訂單及查詢個人歷史訂單

### 訂票資料驗證

- 由後端重新計算訂單金額
- 避免前端金額竄改影響訂單計價
- 驗證票種及購買數量
- 驗證票數與座位數量
- 檢查重複座位及已售座位
- 驗證失敗時不建立訂單

---

## 訂票流程（Booking Process）

```mermaid
flowchart TD
    A["選擇電影場次"]
    B["選擇票種及數量"]
    C["選擇座位"]
    D["填寫購票人與發票資料"]
    E["模擬付款"]
    F["Fetch API 傳送訂票資料"]
    G["Spring Boot 驗證訂票資料"]
    H["後端計算票價及手續費"]
    I["驗證座位狀態"]
    J["Oracle Database 儲存訂單"]
    K["回傳訂單編號"]
    L["顯示訂票完成頁面"]

    A --> B --> C --> D --> E
    E --> F --> G --> H --> I
    I --> J --> K --> L
```

---

## RESTful API

### 會員管理（Member API）

| Method | Endpoint         | Description      |
| ------ | ---------------- | ---------------- |
| POST   | /member/register | 註冊會員         |
| POST   | /member/login    | 會員登入         |
| POST   | /member/logout   | 會員登出         |
| GET    | /member/me       | 查詢目前登入會員 |
| PUT    | /member/profile  | 修改會員資料     |

### 電影訂票管理（Booking API）

| Method | Endpoint      | Description      |
| ------ | ------------- | ---------------- |
| POST   | /booking      | 建立電影訂單     |
| GET    | /booking/list | 查詢已售座位     |
| GET    | /booking/my   | 查詢個人歷史訂單 |

### 其他 API

| Method | Endpoint        | Description  |
| ------ | --------------- | ------------ |
| GET    | /sessions       | 查詢電影場次 |
| GET    | /news           | 查詢最新消息 |
| GET    | /foodcos/search | 搜尋餐飲商品 |

---

## Swagger / OpenAPI

使用 Springdoc OpenAPI 自動產生 RESTful API 文件，並透過 Swagger UI 提供互動式 API 測試介面。

### API 文件功能

- 自動掃描 Spring Boot Controller
- 自動產生 Request 與 Response Schema
- 使用 @Tag 進行 API 分類
- 使用 @Operation 提供 API 功能說明
- 支援透過瀏覽器直接測試 API

### Swagger UI

啟動 Spring Boot 後，可透過以下網址查看 API 文件：

http://localhost:18080/swagger-ui/index.html

### OpenAPI JSON

http://localhost:18080/v3/api-docs

---

## 軟體測試（Software Testing）

### Postman

使用 Postman 進行 RESTful API 功能測試，包含：

- 會員註冊及登入
- Session 登入狀態
- 會員資料查詢及修改
- 訂單建立
- 訂票資料驗證
- 後端票價計算
- 已售座位衝突驗證

### JUnit 5 & Mockito

使用 JUnit 5 與 Mockito 撰寫 Service Layer 單元測試。

透過 Mock 物件模擬 Repository 與其他依賴物件，使商業邏輯測試不必直接操作真實資料庫。

### MemberServiceTest

- 會員註冊成功
- 重複帳號驗證
- 重複電子信箱驗證
- 會員登入成功
- 帳號不存在
- 密碼錯誤
- 會員資料查詢
- 會員資料修改
- 修改重複電子信箱驗證

### BookingServiceTest

- 正常訂票及金額計算
- 無效票種驗證
- 購買數量異常驗證
- 票數與座位數不一致驗證
- 單筆訂單重複座位驗證
- 已售座位衝突驗證
- 查詢會員歷史訂單
- 查詢已售座位

### 執行測試

```bash
mvn test
```

透過 Maven 統一執行專案測試。

---

## 資料庫設計（Database Design）

本專案使用 Oracle Database XE 儲存會員及電影訂票資料。

### ER Diagram（實體關係圖）

```mermaid
erDiagram
    MEMBER |o..o{ BOOKING_ORDER : places

    MEMBER {
        NUMBER MEMBER_ID PK
        VARCHAR2(50) ACCOUNT UK
        VARCHAR2(100) PASSWORD
        VARCHAR2(50) NAME
        VARCHAR2(50) EMAIL UK
        VARCHAR2(20) PHONE
        VARCHAR2(50) ROLE
        DATE CREATED_AT
    }

    BOOKING_ORDER {
        VARCHAR2(30) ORDER_NO PK
        VARCHAR2(200) SEATS
        NUMBER(3) TICKET_COUNT
        NUMBER(10) TOTAL_PRICE
        DATE CREATE_TIME
        VARCHAR2(200) MOVIE_NAME
        VARCHAR2(20) CINEMA
        VARCHAR2(20) MOVIEDATE
        VARCHAR2(20) MOVIETIME
        NUMBER TICKETPRICE
        NUMBER SERVICEFEE
        VARCHAR2(20) BUYERNAME
        NUMBER BUYERPHONE
        VARCHAR2(35) BUYEREMAIL
        VARCHAR2(20) INVOICETYPE
        VARCHAR2(30) INVOICECARRIER
        VARCHAR2(30) MOBILEBARCODE
        VARCHAR2(30) COMPANYNAME
        NUMBER MEMBER_ID FK
    }
```

### MEMBER（會員資料表）

- MEMBER_ID：會員主鍵。
- ACCOUNT：會員帳號，具有唯一值約束。
- PASSWORD：儲存 BCrypt 密碼雜湊值。
- NAME：會員姓名。
- EMAIL：電子信箱，具有唯一值約束。
- PHONE：會員電話。
- ROLE：會員角色。
- CREATED_AT：會員建立時間。

### BOOKING_ORDER（電影訂單資料表）

- ORDER_NO：訂單主鍵。
- MEMBER_ID：會員外鍵。
- MOVIE_NAME：電影名稱。
- CINEMA：影城名稱。
- MOVIEDATE：電影播放日期。
- MOVIETIME：電影播放時間。
- SEATS：訂購座位。
- TICKET_COUNT：購票張數。
- TICKETPRICE：電影票價。
- SERVICEFEE：訂票手續費。
- TOTAL_PRICE：訂單總金額。
- CREATE_TIME：訂單建立時間。
- 其他欄位：購票人及發票相關資訊。

### 資料表關聯（Relationship）

MEMBER 與 BOOKING_ORDER 為一對多（One-to-Many）關係。

- 一個會員可以擁有零筆或多筆電影訂單。
- 一筆訂單最多對應一個會員。
- 透過 MEMBER_ID 建立資料表之間的外鍵關聯。
- 透過會員 ID 查詢個人歷史訂單。
- ACCOUNT 與 EMAIL 具有唯一值約束。

目前資料庫允許 BOOKING_ORDER.MEMBER_ID 為 NULL，
但應用程式的訂票流程要求會員登入後才能建立訂單。

---

## 專案展示（Project Screenshots）

- 官網首頁
- 電影介紹頁面
- 電影場次頁面
- 票種選擇頁面
- 座位選擇頁面
- 模擬付款頁面
- 會員登入頁面
- 會員中心
- 歷史訂單
- Swagger API 文件

---

## 開發進度（Development Progress）

- [x] 官網首頁及電影介紹
- [x] 電影場次查詢
- [x] 線上訂票流程
- [x] 座位選擇及已售座位顯示
- [x] 模擬付款流程
- [x] 會員註冊及登入
- [x] Spring Security
- [x] BCrypt 密碼雜湊
- [x] Session 登入狀態管理
- [x] 會員中心
- [x] 會員歷史訂單
- [x] Controller / Service / Repository 分層架構
- [x] Constructor Injection
- [x] DTO 資料驗證
- [x] Global Exception Handling
- [x] 後端票價計算
- [x] 已售座位驗證
- [x] JUnit 5 與 Mockito 單元測試
- [x] Swagger / OpenAPI API 文件
- [ ] 完整系統架構文件
- [ ] ER Diagram
- [ ] Docker 專案容器化
- [ ] 專案部署

---

## 未來規劃（Future Improvements）

- 完善系統架構及資料庫設計文件
- 使用 Dockerfile 與 Docker Compose 整合執行環境
- 專案部署及線上展示
- 強化高併發訂票及座位鎖定機制
- 第三方金流服務整合

---

## 專案目的（Project Purpose）

透過實際開發電影院線上訂票系統，練習前後端整合、RESTful API 設計、資料庫操作、會員身分驗證、物件導向設計、分層架構、單元測試及 API 文件撰寫。

藉由完整的 Side Project 開發流程，持續提升 Java 後端開發及軟體工程實務能力。

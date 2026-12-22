# Assignment No. 4 — REST API Functional & Performance Testing (`JSONPlaceholder`)

**Intern:** Saleh Khattak  
**Target REST API:** [JSONPlaceholder (`https://jsonplaceholder.typicode.com`)](https://jsonplaceholder.typicode.com)  
**Tools Used:** Postman `v11.x` (Functional API Validation & Automated Test Scripts) & Apache JMeter `5.6.3` (Concurrent Load & Performance Testing)  

---

## 1. Project Overview & Submission Deliverables

This assignment covers end-to-end functional REST API validation (**GET, POST, PUT, DELETE**) using **Postman** and multi-user load testing using **Apache JMeter** (`10` Virtual Users, `5s` Ramp-Up Period, `5` Loop Iterations = `250` HTTP samples).

| Deliverable | File Path | Description |
| :--- | :--- | :--- |
| **Postman Collection (`.json`)** | [`postman/JSONPlaceholder_API_Testing.postman_collection.json`](postman/JSONPlaceholder_API_Testing.postman_collection.json) | Postman v2.1 Collection with 4 HTTP method folders, 8 requests, and 29 automated `pm.test` assertions |
| **Postman Environment (`.json`)** | [`postman/JSONPlaceholder_Environment.postman_environment.json`](postman/JSONPlaceholder_Environment.postman_environment.json) | Environment variables (`baseUrl`, `postId`, `userId`, `maxResponseTime`) |
| **JMeter Test Plan (`.jmx`)** | [`jmeter/JSONPlaceholder_Load_Test_Plan.jmx`](jmeter/JSONPlaceholder_Load_Test_Plan.jmx) | Apache JMeter 5.6.3 Test Plan with 10-thread group, 5 HTTP CRUD samplers, assertions, *View Results Tree*, and *Summary Report* |
| **JMeter Raw Results (`.jtl`)** | [`jmeter/results/jmeter_load_test_results.jtl`](jmeter/results/jmeter_load_test_results.jtl) | Raw CSV execution log of all 250 HTTP requests |
| **JMeter Summary Report Screenshot** | [`reports/JMeter_Summary_Report.png`](reports/JMeter_Summary_Report.png) | Visual Summary Report table showing Samples, Avg/Min/Max/p90 Latency, Error %, and Throughput |
| **JMeter View Results Tree Screenshot** | [`reports/JMeter_View_Results_Tree.png`](reports/JMeter_View_Results_Tree.png) | Visual View Results Tree listener inspecting HTTP 200 sampler metadata & JSON payload |
| **Performance Charts** | [`reports/JMeter_Performance_Charts.png`](reports/JMeter_Performance_Charts.png) | Endpoint latency comparison (Average vs 90th Percentile) & 250-sample timeline scatter |
| **Consolidated PDF Report** | [`reports/API_and_JMeter_Test_Report.pdf`](reports/API_and_JMeter_Test_Report.pdf) | Executive PDF combining Postman functional test results and JMeter load analysis |

---

## 2. Folder Structure

```text
Assignment_04_API_Testing/
├── README.md                                                        # Instructions, functional coverage & JMeter performance analysis
├── postman/
│   ├── JSONPlaceholder_API_Testing.postman_collection.json          # Exported Postman Collection v2.1 (GET, POST, PUT, DELETE)
│   └── JSONPlaceholder_Environment.postman_environment.json         # Exported Postman Environment variables
├── jmeter/
│   ├── JSONPlaceholder_Load_Test_Plan.jmx                           # Apache JMeter 5.6.3 Test Plan (10 Threads, 5s Ramp-Up, 5 Loops)
│   └── results/
│       └── jmeter_load_test_results.jtl                             # 250-sample JMeter CSV execution log
└── reports/
    ├── API_and_JMeter_Test_Report.pdf                               # Full visual PDF execution & performance report
    ├── JMeter_Summary_Report.png                                    # Summary Report listener screenshot
    ├── JMeter_View_Results_Tree.png                                 # View Results Tree listener screenshot
    ├── JMeter_Performance_Charts.png                                # Latency & timeline performance graphs
    ├── postman_functional_test_results.json                         # Functional test execution summary JSON
    └── jmeter_performance_metrics.json                              # Aggregated JMeter metrics JSON
```

---

## 3. Postman Functional API Test Suite (`8 / 8` Requests Passed, `29 / 29` Assertions)

Every request in the collection executes automated JavaScript validations in the Postman **Tests** tab verifying:
1. **HTTP Status Code** (`200 OK`, `201 Created`, `404 Not Found`)
2. **Response Time SLA** (`pm.response.responseTime < 2500 ms`)
3. **Response Structure & Headers** (`Content-Type: application/json`, object/array schema keys `userId`, `id`, `title`, `body`, and strict JavaScript data types)
4. **Field & Value Integrity** (exact ID matching, query filter verification, payload persistence on `POST` & `PUT`, and empty object `{}` on `DELETE` / `404`)

| # | Folder | Request Name | Method & Endpoint | Expected Status | Measured Time | Assertions | Result |
| :---: | :--- | :--- | :--- | :---: | :---: | :---: | :---: |
| 1 | `01 - GET Endpoints` | Retrieve All Posts | `GET /posts` | `200 OK` | `717.89 ms` | `5 / 5` | **PASS** |
| 2 | `01 - GET Endpoints` | Retrieve Single Post (`#1`) | `GET /posts/1` | `200 OK` | `32.34 ms` | `4 / 4` | **PASS** |
| 3 | `01 - GET Endpoints` | Filter Posts by User ID | `GET /posts?userId=1` | `200 OK` | `237.03 ms` | `3 / 3` | **PASS** |
| 4 | `01 - GET Endpoints` | Retrieve Comments for Post `#1` | `GET /posts/1/comments` | `200 OK` | `372.22 ms` | `3 / 3` | **PASS** |
| 5 | `01 - GET Endpoints` | Non-Existent Post (Negative) | `GET /posts/99999` | `404 Not Found` | `240.96 ms` | `3 / 3` | **PASS** |
| 6 | `02 - POST Endpoints` | Create a New Post | `POST /posts` | `201 Created` | `835.88 ms` | `4 / 4` | **PASS** |
| 7 | `03 - PUT Endpoints` | Update Existing Post `#1` | `PUT /posts/1` | `200 OK` | `663.12 ms` | `4 / 4` | **PASS** |
| 8 | `04 - DELETE Endpoints` | Delete Existing Post `#1` | `DELETE /posts/1` | `200 OK` | `626.27 ms` | `3 / 3` | **PASS** |

---

## 4. Apache JMeter Load Testing & Performance Analysis

### 4.1 Thread Group Configuration
- **Virtual Users (Threads):** `10`
- **Ramp-Up Period:** `5` seconds (`2` users added per second)
- **Loop Count:** `5` iterations per user
- **Configured HTTP Samplers:** `5` (`GET /posts`, `GET /posts/1`, `POST /posts`, `PUT /posts/1`, `DELETE /posts/1`)
- **Total Executed Samples:** `250` requests (`50` samples per endpoint)
- **Configured Listeners:** `View Results Tree` and `Summary Report`

### 4.2 Summary Report Metrics (`250` Samples)

| Sampler Label | # Samples | Avg (ms) | Median (ms) | 90% Line | Min (ms) | Max (ms) | Error % | Throughput | Received KB/s |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| `GET - Retrieve All Posts (/posts)` | 50 | `235.5` | `40.0` | `1123 ms` | `34` | `1223` | `0.00%` | `5.52 /sec` | `153.32` |
| `GET - Retrieve Single Post (/posts/1)` | 50 | `37.6` | `36.0` | `43 ms` | `32` | `72` | `0.00%` | `5.82 /sec` | `6.98` |
| `POST - Create New Post (/posts)` | 50 | `274.2` | `243.0` | `312 ms` | `233` | `623` | `0.00%` | `5.69 /sec` | `6.38` |
| `PUT - Update Post (/posts/1)` | 50 | `297.5` | `243.5` | `318 ms` | `232` | `820` | `0.00%` | `5.66 /sec` | `5.74` |
| `DELETE - Delete Post (/posts/1)` | 50 | `268.9` | `240.0` | `310 ms` | `234` | `628` | `0.00%` | `5.66 /sec` | `4.93` |
| **TOTAL** | **250** | **`222.7`** | **`237.0`** | **`312 ms`** | **`32`** | **`1223`** | **`0.00%`** | **`25.39 /sec`** | **`162.50`** |

### 4.3 Visual JMeter Listener Reports

![JMeter Summary Report](reports/JMeter_Summary_Report.png)

![JMeter View Results Tree](reports/JMeter_View_Results_Tree.png)

![JMeter Performance Charts](reports/JMeter_Performance_Charts.png)

### 4.4 Key Performance Findings
1. **Response Time Analysis:**
   - Overall average response latency across all 250 concurrent requests was **`222.7 ms`** (`90th percentile = 312 ms`), well below the `2,500 ms` threshold.
   - `GET /posts/1` delivered the lowest latency (**`37.6 ms` average**, `43 ms` p90) because JSONPlaceholder serves single-resource GET requests directly from Cloudflare CDN edge cache after the initial request.
   - `GET /posts` averaged `235.5 ms` (`median 40.0 ms`), where initial cold TLS handshakes on new virtual user threads peaked at `1,223 ms` before dropping to `~35–45 ms` on keep-alive cached iterations.
   - State-mutating endpoints (`POST`, `PUT`, `DELETE`) bypass CDN edge caching and forward to the origin Node/Express server, averaging **`268.9 ms – 297.5 ms`** consistently.
2. **Throughput Analysis:**
   - Under 10 concurrent virtual users ramping over 5 seconds, the API sustained an aggregate throughput of **`25.39 requests/sec`** (`162.50 KB/sec` received bandwidth) over `9.86 seconds` without degradation or rate-limiting (`HTTP 429`).
3. **Error Rate Analysis:**
   - **`0.00%` Error Rate (`0 / 250` failed requests)**. Every sample satisfied its HTTP status code assertion (`200 OK` for GET/PUT/DELETE and `201 Created` for POST).

---

## 5. How to Run the Tests

### A. Running in Postman (GUI)
1. Open **Postman** and click **Import**.
2. Select both files from the [`postman/`](postman/) folder:
   - `JSONPlaceholder_API_Testing.postman_collection.json`
   - `JSONPlaceholder_Environment.postman_environment.json`
3. In the top-right environment dropdown, select **`JSONPlaceholder - QA Testing Environment`**.
4. Click the collection menu (`...`) -> **Run collection** -> **Run Assignment 04 - JSONPlaceholder REST API Testing** to execute all 8 requests and view all 29 passing test assertions.

### B. Running via Newman (Postman CLI)
```bash
npx newman run postman/JSONPlaceholder_API_Testing.postman_collection.json \
  -e postman/JSONPlaceholder_Environment.postman_environment.json
```

### C. Running the Apache JMeter Load Test
#### Option 1 — JMeter GUI Mode (for inspecting Listeners)
1. Launch Apache JMeter (`bin/jmeter.bat` on Windows or `bin/jmeter` on macOS/Linux).
2. Click **File -> Open** and select [`jmeter/JSONPlaceholder_Load_Test_Plan.jmx`](jmeter/JSONPlaceholder_Load_Test_Plan.jmx).
3. Click the green **Start (▶)** button on the toolbar.
4. Click **View Results Tree** and **Summary Report** under the Thread Group to inspect individual HTTP responses and aggregate performance metrics.

#### Option 2 — JMeter Non-GUI CLI Mode (Recommended for Load Execution)
```bash
jmeter -n -t jmeter/JSONPlaceholder_Load_Test_Plan.jmx \
  -l jmeter/results/jmeter_load_test_results.jtl \
  -e -o jmeter/results/html_dashboard
```

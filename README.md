# Toolshop QA project - manual and automation testing

QA project on the Toolshop e-commerce application (https://practicesoftwaretesting.com):
manual test design, defect hunting on the "with-bugs" variant, API validation in
Postman/Newman, and a starter UI automation suite (Java 17, Selenium WebDriver 4.33, TestNG 7.11,
Maven, Page Object Model).

| Layer | Target | Tool |
| --- | --- | --- |
| Manual testing | https://practicesoftwaretesting.com | 59 test cases, Jira-importable CSVs |
| Defect hunting | https://with-bugs.practicesoftwaretesting.com (90+ intentional bugs) | 9 reproduced defects (TS-001 to TS-009); 3 stable defects from the manual run (TS-010 to TS-012) |
| API testing | https://api.practicesoftwaretesting.com | Postman collection + Newman (25 requests, 60 assertions) |
| UI automation | https://practicesoftwaretesting.com | Java 17, Selenium 4.33, TestNG 7.11, Maven, POM |
| CI | GitHub Actions | UI suite + Newman, reports and failure screenshots as artifacts |

## Structure

```
toolshop-qa-project/
├── .github/workflows/tests.yml  # CI: local Docker Toolshop + mvn test (headless Chrome), Newman, artifacts
├── AGENTS.md                    # rules for working in this repository
├── documentation/
│   ├── 01-test-plan.md          # scope, approach, environment, risks, exit criteria
│   ├── 02-test-cases.csv        # 59 manual test cases with execution status
│   ├── 03-defect-log.csv        # 12 defects: 9 with-bugs, 3 stable manual run (Jira CSV import format)
│   ├── 04-test-summary-report.md # results, metrics, gaps, conclusion
│   ├── Requirement_Document_Toolshop.docx
│   ├── Test_Plan_Toolshop.docx
│   ├── Test_Scenarios_Toolshop.docx
│   ├── Test_Case_Toolshop.xlsx  # 59 cases with steps, data, expected/actual, status, bug link
│   ├── Bug_Report_Toolshop.xlsx # TS-001 to TS-012 with a Summary sheet
│   ├── Bug_Report_Template_Toolshop.xlsx # blank template with formulas
│   ├── Test_Execution_Toolshop.docx
│   ├── RTM_Requirement_Traceability_Matrix_Toolshop.docx
│   └── Test_Summary_Report_Toolshop.docx
├── api/
│   ├── Toolshop-API-Smoke.postman_collection.json   # 25 requests, 60 assertions
│   └── Toolshop-API-Local.postman_environment.json
└── automation/
    ├── pom.xml
    ├── testng.xml
    └── src/
        ├── main/java/
        │   ├── pages/           # BasePage, HomePage, LoginPage, AccountPage, ProductPage,
        │   │                    # CartPage, CheckoutPage
        │   ├── listeners/       # TestListener: screenshot on failure
        │   └── utils/           # ConfigReader, DriverFactory
        └── test/
            ├── java/tests/      # BaseTest, LoginTest, CatalogTest, CartTest, CheckoutTest
            └── resources/config.properties
```

## Word and Excel documents

Same set of documents as in the earlier SauceDemo manual testing cycle (`SauceDemo-Manual-Testing-07-12-2026`):

| File | Content |
| --- | --- |
| `Requirement_Document_Toolshop.docx` | 51 functional requirements (FR-001 to FR-084) and 5 non-functional requirements (NFR-001 to NFR-005), each with an expected result |
| `Test_Plan_Toolshop.docx` | Objective, scope, techniques, environment, test data, entry/exit criteria, schedule, risks, deliverables, roles |
| `Test_Scenarios_Toolshop.docx` | 26 scenarios mapped to requirements and test cases |
| `Test_Case_Toolshop.xlsx` | 59 test cases, one row per step: steps, test data, expected result, actual result, status, priority, tester, comment, bug link. 11 Pass (automated), 44 Pass (manual), 3 Fail, 1 Blocked |
| `Bug_Report_Toolshop.xlsx` | 12 defects (TS-001 to TS-012: 9 on the with-bugs variant, 3 found in the manual run on the stable version) with steps, expected/actual result, severity, priority and a Summary sheet |
| `Bug_Report_Template_Toolshop.xlsx` | Blank bug report template (25 rows) with formula-driven Summary sheet |
| `Test_Execution_Toolshop.docx` | Execution figures per module, defects per severity, observations, conclusion |
| `RTM_Requirement_Traceability_Matrix_Toolshop.docx` | Requirement to scenario, test case and defect mapping, plus the requirements covered only by executed automated cases |
| `Test_Summary_Report_Toolshop.docx` | Results, coverage, defect list and recommendation |

The CSV files stay the source of truth for cases and defects. When you execute the manual cases, update the CSV and the matching columns in `Test_Case_Toolshop.xlsx` (and add new defects to `Bug_Report_Toolshop.xlsx`).

## Manual testing

- `documentation/02-test-cases.csv` - 59 cases (TC-001 to TC-094), modules: Login, Catalog,
  Cart, Checkout, Product detail, Account, Contact, Rentals, General.
- Execution status: **11 passed (automated)**, **44 passed (manual)**, **3 failed**, **1
  blocked**, **0 not run**. The 48 manual cases were executed in Chrome (Local browser,
  incognito) on 19.12.2026, module by module. Failed: TC-006 (TS-010), TC-080 (TS-011) and
  TC-091 (TS-012). Blocked: TC-092 (keyboard tab order), because the Tab key was not delivered
  to the page in the preview browser; it needs a manual keyboard run.
- `documentation/03-defect-log.csv` - 12 defects: 9 reproduced on the with-bugs variant
  (TS-001 to TS-009) and 3 found in the manual run on the stable version (TS-010, TS-011,
  TS-012), all on 19.12.2026. Each row has steps, expected/actual result and the evidence.
- Jira import mapping: `Summary -> Summary`, `Issue Type -> Issue Type`, `Priority -> Priority`,
  `Module -> Component`, `Steps to Reproduce + Expected Result + Actual Result -> Description`,
  `Labels -> Labels`. Leave `Issue Key` out of the mapping.

### Manual execution guide (for a re-run)

1. Open the CSVs in Excel or a text editor; work module by module (Login first, then Catalog,
   Cart, Checkout, Product detail, Account, Contact, Rentals, General).
2. Run each `Not Run` case in Chrome on https://practicesoftwaretesting.com with the data from
   the `Test Data` column. Use a fresh incognito window for a clean cart.
3. Set the status to `Pass (manual)`, `Fail (TS-xxx)` or `Blocked` (add the reason in a new row
   or note).
4. For every fail, add a row to `03-defect-log.csv` with the next free `TS-` key: steps,
   expected, actual and evidence (screenshot name or console output). A screenshot can be taken
   with Chrome DevTools (Ctrl+Shift+P -> "Capture screenshot").
5. Do not change TC-005 (account locking) on the shared demo account; register a fresh account
   for it, so the public demo account is not locked for other testers.
6. When the manual cycle is done, update the numbers in `04-test-summary-report.md` and
   `README.md`.

## API testing with Postman

```bash
cd api
npx newman run Toolshop-API-Smoke.postman_collection.json \
             -e Toolshop-API-Local.postman_environment.json
```

Or in Postman: import both files, select the `Toolshop-API-Local` environment, run the whole
collection top to bottom. The collection chains values (token, product id, cart id, invoice
number, registered email) between requests.

| Folder | Requests | What it covers |
| --- | --- | --- |
| 01 - Catalog | 4 | product list, product by id, search, postcode lookup |
| 02 - Authentication | 2 | login returns a JWT, profile of the logged-in user |
| 03 - Cart | 3 | create cart, add a product, read the cart |
| 04 - Checkout (invoice) | 2 | invoice from cart, invoice in the list |
| 05 - Negative cases | 4 | 401 without token, wrong password, 404 product, 404 cart |
| 06 - Catalog filters | 6 | categories, category tree, brands, search q=hammer, price range 10-20, sort price desc |
| 07 - Registration | 4 | register a new customer (unique email), login, profile, duplicate email returns 409 |

Last run: **25 requests, 60 assertions, 0 failures** (7.1 s, average response time ~197 ms).

Note: every run registers one new customer with a timestamp email (`qa.probe.<timestamp>@example.com`)
on the public demo API; that is the only way to test registration without a fixed test account.

## UI automation

Requires JDK 17+ and Maven 3.9+; Chrome is used headless by default and Selenium Manager
downloads the driver automatically.

```bash
cd automation
mvn test                                  # 11 tests, headless Chrome, ~60 s
mvn test -Dheadless=false                 # watch the browser
mvn test -Dtest=CheckoutTest              # one class
```

| Class | Tests | What it verifies |
| --- | --- | --- |
| `LoginTest` | 3 | valid login to /account, wrong password error, masked password and recovery links |
| `CatalogTest` | 4 | product grid, search, sort by price ascending, sort by name descending |
| `CartTest` | 2 | added product with quantity 2 and totals, continue shopping |
| `CheckoutTest` | 2 | already-signed-in step and disabled address button, Cash on Delivery payment success |

Last run: **Tests run: 11, Failures: 0, Errors: 0, Skipped: 0 - BUILD SUCCESS** (headless Chrome).

Design notes:

- `BasePage` holds the explicit waits and helpers; `BaseTest` creates a fresh incognito session
  per test method and closes it afterwards.
- Locators use the `data-test` attributes of the application and live only in page objects.
- The Angular grid re-renders during reads, so `HomePage` retries stale reads and the sort
  methods (`sortByPriceLowToHigh()`, `sortByNameZToA()`) wait for the requested order.
- `ProductPage.addToCart()` waits for the confirmation toast before the next step.
- `CheckoutPage.clickFinish()` clicks "Check payment" and stops at "Payment was successful";
  it does not click "Confirm", so the suite does not create orders in the shared demo data.
- `TestListener` saves a PNG to `automation/target/screenshots/` for every failed test (checked
  with a deliberate failing test).

## Continuous integration

`.github/workflows/tests.yml` runs on every push to `main`, on every pull request and on demand:

| Job | What it runs | Artifacts |
| --- | --- | --- |
| `ui` | Starts a local Toolshop instance with the official Docker images of `testsmith-io/practice-software-testing` (the public site is behind a Cloudflare bot check that blocks GitHub runners), then runs `mvn -B test -Dheadless=true -DbaseUrl=http://localhost:4200` (Temurin JDK 17, Maven cache) | `target/surefire-reports/`, `target/screenshots/` |
| `api` | `newman run` on the collection with the local environment (Node 22) | `newman-report.xml` |

The workflow is green on GitHub Actions: run [50498732999](https://github.com/esoterik60/toolshop-qa-project/actions/runs/50498732999)
on 19.12.2026 - UI suite 11/11 passed against the local Docker Toolshop, API collection 25
requests / 60 assertions passed.

Repository: https://github.com/esoterik60/toolshop-qa-project

## Known limitations

- TC-092 (keyboard tab order) is blocked: the Tab key was not delivered to the page in the
  preview browser; it needs a manual keyboard run in a real browser.
- The manual run on the stable version found 3 open defects: TS-010 (Minor), TS-011 (Major)
  and TS-012 (Minor).
- Chrome only: no cross-browser or parallel execution (one static driver in `DriverFactory`).
- On Windows with OneDrive, OneDrive can briefly lock fresh files in `target/`; if Maven
  reports "being used by another process", run the command again or clone the project outside
  OneDrive.

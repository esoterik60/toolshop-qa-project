# Test plan - Toolshop e-commerce application

| | |
| --- | --- |
| **Project** | Toolshop QA project - manual and automation testing |
| **Document version** | 1.0 |
| **Application under test** | https://practicesoftwaretesting.com (UI) and https://api.practicesoftwaretesting.com (API) |
| **Defect hunting variant** | https://with-bugs.practicesoftwaretesting.com (90+ intentional bugs) |
| **Test types** | Functional, UI, API, regression |
| **Author** | Jovan Vojinovic |
| **Date** | 19.12.2026. |

---

## 1. Introduction and objective

Toolshop is a demo e-commerce application (Angular front end, Laravel API) for a hardware
tool shop. It has a product catalogue with search, filters and sorting, product details, a
persistent cart, a 4-step checkout wizard, user accounts, favourites, invoices, rentals and a
contact form.

The objective of this project is to run a realistic QA cycle on that application:

1. design and execute manual test cases and log defects,
2. validate the REST API with Postman/Newman,
3. maintain a starter UI automation suite (Java, Selenium WebDriver, TestNG, Page Object Model)
   that covers the main user journeys.

Two hosted versions are used:

- **stable version** - regression target for the automated suite (the suite must stay green),
- **with-bugs version** - a copy with 90+ intentional defects, used for exploratory testing
  and defect reporting.

## 2. Scope (in scope)

| Module | Functionality |
| --- | --- |
| Login and session | signing in, error message, password masking, account locking, sign out |
| Product overview | product grid, search, reset search, sort options, pagination, category and brand filters |
| Product detail | name, price, description, quantity, add to cart, favourites, compare |
| Cart (checkout step 1) | cart contents, quantity, line price, cart total, continue shopping, empty cart |
| Checkout | sign in step, billing address and validation, payment methods, payment result |
| Account | profile, change password, favourites, invoices, messages |
| Rentals and contact | rental products and duration, contact form and validation |

## 3. Out of scope

- Load, stress and performance testing.
- Full security and penetration testing (only basic access checks, for example API 401/404).
- The admin dashboard, social login and two-factor authentication (reserved for a later cycle).
- Native mobile applications; the mobile web layout is checked only manually.

## 4. Test approach

| Level | Technique | Tool |
| --- | --- | --- |
| Manual testing | Black-box, equivalence classes, boundary values, negative testing, exploratory | Chrome DevTools, CSV test cases |
| Defect hunting | Exploratory sessions on the with-bugs variant, bug taxonomy tours | Chrome DevTools, headless Chrome probe |
| UI automation | Page Object Model, explicit waits, one fresh session per test | Java 17, Selenium WebDriver 4.33, TestNG 7.11, Maven |
| API testing | Positive and negative requests, chained variables (token, product id, cart id, invoice number) | Postman, Newman |

**Automation rules**

1. One test checks one behaviour and is independent of execution order.
2. Locators live only in page objects; tests use page methods such as `search("pliers")`.
3. No `Thread.sleep` - explicit waits only (`WebDriverWait`).
4. A new incognito browser session per test method, so the cart and login state are clean.
5. Environment settings (URL, accounts, browser, headless) live in `config.properties` and can
   be overridden with `-Dkey=value`.

## 5. Entry criteria

- The application and the API are available and respond.
- Test cases are written and reviewed.
- Demo accounts are available: `customer@practicesoftwaretesting.com` / `welcome01` (customer),
  `admin@practicesoftwaretesting.com` / `welcome01` (admin).
- Environment ready: JDK 17+, Maven, Chrome, Node.js (for Newman).

## 6. Exit criteria

- All Critical and High manual test cases are executed.
- No open Blocker/Critical defect on the stable version.
- The automated UI suite passes as a whole (`mvn test`, 0 failures).
- The API collection passes as a whole in Postman or Newman.
- Test cases, defect log and test summary are up to date.

## 7. Environment

| Item | Value |
| --- | --- |
| OS | Windows 11 |
| Browser | Google Chrome 159 (stable) |
| JDK | Java 17+ |
| Build | Maven 3.9 |
| API client | Postman / Newman |
| Test management | CSV files (Jira-importable format) |

## 8. Test data

- UI accounts: `customer@practicesoftwaretesting.com` and `customer2@practicesoftwaretesting.com`
  (password `welcome01`), `customer3@practicesoftwaretesting.com` (password `pass123`),
  admin account as listed above.
- Billing address used in checkout: country `RS`, postal code `11000`, house number `143`,
  street `Bulevar Kralja Aleksandra`, city `Belgrade`, state `Centralna Srbija`.
- Payment: Cash on Delivery needs no extra fields; Credit Card test data comes from the
  application documentation (Stripe test cards).
- API: the collection chains the access token, product id, cart id and invoice number through
  variables, so it runs top to bottom.

## 9. Risks and mitigation

| Risk | Impact | Mitigation |
| --- | --- | --- |
| The demo site changes during the cycle | Tests break | Locators use the stable `data-test` attributes; run the suite before every report |
| Shared demo data | State differs between runs | Fresh incognito session per test; the suite never depends on earlier orders |
| Angular re-renders during reads | Flaky failures | Wait on expected state and retry stale reads in the page objects |
| OneDrive lock on `target/` during build | Maven compile error on Windows | Re-run the build, or clone the project outside OneDrive |
| The with-bugs variant has documented bugs | The defect log could just copy the list | Every logged defect must be reproduced in a browser and backed by own DOM evidence |

## 10. Schedule (2 sprints)

| Sprint | Content | Deliverables |
| --- | --- | --- |
| Sprint 1 | Test plan, manual test cases, exploratory session, defect log | `01-test-plan.md`, `02-test-cases.csv`, `03-defect-log.csv` |
| Sprint 2 | API collection, starter UI suite, regression run, test summary | `api/`, `automation/`, test summary |

## 11. Deliverables

1. `documentation/01-test-plan.md` - this document.
2. `documentation/02-test-cases.csv` - 59 manual test cases with execution status
   (11 passed through automation; 48 executed in Chrome on 19.12.2026: 44 pass manual, 3 fail,
   1 blocked).
3. `documentation/03-defect-log.csv` - 12 defects: 9 reproduced on the with-bugs variant
   (TS-001 to TS-009) and 3 found in the manual run on the stable version (TS-010 to TS-012)
   (Jira-importable format).
4. `documentation/04-test-summary-report.md` - results, metrics, gaps and conclusion.
5. `api/Toolshop-API-Smoke.postman_collection.json` + environment - 25 requests, 60 assertions.
6. `automation/` - Maven project with 11 automated UI tests, page objects, failure screenshots
   and a GitHub Actions workflow (`../.github/workflows/tests.yml`).

## 12. Responsibility matrix

| Activity | QA engineer | Developer |
| --- | --- | --- |
| Test case design | Responsible | Consulted |
| Execution and defect reporting | Responsible | Informed |
| Defect triage | Consulted | Responsible |
| Automation and suite maintenance | Responsible | Informed |
| Release sign-off | Responsible | Responsible |

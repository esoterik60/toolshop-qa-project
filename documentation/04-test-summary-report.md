# Test summary report - Toolshop e-commerce application

| | |
| --- | --- |
| **Project** | Toolshop QA project |
| **Report date** | 19.12.2026. |
| **Application under test** | https://practicesoftwaretesting.com (UI), https://api.practicesoftwaretesting.com (API) |
| **Defect hunting target** | https://with-bugs.practicesoftwaretesting.com |
| **Environment** | Windows 11, Chrome (Local browser) for the manual run, Google Chrome 159 headless, JDK 17 target, Maven 3.9, Newman |

---

## 1. Scope executed in this cycle

| Activity | Result |
| --- | --- |
| UI automation | 11 tests, 11 passed, 0 failed (headless Chrome, about one minute) |
| API collection | 25 requests, 60 assertions, 0 failed (Newman, 7.1 s, average response time 197 ms) |
| Manual test cases | 59 written: 11 passed through automation, 48 executed in Chrome on 19.12.2026: 44 passed, 3 failed, 1 blocked |
| Defect hunting (with-bugs variant) | 9 defects reproduced and logged (TS-001 to TS-009), all Open |
| Defects found by the manual run (stable version) | 3 defects logged (TS-010, TS-011, TS-012), all Open |
| Failure screenshot check | Passed: a deliberate failing test produced a PNG in `automation/target/screenshots/` |
| CI (GitHub Actions) | QA Suite run 50498732999 passed on 19.12.2026: UI suite 11/11 against the local Docker Toolshop, API collection 25 requests / 60 assertions |

## 2. Automated UI results

| Class | Tests | Result | What passed |
| --- | --- | --- | --- |
| `LoginTest` | 3 | 3 passed | valid login to /account, wrong password error, masked password and recovery links |
| `CatalogTest` | 4 | 4 passed | product grid, search, sort by price ascending, sort by name descending |
| `CartTest` | 2 | 2 passed | add with quantity 2 and totals, continue shopping |
| `CheckoutTest` | 2 | 2 passed | already-signed-in step and disabled address button, Cash on Delivery payment success |
| **Total** | **11** | **11 passed, 0 failed** | `BUILD SUCCESS` |

The suite does not click "Confirm" on the payment step, so it does not place orders in the shared
demo data.

## 3. API results

- Last run: 25 requests, 60 assertions, 0 failures.
- Folders: Catalog (4), Authentication (2), Cart (3), Checkout invoice (2), Negative cases (4),
  Catalog filters (6), Registration (4).
- Observation: `GET /products?search=hammer` does not filter the list (it returns the default
  first page), while `GET /products/search?q=hammer` returns the 6 hammer products. The
  collection uses `/products/search?q=` and the UI search uses the same endpoint.

## 4. Manual test cases

Executed in Chrome (Local browser, incognito) on 19.12.2026, module by module: the steps were run
on the real forms and the page was read after each step.

| Module | Cases | Pass (automated) | Pass (manual) | Failed | Blocked | Not run |
| --- | --- | --- | --- | --- | --- | --- |
| Login | 9 | 3 | 5 | 1 | 0 | 0 |
| Catalog | 10 | 4 | 6 | 0 | 0 | 0 |
| Cart | 8 | 2 | 6 | 0 | 0 | 0 |
| Checkout | 10 | 2 | 8 | 0 | 0 | 0 |
| Product detail | 6 | 0 | 6 | 0 | 0 | 0 |
| Account | 6 | 0 | 6 | 0 | 0 | 0 |
| Contact | 3 | 0 | 3 | 0 | 0 | 0 |
| Rentals | 2 | 0 | 1 | 1 | 0 | 0 |
| General | 5 | 0 | 3 | 1 | 1 | 0 |
| **Total** | **59** | **11** | **44** | **3** | **1** | **0** |

- Executed cases: 58 of 59 (11 automated + 47 manual: 44 passed, 3 failed). Passed: 55.
  Pass rate of executed cases: 94.8 %.
- Failed cases:
  - TC-006 - Forgot password confirmation shows the raw translation key
    `page.forgot-password.confirm` (TS-010).
  - TC-080 - Rentals page does not show the hourly rate for rental products (TS-011).
  - TC-091 - Cart step of checkout scrolls horizontally on a 375x812 mobile viewport (TS-012).
- Blocked case: TC-092 (keyboard tab order on the login page). The Tab key was not delivered to
  the page in the preview browser. The DOM focus order (Email, Password, password visibility
  button, Login) and the Bootstrap focus ring on a focused field were confirmed
  (`box-shadow: 0 0 0 4px rgba(13,110,253,0.25)`); a manual keyboard run is still needed.

Observations from the manual run:

- The main demo account `customer@practicesoftwaretesting.com` was locked by failed attempts
  during the session, so TC-008 was run as `customer2@practicesoftwaretesting.com`.
- TC-005, TC-061 and TC-062 used fresh accounts (`qa.manual.19dec.a@example.com`,
  `qa.manual.19dec.c@example.com`) so shared demo accounts were not locked or changed.
- The public demo data was reset during the session (product ids changed, the cart in progress
  became invalid), after the cart, checkout and account cases were already run.
- TC-034: the postcode lookup filled State with "Tennessee" for country RS and postal code
  11000; the State field was cleared to test the required-field validation.
- TC-054: a location-offer product was checked with the geolocation set to London
  (51.5, -0.12); the struck price, the discounted price and the -25 % badge were shown.
- TC-072: the contact form needs a message of at least 50 characters; a shorter message returns
  "Message must be minimal 50 characters".

## 5. Defects

| ID | Summary | Module | Severity | Priority | Found on |
| --- | --- | --- | --- | --- | --- |
| TS-001 | Home link in the main navigation opens the Contact page | Navigation | Major | Medium | with-bugs variant |
| TS-002 | Spelling errors: Contakt, Sorth, Serch, Blliling Adress, Oeps | UI text | Minor | Low | with-bugs variant |
| TS-003 | Toolshop logo is a broken image and has no alt text | Home page | Minor | Medium | with-bugs variant |
| TS-004 | Plus button on the product page does not change the quantity | Product detail | Major | High | with-bugs variant |
| TS-005 | Add to cart shows a red error although the item is added | Product detail | Major | High | with-bugs variant |
| TS-006 | Cart line total shows $00.00 instead of the line price | Checkout - cart | Major | High | with-bugs variant |
| TS-007 | Header shows "User Data not found" instead of the customer name | Header / account | Major | Medium | with-bugs variant |
| TS-008 | Empty login form is submitted and shows a server error | Login | Minor | Medium | with-bugs variant |
| TS-009 | Billing address step has no field labels, a misspelled heading and an empty Proceed button | Checkout - address | Major | Medium | with-bugs variant |
| TS-010 | Forgot password confirmation shows the raw translation key `page.forgot-password.confirm` | Login | Minor | Medium | stable version (TC-006) |
| TS-011 | Rentals page does not show the hourly rate for rental products | Rentals | Major | Medium | stable version (TC-080) |
| TS-012 | Cart step of checkout scrolls horizontally on a 375x812 mobile viewport | Cart | Minor | Low | stable version (TC-091) |

- The nine with-bugs defects (TS-001 to TS-009) were reproduced on the with-bugs variant on
  19.12.2026 with a headless Chrome probe; the same checks passed on the stable version. The DOM
  evidence is in `03-defect-log.csv`.
- The three stable defects (TS-010, TS-011, TS-012) were found by the manual run in Chrome; each
  one is linked to its test case and has steps, expected/actual result and evidence in
  `03-defect-log.csv`.
- All 12 defects are Open: 7 Major, 5 Minor. Three Major defects with High priority are on the
  with-bugs variant and block parts of the cart and checkout flow (TS-004, TS-005, TS-006); no
  Blocker or Critical defect is open on the stable version.

## 6. Not covered in this cycle

- TC-092 (keyboard tab order): blocked because the Tab key could not be delivered to the page in
  the preview browser; needs a manual keyboard run in a real browser.
- Cross-browser testing (Chrome only).
- Load, performance and security testing (only the basic 401/404 checks in the API collection).

## 7. Conclusion

The cycle is executed. The automated layer is green: 11 of 11 UI tests and all 25 API requests
pass against the stable application. The manual run covered all 48 manual cases in Chrome: 44
passed, 3 failed and 1 was blocked by the preview browser key handling. Requirement coverage:
47 of 51 requirements have at least one passed test case; FR-006, FR-070, FR-081 and FR-082
depend on the failed cases TC-006, TC-080, TC-091 and the blocked case TC-092.

12 defects are logged: 9 on the with-bugs variant (TS-001 to TS-009) and 3 on the stable version
(TS-010 Minor/Medium, TS-011 Major/Medium, TS-012 Minor/Low). All are Open. Before sign-off, fix
and retest TS-010, TS-011 and TS-012 on the stable version and complete TC-092 with a real
keyboard run. GitHub Actions CI is green (run 50498732999: UI suite 11/11 against the local
Docker Toolshop, API collection 25 requests / 60 assertions).

# Test summary report - Toolshop e-commerce application

| | |
| --- | --- |
| **Project** | Toolshop QA project |
| **Report date** | 19.12.2026. |
| **Application under test** | https://practicesoftwaretesting.com (UI), https://api.practicesoftwaretesting.com (API) |
| **Defect hunting target** | https://with-bugs.practicesoftwaretesting.com |
| **Environment** | Windows 11, Google Chrome 159 (headless for automation), JDK 17 target, Maven 3.9, Newman |

---

## 1. Scope executed in this cycle

| Activity | Result |
| --- | --- |
| UI automation | 11 tests, 11 passed, 0 failed (headless Chrome, about one minute) |
| API collection | 25 requests, 60 assertions, 0 failed (Newman, 7.1 s, average response time 197 ms) |
| Manual test cases | 59 written: 11 passed through automation, 48 not run |
| Defect hunting (with-bugs variant) | 9 defects reproduced and logged (TS-001 to TS-009), all Open |
| Failure screenshot check | Passed: a deliberate failing test produced a PNG in `automation/target/screenshots/` |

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

| Module | Cases | Pass (automated) | Not run |
| --- | --- | --- | --- |
| Login | 9 | 3 | 6 |
| Catalog | 10 | 4 | 6 |
| Cart | 8 | 2 | 6 |
| Checkout | 10 | 2 | 8 |
| Product detail | 6 | 0 | 6 |
| Account | 6 | 0 | 6 |
| Contact | 3 | 0 | 3 |
| Rentals | 2 | 0 | 2 |
| General | 5 | 0 | 5 |
| **Total** | **59** | **11** | **48** |

Expected results were checked against the live application on 19.12.2026 with a headless
browser probe (page texts, field names, payment options, account pages). That probe is not
manual execution; the 48 cases stay `Not Run` until a person executes them in a browser.

## 5. Defects (with-bugs variant)

| ID | Summary | Module | Severity | Priority |
| --- | --- | --- | --- | --- |
| TS-001 | Home link in the main navigation opens the Contact page | Navigation | Major | Medium |
| TS-002 | Spelling errors: Contakt, Sorth, Serch, Blliling Adress, Oeps | UI text | Minor | Low |
| TS-003 | Toolshop logo is a broken image and has no alt text | Home page | Minor | Medium |
| TS-004 | Plus button on the product page does not change the quantity | Product detail | Major | High |
| TS-005 | Add to cart shows a red error although the item is added | Product detail | Major | High |
| TS-006 | Cart line total shows $00.00 instead of the line price | Checkout - cart | Major | High |
| TS-007 | Header shows "User Data not found" instead of the customer name | Header / account | Major | Medium |
| TS-008 | Empty login form is submitted and shows a server error | Login | Minor | Medium |
| TS-009 | Billing address step has no field labels, a misspelled heading and an empty Proceed button | Checkout - address | Major | Medium |

All nine defects were reproduced with a headless Chrome probe on 19.12.2026; the DOM evidence is
in `03-defect-log.csv`. On the stable version the same checks passed, so the defects belong to
the with-bugs variant.

## 6. Not covered in this cycle

- The 48 manual-only cases (responsive layout, keyboard order, account locking, PDF invoice,
  contact form attachment, rentals, language switch).
- Cross-browser testing (Chrome only).
- Load, performance and security testing (only the basic 401/404 checks in the API collection).
- CI run on GitHub: the workflow is written but has not run yet.

## 7. Conclusion

The automated layer is green: 11 of 11 UI tests and all 25 API requests pass against the stable
application. The defect hunting session produced 9 reproduced defects on the buggy variant, three
of them Major with High priority in the checkout flow (TS-004, TS-005, TS-006). The manual
cycle is prepared but not executed; it is the next step before the project is presented as a
complete QA cycle.

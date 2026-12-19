# AGENTS.md

Rules for anyone (human or agent) working in this repository.

## Commits

- Never add AI attribution: no `Generated with ...` line, no `Co-Authored-By` trailer, no tool
  names anywhere in the commit message. The repository has one author and it stays that way.
- English only, imperative subject line, no trailing full stop, 72 characters or fewer
  (`Add failure screenshot listener to UI suite`).
- One blank line, then a body wrapped at 80 characters that explains *why* the change was made,
  not a restatement of the diff.
- One topic per commit; a code change and the documentation numbers it moves belong together.

## Running the suite

UI (TestNG, headless Chrome, ~60 s):

```bash
cd automation
mvn test                                # currently 11/11
mvn test -Dheadless=false               # watch the browser
mvn test -Dtest=CheckoutTest            # a single class
```

Maven is not always on `PATH` on the author's machine; then use the copy bundled with IntelliJ:
`<IntelliJ>/plugins/maven-plugin/lib/maven3/bin/mvn`.

API (Newman):

```bash
cd api
npx newman run Toolshop-API-Smoke.postman_collection.json \
             -e Toolshop-API-Local.postman_environment.json
```

## Numbers that must stay in agreement

Anything that changes a test, a case status or a defect has to update every place that counts it,
in the same commit:

| Where | What it holds |
| --- | --- |
| `documentation/02-test-cases.csv` | the case and its status (`Pass (automated)`, `Pass (manual)`, `Fail (TS-...)`, `Not Run`) |
| `documentation/03-defect-log.csv` | defect IDs (`TS-...`) that the test cases and reports reference |
| `documentation/04-test-summary-report.md` | totals, per-module counts, results |
| `README.md` | structure tree, run-command comments, results tables |
| `documentation/01-test-plan.md` | case count, suite and API counts, deliverables |
| `documentation/*_Toolshop.docx`, `documentation/*_Toolshop.xlsx` | the same counts repeated in the Word and Excel documents (generated from the CSVs) |

Before committing, grep for the number you just changed across `README.md` and `documentation/`
and run the suite, so the recorded result is real.

## Manual test cases

- Expected results in `02-test-cases.csv` must be checked against the live application. Do not
  write a message or screen text from memory.
- A case is `Pass (manual)` only after a person ran the steps in a real browser and saw the
  expected result. Automated checks and headless probes do not count as manual execution.
- A case that fails gets `Fail (TS-xxx)` and a matching row in the defect log.

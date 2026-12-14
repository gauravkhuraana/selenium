# Selenium Practice Programs (Java)

[![CI](https://github.com/gauravkhuraana/selenium/actions/workflows/ci.yml/badge.svg)](https://github.com/gauravkhuraana/selenium/actions/workflows/ci.yml)

A collection of small, independent Selenium WebDriver programs in Java. Each file under
`src/test/java/` shows one concept (alerts, waits, frames, windows, drag and drop, screenshots,
Excel data, Selenium Grid and so on) and can be run on its own.

## Tech stack

| Tool | Version |
| --- | --- |
| Java | 17+ |
| Selenium | 4.55.0 |
| TestNG | 7.12.0 |
| Apache POI (Excel) | 6.0.1 |
| Maven | 3.9+ |

You don't need to download browser drivers. Selenium Manager (built into Selenium 4.6+) finds or
downloads the right driver for the installed Chrome, Firefox or Edge.

## Getting started

```bash
git clone https://github.com/gauravkhuraana/selenium.git
cd selenium
mvn test-compile
```

## Running a program

Programs come in two kinds:

- **Plain Java programs** (have a `main` method, e.g. `getPagetitle.java`, `untrustedSite.java`):
  open the file in your IDE and click **Run**.
- **TestNG tests** (have `@Test` methods, e.g. `windowPosSize.java`, `Alerts.java`):
  click **Run** in the IDE, or from the command line:

```bash
mvn test -Dtest=windowPosSize
```

Run several classes at once with a comma: `mvn test -Dtest=windowPosSize,Alerts`.

> Many programs open public practice websites. If a program fails, check first whether that
> site has changed or gone offline.

## Topics covered

| Topic | Files |
| --- | --- |
| Browser and window basics | `driver`, `navigate`, `getPagetitle`, `getSourceCode`, `windowPosSize`, `windowLevelCommands`, `zoomInZoomOut`, `newTab`, `windowHandles` |
| Locating and interacting | `findElements`, `clickElement`, `submit`, `attributes`, `getCSSAttribute`, `getXY`, `checkBoxTesting`, `enableDisableElement`, `ElementPresence`, `invalidStateElement` |
| Waits and sync | `implicitWait`, `explicitWait`, `pageLoad`, `syncIssue`, `ajaxAuto`, `vanishingElement`, `imageLoadingTesting` |
| Alerts and pop-ups | `Alerts`, `unexepctedAlert`, `unexpectedAlertSametoSame`, `ReadToolTip` |
| Mouse and keyboard | `mouseActions`, `rightClick`, `dragAndDrop`, `dragAndDropTesting`, `testSlider`, `menu`, `scrolls`, `scrollIntoView` |
| Dropdowns, dates, tables and charts | `bootstrapDropdown`, `jQueryDropDwown`, `datePicker`, `dateSelection`, `dateSelector`, `datepickerQuestion`, `CalendarHandling`, `webTable`, `aggrid`, `CurrentPageTotalPage`, `graphHandling` |
| JavaScript | `javascripr`, `javaScriptdisabled`, `highlighter` |
| Screenshots and files | `screenshot1`, `getWebElementScreenshot`, `download`, `brokenlinks` |
| Browser setup | `profileFirefox`, `untrustedSite`, `openAOpenedBrowser`, `remoteDebugging`, `readNetworkCalls` |
| Data driven | `dataDriven`, `data`, `dataPropertyRead` (`dataFile.properties`), `excelReading`, `readCSVFiles` |
| TestNG | `testNG`, `TestNg_1`, `runTestNG`, `AssertionsTesting`, `baseSetup`, `useBaseClass` |
| Selenium Grid / Docker | `seleniumGrid`, `RunTestInDockerViaSelenium`, `grid` |
| Small end-to-end flows | `testAnApp` (OrangeHRM demo), `trackorders` (Flipkart), `gmailLogin` |
| Plain Java practice | `helloJava`, `reverseAString`, `RemoveDuplicates`, `numberSplit`, `javacount`, `dateTime` |

## CI (GitHub Actions)

`.github/workflows/ci.yml` runs on every push and pull request to `master`. It compiles every
program and runs a small smoke set (`windowPosSize`, `enableDisableElement`) in Chrome.

To run any program(s) in the cloud: open the **Actions** tab, pick **CI**, click
**Run workflow** and type the class names, e.g. `Alerts,windowHandles`. Test reports are
attached to each run as the `test-reports` artifact.

`azure-pipelines.yml` is kept for Azure DevOps.

## Selenium Grid with Docker

`docker-compose.yaml` starts a Selenium Grid 4 hub with one Chrome and one Firefox node:

```bash
docker compose up -d
```

- Grid UI: http://localhost:4445/ui
- `RemoteWebDriver` URL: `http://localhost:4445`
- Watch the browsers live (noVNC, password `secret`): Chrome http://localhost:7900,
  Firefox http://localhost:7901

Stop it with `docker compose down`.

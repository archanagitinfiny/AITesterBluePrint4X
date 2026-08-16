# Taste

- For Selenium automation, prefers XPath locators only; explicitly forbids CSS selectors, ID, and name attribute locators. Confidence: 0.9
- Forbids Thread.sleep(); requires WebDriverWait (explicit waits) or implicit waits instead. Confidence: 0.9
- Mandates Page Object Model with PageFactory, @FindBy annotations, constructor initialization, and reusable action methods. Confidence: 0.9
- Mandates TestNG with @Test, @BeforeTest, @AfterTest annotations and proper setup/teardown logic. Confidence: 0.8
- Requires robust exception handling (structured try-catch blocks) in both Page Object classes and test scripts. Confidence: 0.8
- Wants enterprise/production-grade, modular frameworks with a Maven project structure and "zero bad coding practice" (consistency, readability, modularity). Confidence: 0.8
- Requests "industry-level" QA documentation (Test Plans and Test Cases) — structured documents with scope, strategy, environment, entry/exit criteria, risks, and comprehensive test case suites covering functional, negative, boundary, UI, security, accessibility, performance, integration, compliance, UX, and cross-browser dimensions, using test IDs, priorities, steps, test data, and expected results. Confidence: 0.8
- Requires full traceability in test documentation: every test case mapped to a PRD requirement/section, with a traceability matrix summarizing PRD sections to test case IDs. Confidence: 0.8
- Prefers test cases written out line-by-line in an expanded, detailed format rather than condensed tables — each case with separate bulleted precondition lines, numbered test steps (one action per line), test data, and numbered expected results (one outcome per line). Confidence: 0.8

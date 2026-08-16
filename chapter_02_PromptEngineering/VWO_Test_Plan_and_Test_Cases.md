# Test Plan and Test Cases for VWO (app.vwo.com) — RICE POT Framework

## RICE POT Template

| Element | Content |
|---------|---------|
| **R**ole | QA Automation Tester, 15+ years experience in SaaS, A/B testing, CRM, and marketing platforms. Expert in Web application testing, Selenium, Java, TestNG, and Test Management. |
| **I**nstructions | Create an industry-level Test Plan and Test Cases for the VWO login page at https://app.vwo.com/#/login. Cover functional, UI, negative, validation, usability, accessibility, and security aspects. Provide testable, structured, enterprise-grade deliverables. |
| **C**ontext | VWO (Visual Website Optimizer) is a popular A/B testing and conversion optimization platform. The login page allows users to sign in with their email and password to access their dashboard. This document is used by QA engineers, developers, and project stakeholders. |
| **E**xample | For a login page, a test case would be: "Verify that a valid email and valid password logs the user into the dashboard successfully." |
| **P**arameters | Test Data: Valid email (qa@vwo.com), Invalid email (invalid@vwo.com), Valid password (Vwo@12345), Invalid password (wrongpass). Environment: https://app.vwo.com/#/login. Browser: Chrome, Firefox, Safari, Edge. |
| **O**utput | Industry-level Test Plan covering scope, strategy, entry/exit criteria, and a comprehensive Test Case suite with test IDs, priorities, and expected results. |
| **T**one | Technical, precise, enterprise-grade, structured, and professional. |

---

## 1. Test Plan

### 1.1 Document Information

| Attribute | Value |
|-----------|-------|
| **Project Name** | VWO Application |
| **Application URL** | https://app.vwo.com/#/login |
| **Document Version** | 1.0 |
| **Author** | QA Team |
| **Reviewer** | Test Lead / QA Manager |
| **Date** | 2026-08-16 |
| **Status** | Draft / Ready for Review |

### 1.2 Introduction

This Test Plan describes the strategy, scope, approach, and resources for testing the VWO login page (https://app.vwo.com/#/login). The goal is to ensure the login functionality is robust, secure, and user-friendly by validating functional, UI, negative, validation, usability, accessibility, and security scenarios.

### 1.3 Scope

#### In-Scope
- Login page rendering and navigation
- Email field validation (valid, invalid, blank, boundary)
- Password field validation (valid, invalid, blank, boundary)
- Login button behavior and error handling
- Remember Me functionality (if present)
- Forgot Password link and navigation
- Error messages and user feedback
- UI responsiveness and consistency
- Security aspects (input masking, SQL injection prevention, session handling)

#### Out-of-Scope
- API-level testing (unless via UI)
- Backend/database testing
- Mobile native application testing (responsive web only)
- Performance and load testing (unless explicitly requested)

### 1.4 Test Objectives

1. Validate that users can log in with valid credentials.
2. Validate that invalid credentials display appropriate error messages.
3. Ensure all mandatory fields are validated and user feedback is clear.
4. Verify the login page is user-friendly, responsive, and accessible.
5. Identify and document defects early to ensure a high-quality product.

### 1.5 Test Strategy

| Type | Approach |
|------|----------|
| **Functional Testing** | Verify all login page functionalities: valid login, invalid login, blank fields, Remember Me, Forgot Password, and redirection. |
| **UI Testing** | Validate page layout, alignment, styling, and consistency across browsers. |
| **Negative Testing** | Test invalid email formats, incorrect passwords, and blank submissions to ensure proper error handling. |
| **Boundary Testing** | Test minimum and maximum field lengths for email and password. |
| **Security Testing** | Verify password masking, SQL injection prevention, and no sensitive data leakage. |
| **Accessibility Testing** | Ensure labels, focus states, and keyboard navigation are accessible. |
| **Cross-Browser Testing** | Test on Chrome, Firefox, Safari, and Edge. |
| **Usability Testing** | Evaluate intuitive flow, clear labels, and user-friendly error messages. |

### 1.6 Test Environment

| Environment | Details |
|-------------|---------|
| **Application URL** | https://app.vwo.com/#/login |
| **Browsers** | Google Chrome (latest), Mozilla Firefox (latest), Microsoft Edge (latest), Safari (latest) |
| **Operating Systems** | Windows 10/11, macOS Ventura+, Ubuntu 22.04 |
| **Tools** | Selenium WebDriver, TestNG, Maven, Java 11+, Test Management Tool (Jira/Zephyr), BrowserStack/Sauce Labs (for cross-browser) |
| **Test Data** | Valid: qa@vwo.com / Vwo@12345; Invalid: invalid@vwo.com / wrongpass; Boundary values as defined in Test Cases |

### 1.7 Entry Criteria

- Application URL is accessible.
- Test environment is stable and available.
- Valid test credentials are provisioned.
- Test data (valid/invalid/boundary) is defined and available.
- All stakeholders have reviewed and approved the Test Plan.

### 1.8 Exit Criteria

- All planned test cases are executed.
- 100% of critical and high-priority test cases pass.
- No open critical or high defects.
- Medium and low defects are documented and triaged.
- Test summary report is prepared and shared with stakeholders.

### 1.9 Test Deliverables

1. This Test Plan document
2. Test Case suite (Section 2)
3. Test Execution Report (after execution)
4. Defect Report (if any)
5. Test Summary Report

### 1.10 Risks and Mitigations

| Risk | Impact | Mitigation |
|------|--------|------------|
| Application availability issues | Blocked execution | Coordinate with dev team; schedule during stable hours |
| Data dependency (valid credentials) | Functional tests fail | Use provisioned test accounts; mock if needed |
| Cross-browser inconsistencies | UI defects | Use BrowserStack/Sauce Labs for parallel testing |
| Environment instability | Delayed timeline | Early environment readiness check and smoke test |
| Security restrictions (Captcha/2FA) | Automated login blocked | Coordinate with team to disable or handle in test data |

---

## 2. Test Cases

### 2.1 Functional Test Cases

| Test Case ID | Test Case Title | Preconditions | Test Steps | Test Data | Expected Result | Priority | Test Type |
|--------------|-----------------|---------------|------------|-----------|-----------------|----------|-----------|
| TC_VWO_LOGIN_001 | Verify login page loads successfully | Application is accessible | 1. Navigate to https://app.vwo.com/#/login<br>2. Observe page load | URL: app.vwo.com/#/login | Login page loads within acceptable time; email and password fields, login button, and "Forgot Password" link are visible | High | Functional |
| TC_VWO_LOGIN_002 | Verify valid credentials allow login | Valid credentials available | 1. Navigate to login page<br>2. Enter valid email in email field<br>3. Enter valid password in password field<br>4. Click Login button | Email: qa@vwo.com<br>Password: Vwo@12345 | User is redirected to the VWO dashboard; login is successful | High | Functional |
| TC_VWO_LOGIN_003 | Verify invalid password shows error message | Login page loaded | 1. Enter valid email<br>2. Enter invalid password<br>3. Click Login button | Email: qa@vwo.com<br>Password: wrongpass | Error message is displayed indicating invalid credentials; user remains on login page | High | Negative |
| TC_VWO_LOGIN_004 | Verify invalid email shows error message | Login page loaded | 1. Enter invalid email<br>2. Enter valid password<br>3. Click Login button | Email: invalid@vwo.com<br>Password: Vwo@12345 | Error message is displayed indicating invalid email/credentials; user remains on login page | High | Negative |
| TC_VWO_LOGIN_005 | Verify blank email field shows validation error | Login page loaded | 1. Leave email field blank<br>2. Enter valid password<br>3. Click Login button | Email: (blank)<br>Password: Vwo@12345 | Validation error is displayed prompting user to enter email | High | Negative |
| TC_VWO_LOGIN_006 | Verify blank password field shows validation error | Login page loaded | 1. Enter valid email<br>2. Leave password field blank<br>3. Click Login button | Email: qa@vwo.com<br>Password: (blank) | Validation error is displayed prompting user to enter password | High | Negative |
| TC_VWO_LOGIN_007 | Verify both fields blank show validation errors | Login page loaded | 1. Leave both fields blank<br>2. Click Login button | Email: (blank)<br>Password: (blank) | Validation errors are displayed for both fields | High | Negative |
| TC_VWO_LOGIN_008 | Verify email field accepts valid email formats | Login page loaded | 1. Enter valid email with standard format<br>2. Enter valid password<br>3. Click Login | Email: user.name+tag@vwo.com | Login proceeds as expected for valid format | Medium | Functional |
| TC_VWO_LOGIN_009 | Verify Remember Me functionality | Login page loaded | 1. Select Remember Me checkbox<br>2. Enter valid credentials<br>3. Click Login | Valid credentials | Session is maintained after browser close (if supported) | Medium | Functional |
| TC_VWO_LOGIN_010 | Verify Forgot Password link navigates correctly | Login page loaded | 1. Click Forgot Password link | — | User is redirected to password reset page | Medium | Functional |
| TC_VWO_LOGIN_011 | Verify password field masks input | Login page loaded | 1. Enter password | Password: Vwo@12345 | Password characters are masked (displayed as dots) | Medium | Security |

### 2.2 Boundary and Validation Test Cases

| Test Case ID | Test Case Title | Preconditions | Test Steps | Test Data | Expected Result | Priority | Test Type |
|--------------|-----------------|---------------|------------|-----------|-----------------|---------|-----------|
| TC_VWO_LOGIN_012 | Verify email field minimum length validation | Login page loaded | 1. Enter email of 1 character<br>2. Click Login | Email: a | Validation error is displayed if minimum length is not met | Medium | Boundary |
| TC_VWO_LOGIN_013 | Verify email field maximum length validation | Login page loaded | 1. Enter email of maximum allowed length (e.g., 254 chars)<br>2. Click Login | Email: 254-character email | Field accepts input; validation applied at submission | Medium | Boundary |
| TC_VWO_LOGIN_014 | Verify password field minimum length validation | Login page loaded | 1. Enter password of 1 character<br>2. Click Login | Password: a | Validation error is displayed if minimum length is not met | Medium | Boundary |
| TC_VWO_LOGIN_015 | Verify password field maximum length validation | Login page loaded | 1. Enter password of maximum allowed length<br>2. Click Login | Password: 100-character value | Field accepts input; validation applied at submission | Medium | Boundary |
| TC_VWO_LOGIN_016 | Verify special characters in email field | Login page loaded | 1. Enter email with special characters (e.g., user#name@vwo.com)<br>2. Click Login | Email: user#name@vwo.com | Invalid format is rejected with error message | Medium | Validation |

### 2.3 UI and Usability Test Cases

| Test Case ID | Test Case Title | Preconditions | Test Steps | Test Data | Expected Result | Priority | Test Type |
|--------------|-----------------|---------------|------------|-----------|-----------------|---------|-----------|
| TC_VWO_LOGIN_017 | Verify login page layout and alignment | Login page loaded | 1. Observe layout of fields, labels, and buttons | — | All elements are aligned, properly spaced, and visually consistent | Medium | UI |
| TC_VWO_LOGIN_018 | Verify branding and logo display | Login page loaded | 1. Observe top section of page | — | VWO logo and branding are displayed correctly | Low | UI |
| TC_VWO_LOGIN_019 | Verify field labels are clear and descriptive | Login page loaded | 1. Observe email and password field labels | — | Labels clearly indicate expected input (e.g., "Email", "Password") | Medium | Usability |
| TC_VWO_LOGIN_020 | Verify responsive design on different screen sizes | Login page loaded on various devices | 1. Resize browser or open on mobile/tablet viewport | Viewports: 375px, 768px, 1280px, 1920px | Page renders correctly; no horizontal scroll or overlapping elements | Medium | UI/Responsive |
| TC_VWO_LOGIN_021 | Verify error messages are clear and user-friendly | Login page loaded | 1. Submit invalid credentials | Invalid credentials | Error message is displayed near the fields, clearly explaining the issue | High | Usability |

### 2.4 Security Test Cases

| Test Case ID | Test Case Title | Preconditions | Test Steps | Test Data | Expected Result | Priority | Test Type |
|--------------|-----------------|---------------|------------|-----------|-----------------|---------|-----------|
| TC_VWO_LOGIN_022 | Verify SQL injection prevention | Login page loaded | 1. Enter SQL injection string in email field (e.g., `' OR '1'='1`)<br>2. Click Login | Email: `' OR '1'='1` | Login fails; no database error or unauthorized access | High | Security |
| TC_VWO_LOGIN_023 | Verify XSS prevention | Login page loaded | 1. Enter script string in email field (e.g., `<script>alert(1)</script>`)<br>2. Click Login | Email: `<script>alert(1)</script>` | Script is not executed; treated as plain text | High | Security |
| TC_VWO_LOGIN_024 | Verify password is not exposed in URL or source | Login page loaded | 1. Perform login<br>2. Inspect URL and page source | Valid credentials | Password does not appear in URL, page source, or developer tools network payloads (excluding standard HTTPS) | High | Security |
| TC_VWO_LOGIN_025 | Verify session timeout behavior | User is logged in | 1. Wait for idle period<br>2. Attempt an action | — | Session expires; user is redirected to login page with appropriate message | Medium | Security |

### 2.5 Accessibility Test Cases

| Test Case ID | Test Case Title | Preconditions | Test Steps | Test Data | Expected Result | Priority | Test Type |
|--------------|-----------------|---------------|------------|-----------|-----------------|---------|-----------|
| TC_VWO_LOGIN_026 | Verify keyboard navigation | Login page loaded | 1. Use Tab key to navigate through fields and buttons | — | All interactive elements are reachable and focus is visible | Medium | Accessibility |
| TC_VWO_LOGIN_027 | Verify screen reader compatibility | Screen reader enabled | 1. Enable screen reader<br>2. Navigate the login page | — | Labels and elements are announced correctly | Medium | Accessibility |
| TC_VWO_LOGIN_028 | Verify color contrast for text and buttons | Login page loaded | 1. Inspect contrast ratios of text, labels, and buttons | — | Text and UI elements meet WCAG AA contrast requirements | Medium | Accessibility |

### 2.6 Cross-Browser Test Cases

| Test Case ID | Test Case Title | Preconditions | Test Steps | Test Data | Expected Result | Priority | Test Type |
|--------------|-----------------|---------------|------------|-----------|-----------------|---------|-----------|
| TC_VWO_LOGIN_029 | Verify login works on Chrome | Chrome installed | 1. Execute valid login flow on Chrome | Valid credentials | Login succeeds; page renders correctly | High | Cross-Browser |
| TC_VWO_LOGIN_030 | Verify login works on Firefox | Firefox installed | 1. Execute valid login flow on Firefox | Valid credentials | Login succeeds; page renders correctly | High | Cross-Browser |
| TC_VWO_LOGIN_031 | Verify login works on Edge | Edge installed | 1. Execute valid login flow on Edge | Valid credentials | Login succeeds; page renders correctly | High | Cross-Browser |
| TC_VWO_LOGIN_032 | Verify login works on Safari | Safari installed (macOS) | 1. Execute valid login flow on Safari | Valid credentials | Login succeeds; page renders correctly | High | Cross-Browser |

---

## 3. Test Data Summary

| Field | Valid Data | Invalid Data | Boundary Data |
|-------|------------|--------------|---------------|
| **Email** | qa@vwo.com, user.name+tag@vwo.com | invalid@vwo.com, user#name@vwo.com, (blank), `' OR '1'='1`, `<script>alert(1)</script>` | 1 char (min), 254 chars (max) |
| **Password** | Vwo@12345 | wrongpass, (blank), 1 char, 100 chars | 1 char (min), 100 chars (max) |

---

## 4. Defect Severity and Priority Definitions

| Severity | Definition |
|----------|------------|
| **Critical (S1)** | Application crash, data loss, security breach, login completely blocked |
| **High (S2)** | Major functionality broken (e.g., valid login fails) |
| **Medium (S3)** | Minor functionality broken (e.g., error message unclear) |
| **Low (S4)** | Cosmetic/UI issues, minor styling inconsistencies |

| Priority | Definition |
|----------|------------|
| **High (P1)** | Must be fixed before release |
| **Medium (P2)** | Should be fixed; workaround available |
| **Low (P3)** | Nice to fix; cosmetic or enhancement |

---

## 5. Approval

| Name | Role | Signature | Date |
|------|------|-----------|------|
| QA Tester | Test Case Author | | |
| Test Lead | Test Plan Reviewer | | |
| Project Manager | Approver | | |

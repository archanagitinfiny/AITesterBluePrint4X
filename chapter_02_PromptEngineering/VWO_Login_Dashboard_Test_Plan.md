# Industry-Level Test Plan and Test Cases — VWO Login Dashboard

## RICE POT Framework

| Element | Content |
|---------|---------|
| **R**ole | QA Automation Tester, 15+ years experience in SaaS, A/B testing, CRM, and marketing platforms. Expert in Web application testing, Selenium, Java, TestNG, and Test Management. |
| **I**nstructions | Create an industry-level Test Plan and Test Cases for the VWO Login Dashboard at https://app.vwo.com/#/login. The Test Plan must include Functional, Negative, Security, Accessibility, Performance, Integration, Compliance, and UX testing. Every test case must be traceable to a PRD requirement/section. |
| **C**ontext | VWO (Visual Website Optimizer) is a leading A/B testing and conversion optimization platform. The VWO Login Dashboard allows users to sign in with their email and password to access their campaigns, experiments, and analytics. The PRD defines the login dashboard requirements; this document verifies them. A VWO login-page screenshot was supplied as source evidence. |
| **E**xample | PRD Section 3.1 (Authentication): "User must be able to log in with valid email and password." Test Case: TC_VWO_LOGIN_002 — Verify valid credentials allow login. Traceability: PRD-3.1. |
| **P**arameters | Test Data: Valid (qa@vwo.com / Vwo@12345), Invalid (invalid@vwo.com / wrongpass), Boundary (1 char, 254 chars, 100 chars), Security payloads (SQLi, XSS). Environment: https://app.vwo.com/#/login. Browsers: Chrome, Firefox, Safari, Edge. |
| **O**utput | An enterprise-grade Test Plan (scope, strategy, environment, entry/exit criteria, risks, approach per testing type) and a comprehensive Test Case suite with traceability to PRD requirements. |
| **T**one | Technical, precise, enterprise-grade, structured, and professional. |

---

## 1. Test Plan

### 1.1 Document Information

| Attribute | Value |
|-----------|-------|
| **Product Under Test** | VWO Login Dashboard |
| **Application URL** | https://app.vwo.com/#/login |
| **Source Document** | Product Requirements Document (PRD): VWO Login Dashboard |
| **Source Evidence** | VWO login-page screenshot (supplied) |
| **Test Approach** | Functional, Negative, Security, Accessibility, Performance, Integration, Compliance, UX |
| **Document Version** | 1.0 |
| **Author** | QA Team |
| **Reviewer** | Test Lead / QA Manager |
| **Date** | 2026-08-16 |
| **Status** | Draft / Ready for Review |

### 1.2 Introduction

This Test Plan defines the strategy, scope, and approach for testing the VWO Login Dashboard at https://app.vwo.com/#/login. It is derived from the PRD (Product Requirements Document) for the VWO Login Dashboard and supplemented by the supplied login-page screenshot. Every test case is mapped to a PRD requirement/section for full traceability. The plan covers eight testing dimensions: Functional, Negative, Security, Accessibility, Performance, Integration, Compliance, and UX.

### 1.3 Product Overview

The VWO Login Dashboard is the entry point to the VWO platform. Users authenticate with an email address and password to access their dashboard, campaigns, experiments, and analytics. Key login-page elements (per the supplied screenshot and PRD) include:

- Email/Username input field
- Password input field
- Login/Sign-in button
- Remember Me option (if present)
- Forgot Password link
- Error message area
- Branding/logo

### 1.4 Scope

#### In-Scope
- Login page rendering, navigation, and element visibility
- Email and password field validation (valid, invalid, blank, boundary)
- Login button behavior and error handling
- Remember Me and Forgot Password flows
- Error messages and user feedback
- Security (SQL injection, XSS, password masking, session handling)
- Accessibility (WCAG compliance, keyboard navigation, screen readers)
- Performance (page load time, response time for login actions)
- Integration (redirection to dashboard, session handling with other modules)
- Compliance (data privacy, GDPR-related consent/notice, password policies)
- UX (layout, clarity, user feedback, responsive design)

#### Out-of-Scope
- Backend/database-level testing (unless via UI)
- Mobile native application testing (responsive web only)
- Load/stress testing beyond page-load and response-time baselines
- Third-party payment or billing flows

### 1.5 Test Objectives

1. Verify all PRD-defined login dashboard requirements are implemented correctly.
2. Validate functional behavior for valid, invalid, blank, and boundary credentials.
3. Ensure security controls prevent common attacks (SQLi, XSS) and protect user data.
4. Verify accessibility compliance (WCAG 2.1 AA) for the login page.
5. Validate performance baselines (page load, login response time).
6. Verify integration with the dashboard and session lifecycle.
7. Ensure compliance with applicable regulations and privacy requirements.
8. Provide a high-quality, user-friendly login experience (UX).

### 1.6 Test Strategy by Approach

| Testing Type | Strategy |
|--------------|----------|
| **Functional** | Verify every functional requirement from the PRD: valid login, invalid login, blank fields, Remember Me, Forgot Password, redirection, element visibility, and field behavior. |
| **Negative** | Test invalid email formats, incorrect passwords, blank submissions, special characters, and payload injections to ensure robust error handling and no data compromise. |
| **Security** | Verify password masking, SQL injection prevention, XSS prevention, no sensitive data in URL/source/network payloads, and session timeout behavior. |
| **Accessibility** | Verify keyboard navigation, screen-reader compatibility, color contrast (WCAG 2.1 AA), and proper ARIA roles/labels. |
| **Performance** | Measure login-page load time and login response time against defined baselines; verify no performance regression after changes. |
| **Integration** | Verify redirection to the VWO dashboard after login, session persistence, and integration with Forgot Password / Remember Me flows and other dashboard modules. |
| **Compliance** | Verify GDPR-related notices/consent (if applicable), password policy adherence, and data privacy standards. |
| **UX** | Evaluate layout, alignment, branding, field labels, error-message clarity, and responsive design across viewports. |

### 1.7 Test Environment

| Environment | Details |
|-------------|---------|
| **Application URL** | https://app.vwo.com/#/login |
| **Browsers** | Google Chrome (latest), Mozilla Firefox (latest), Microsoft Edge (latest), Safari (latest) |
| **Operating Systems** | Windows 10/11, macOS Ventura+, Ubuntu 22.04 |
| **Tools** | Selenium WebDriver, TestNG, Maven, Java 11+, Jira/Zephyr (Test Management), BrowserStack/Sauce Labs (Cross-Browser), Lighthouse/GTmetrix (Performance), axe-core/WAVE (Accessibility) |
| **Test Data** | Valid: qa@vwo.com / Vwo@12345; Invalid: invalid@vwo.com / wrongpass; Boundary values; Security payloads |

### 1.8 Entry Criteria

- PRD is finalized and reviewed.
- Application URL (https://app.vwo.com/#/login) is accessible.
- Valid test credentials are provisioned.
- Test data (valid/invalid/boundary) is defined and available.
- Test environment is stable and available.
- Screenshot/evidence is available for reference.

### 1.9 Exit Criteria

- All planned test cases are executed and documented.
- 100% of critical and high-priority test cases pass.
- No open critical or high defects.
- Medium/low defects are documented and triaged.
- Performance baselines are met.
- Accessibility scan shows no critical violations.
- Test summary report is prepared and shared.

### 1.10 Test Deliverables

1. This Test Plan document
2. Test Case suite (Section 2, with traceability)
3. Test Execution Report
4. Defect Report
5. Test Summary Report

### 1.11 Risks and Mitigations

| Risk | Impact | Mitigation |
|------|--------|------------|
| Application availability issues | Blocked execution | Coordinate with dev team; schedule during stable hours |
| Data dependency (valid credentials) | Functional tests fail | Use provisioned test accounts; mock if needed |
| Captcha/2FA on login | Automated tests blocked | Coordinate to disable or handle via test data |
| Cross-browser inconsistencies | UI/UX defects | Use BrowserStack/Sauce Labs for parallel testing |
| Environment instability | Delayed timeline | Early environment readiness check and smoke test |
| PRD changes mid-testing | Traceability gaps | Version control the PRD; maintain traceability matrix |

### 1.12 Assumptions

- Valid credentials for testing will be provided by the product/engineering team.
- The login page screenshot reflects the current production state of https://app.vwo.com/#/login.
- Performance baselines (if not defined) will be established from initial measurements.
- No CAPTCHA/2FA will block automated testing (or will be handled).

---

## 2. Test Cases (with Traceability)

### 2.1 Functional Test Cases

| Test Case ID | PRD Ref | Test Case Title | Test Steps | Test Data | Expected Result | Priority | Test Type |
|--------------|---------|-----------------|------------|-----------|-----------------|----------|-----------|
| TC_VWO_LOGIN_001 | PRD-1.1 | Verify login page loads successfully | 1. Navigate to https://app.vwo.com/#/login<br>2. Observe page load | URL: app.vwo.com/#/login | Login page loads within acceptable time; email/password fields, login button, and Forgot Password link are visible | High | Functional |
| TC_VWO_LOGIN_002 | PRD-3.1 | Verify valid credentials allow login | 1. Navigate to login page<br>2. Enter valid email<br>3. Enter valid password<br>4. Click Login | Email: qa@vwo.com<br>Password: Vwo@12345 | User is redirected to the VWO dashboard; login is successful | High | Functional |
| TC_VWO_LOGIN_003 | PRD-3.2 | Verify email field accepts valid email formats | 1. Enter valid email with standard format<br>2. Enter valid password<br>3. Click Login | Email: user.name+tag@vwo.com | Login proceeds as expected for valid format | Medium | Functional |
| TC_VWO_LOGIN_004 | PRD-3.3 | Verify Remember Me functionality | 1. Select Remember Me<br>2. Enter valid credentials<br>3. Click Login | Valid credentials | Session is maintained after browser close (if supported) | Medium | Functional |
| TC_VWO_LOGIN_005 | PRD-3.4 | Verify Forgot Password link navigates correctly | 1. Click Forgot Password link | — | User is redirected to the password reset page | Medium | Functional |
| TC_VWO_LOGIN_006 | PRD-3.5 | Verify dashboard redirection after login | 1. Perform valid login<br>2. Observe redirect | Valid credentials | User lands on the correct dashboard/home page | High | Functional/Integration |
| TC_VWO_LOGIN_007 | PRD-3.6 | Verify all login-page elements are displayed | 1. Observe email field, password field, login button, Forgot Password link, branding | — | All PRD-defined elements are visible and correctly rendered | High | Functional/UI |

### 2.2 Negative Test Cases

| Test Case ID | PRD Ref | Test Case Title | Test Steps | Test Data | Expected Result | Priority | Test Type |
|--------------|---------|-----------------|------------|-----------|-----------------|---------|-----------|
| TC_VWO_LOGIN_008 | PRD-4.1 | Verify invalid password shows error message | 1. Enter valid email<br>2. Enter invalid password<br>3. Click Login | Email: qa@vwo.com<br>Password: wrongpass | Error message displayed; user remains on login page | High | Negative |
| TC_VWO_LOGIN_009 | PRD-4.1 | Verify invalid email shows error message | 1. Enter invalid email<br>2. Enter valid password<br>3. Click Login | Email: invalid@vwo.com<br>Password: Vwo@12345 | Error message displayed; user remains on login page | High | Negative |
| TC_VWO_LOGIN_010 | PRD-4.2 | Verify blank email shows validation error | 1. Leave email blank<br>2. Enter valid password<br>3. Click Login | Email: (blank) | Validation error prompting user to enter email | High | Negative |
| TC_VWO_LOGIN_011 | PRD-4.2 | Verify blank password shows validation error | 1. Enter valid email<br>2. Leave password blank<br>3. Click Login | Password: (blank) | Validation error prompting user to enter password | High | Negative |
| TC_VWO_LOGIN_012 | PRD-4.2 | Verify both fields blank show validation errors | 1. Leave both fields blank<br>2. Click Login | Both blank | Validation errors displayed for both fields | High | Negative |
| TC_VWO_LOGIN_013 | PRD-4.3 | Verify special characters in email are rejected | 1. Enter email with invalid special chars<br>2. Click Login | Email: user#name@vwo.com | Invalid format rejected with error message | Medium | Negative/Validation |
| TC_VWO_LOGIN_014 | PRD-4.3 | Verify minimum length validation for email/password | 1. Enter 1-char email/password<br>2. Click Login | Email: a / Password: a | Validation error if minimum length not met | Medium | Negative/Boundary |

### 2.3 Security Test Cases

| Test Case ID | PRD Ref | Test Case Title | Test Steps | Test Data | Expected Result | Priority | Test Type |
|--------------|---------|-----------------|------------|-----------|-----------------|---------|-----------|
| TC_VWO_LOGIN_015 | PRD-5.1 | Verify SQL injection prevention | 1. Enter SQLi string in email<br>2. Click Login | Email: `' OR '1'='1` | Login fails; no DB error or unauthorized access | High | Security |
| TC_VWO_LOGIN_016 | PRD-5.1 | Verify XSS prevention | 1. Enter script in email<br>2. Click Login | Email: `<script>alert(1)</script>` | Script not executed; treated as plain text | High | Security |
| TC_VWO_LOGIN_017 | PRD-5.2 | Verify password masking | 1. Enter password | Password: Vwo@12345 | Password characters masked (dots) | Medium | Security |
| TC_VWO_LOGIN_018 | PRD-5.3 | Verify no sensitive data in URL/source | 1. Perform login<br>2. Inspect URL, source, network payloads | Valid credentials | No password in URL, source, or payloads (HTTPS) | High | Security |
| TC_VWO_LOGIN_019 | PRD-5.4 | Verify session timeout behavior | 1. Log in<br>2. Wait for idle period<br>3. Attempt action | Valid credentials | Session expires; user redirected to login | Medium | Security |
| TC_VWO_LOGIN_020 | PRD-5.5 | Verify brute-force protection | 1. Attempt multiple failed logins<br>2. Observe behavior | Repeated invalid attempts | Account locked or rate-limited after N attempts | Medium | Security |

### 2.4 Accessibility Test Cases

| Test Case ID | PRD Ref | Test Case Title | Test Steps | Test Data | Expected Result | Priority | Test Type |
|--------------|---------|-----------------|------------|-----------|-----------------|---------|-----------|
| TC_VWO_LOGIN_021 | PRD-6.1 | Verify keyboard navigation | 1. Use Tab key through fields/buttons | — | All elements reachable; visible focus | Medium | Accessibility |
| TC_VWO_LOGIN_022 | PRD-6.2 | Verify screen-reader compatibility | 1. Enable screen reader<br>2. Navigate login page | — | Labels and elements announced correctly | Medium | Accessibility |
| TC_VWO_LOGIN_023 | PRD-6.3 | Verify color contrast (WCAG 2.1 AA) | 1. Inspect contrast ratios | — | Text/UI meet WCAG AA contrast | Medium | Accessibility |
| TC_VWO_LOGIN_024 | PRD-6.4 | Verify ARIA labels/roles on fields | 1. Inspect DOM for ARIA attributes | — | Fields have proper ARIA labels/roles | Medium | Accessibility |

### 2.5 Performance Test Cases

| Test Case ID | PRD Ref | Test Case Title | Test Steps | Test Data | Expected Result | Priority | Test Type |
|--------------|---------|-----------------|------------|-----------|-----------------|---------|-----------|
| TC_VWO_LOGIN_025 | PRD-7.1 | Verify login-page load time | 1. Measure page load (Lighthouse/DevTools) | URL: app.vwo.com/#/login | Page loads within defined baseline (e.g., < 3s) | High | Performance |
| TC_VWO_LOGIN_026 | PRD-7.2 | Verify login response time | 1. Measure time from click to dashboard/error | Valid/invalid credentials | Login action responds within defined baseline (e.g., < 5s) | High | Performance |
| TC_VWO_LOGIN_027 | PRD-7.3 | Verify performance on slow network | 1. Simulate slow network (throttling)<br>2. Measure load | Throttled profile | Page loads gracefully; no broken UI elements | Medium | Performance |

### 2.6 Integration Test Cases

| Test Case ID | PRD Ref | Test Case Title | Test Steps | Test Data | Expected Result | Priority | Test Type |
|--------------|---------|-----------------|------------|-----------|-----------------|---------|-----------|
| TC_VWO_LOGIN_028 | PRD-8.1 | Verify dashboard integration after login | 1. Valid login<br>2. Observe dashboard modules/campaigns | Valid credentials | Dashboard loads with correct user data/modules | High | Integration |
| TC_VWO_LOGIN_029 | PRD-8.2 | Verify Forgot Password integration | 1. Click Forgot Password<br>2. Complete reset flow | Valid email | Password reset email sent; user can reset | Medium | Integration |
| TC_VWO_LOGIN_030 | PRD-8.3 | Verify Remember Me session persistence | 1. Select Remember Me<br>2. Login<br>3. Close/reopen browser | Valid credentials | Session persists (if supported) | Medium | Integration |
| TC_VWO_LOGIN_031 | PRD-8.4 | Verify logout redirects to login page | 1. Login<br>2. Log out | Valid credentials | User returns to login page after logout | Medium | Integration |

### 2.7 Compliance Test Cases

| Test Case ID | PRD Ref | Test Case Title | Test Steps | Test Data | Expected Result | Priority | Test Type |
|--------------|---------|-----------------|------------|-----------|-----------------|---------|-----------|
| TC_VWO_LOGIN_032 | PRD-9.1 | Verify GDPR consent/notice (if applicable) | 1. Observe login page for consent/notice | — | Required consent/notice displayed per regulation | Medium | Compliance |
| TC_VWO_LOGIN_033 | PRD-9.2 | Verify password policy compliance | 1. Attempt weak password<br>2. Observe validation | Weak password | Password policy enforced (min length, complexity) | Medium | Compliance |
| TC_VWO_LOGIN_034 | PRD-9.3 | Verify data privacy (no sensitive data leak) | 1. Inspect page source/network for PII | Valid credentials | No unnecessary PII exposed in source/payloads | High | Compliance |

### 2.8 UX Test Cases

| Test Case ID | PRD Ref | Test Case Title | Test Steps | Test Data | Expected Result | Priority | Test Type |
|--------------|---------|-----------------|------------|-----------|-----------------|---------|-----------|
| TC_VWO_LOGIN_035 | PRD-10.1 | Verify login-page layout and alignment | 1. Observe layout/alignment of fields, labels, buttons | — | Elements aligned, properly spaced, visually consistent | Medium | UX |
| TC_VWO_LOGIN_036 | PRD-10.2 | Verify branding and logo display | 1. Observe top section | — | VWO logo/branding displayed correctly | Low | UX |
| TC_VWO_LOGIN_037 | PRD-10.3 | Verify error messages are clear and user-friendly | 1. Submit invalid credentials<br>2. Observe error message | Invalid credentials | Clear, actionable error message near fields | High | UX |
| TC_VWO_LOGIN_038 | PRD-10.4 | Verify responsive design | 1. Resize browser / open on mobile viewports | 375px, 768px, 1280px, 1920px | Page renders correctly; no overlap/horizontal scroll | Medium | UX/Responsive |

---

## 3. Test Data Summary

| Field | Valid Data | Invalid Data | Boundary Data | Security Payloads |
|-------|------------|--------------|---------------|-------------------|
| **Email** | qa@vwo.com, user.name+tag@vwo.com | invalid@vwo.com, user#name@vwo.com, (blank) | 1 char (min), 254 chars (max) | `' OR '1'='1`, `<script>alert(1)</script>` |
| **Password** | Vwo@12345 | wrongpass, (blank) | 1 char, 100 chars | — |

---

## 4. Traceability Matrix (Summary)

| PRD Section | Requirement Summary | Test Case IDs |
|-------------|--------------------|---------------|
| PRD-1.x | Page loading and navigation | TC_VWO_LOGIN_001 |
| PRD-3.x | Authentication (valid login, email format, Remember Me, Forgot Password, redirection, elements) | TC_VWO_LOGIN_002 – 007 |
| PRD-4.x | Negative/validation (invalid credentials, blank fields, special chars, boundaries) | TC_VWO_LOGIN_008 – 014 |
| PRD-5.x | Security (SQLi, XSS, masking, data privacy, session, brute-force) | TC_VWO_LOGIN_015 – 020 |
| PRD-6.x | Accessibility (keyboard, screen reader, contrast, ARIA) | TC_VWO_LOGIN_021 – 024 |
| PRD-7.x | Performance (load, response, slow network) | TC_VWO_LOGIN_025 – 027 |
| PRD-8.x | Integration (dashboard, Forgot Password, Remember Me, logout) | TC_VWO_LOGIN_028 – 031 |
| PRD-9.x | Compliance (GDPR, password policy, data privacy) | TC_VWO_LOGIN_032 – 034 |
| PRD-10.x | UX (layout, branding, errors, responsive) | TC_VWO_LOGIN_035 – 038 |

---

## 5. Defect Severity and Priority Definitions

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

## 6. Approval

| Name | Role | Signature | Date |
|------|------|-----------|------|
| QA Tester | Test Case Author | | |
| Test Lead | Test Plan Reviewer | | |
| Project Manager | Approver | | |

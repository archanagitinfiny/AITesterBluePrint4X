# VWO Login Dashboard — Detailed Test Cases (Line-by-Line)

**Product Under Test:** VWO Login Dashboard (app.vwo.com)
**Source Document:** PRD — VWO Login Dashboard
**Test Approach:** Functional, Negative, Security, Accessibility, Performance, Integration, Compliance, UX
**Traceability:** Every test case is mapped to a PRD requirement/section

---

## Functional Test Cases

---

### TC_VWO_LOGIN_001 — Verify login page loads successfully

- **PRD Ref:** PRD-1.1
- **Priority:** High
- **Test Type:** Functional
- **Preconditions:**
  - Application URL is accessible.
  - Browser is installed and working.

- **Test Steps:**
  1. Open the browser.
  2. Navigate to https://app.vwo.com/#/login
  3. Wait for the login page to load completely.
  4. Observe the page elements.

- **Test Data:**
  - URL: https://app.vwo.com/#/login

- **Expected Result:**
  1. The login page loads successfully within an acceptable time.
  2. The email field is visible.
  3. The password field is visible.
  4. The Login button is visible.
  5. The Forgot Password link is visible.

---

### TC_VWO_LOGIN_002 — Verify valid credentials allow login

- **PRD Ref:** PRD-3.1
- **Priority:** High
- **Test Type:** Functional
- **Preconditions:**
  - Login page is loaded.
  - Valid test credentials are available.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Enter valid email in the email field.
  3. Enter valid password in the password field.
  4. Click the Login button.
  5. Wait for the dashboard to load.

- **Test Data:**
  - Email: qa@vwo.com
  - Password: Vwo@12345

- **Expected Result:**
  1. No error message is displayed.
  2. User is redirected to the VWO dashboard.
  3. Login is successful.

---

### TC_VWO_LOGIN_003 — Verify email field accepts valid email formats

- **PRD Ref:** PRD-3.2
- **Priority:** Medium
- **Test Type:** Functional
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Enter a valid email with standard format (e.g., user.name+tag@vwo.com).
  3. Enter a valid password.
  4. Click the Login button.

- **Test Data:**
  - Email: user.name+tag@vwo.com
  - Password: Vwo@12345

- **Expected Result:**
  1. The email field accepts the valid format.
  2. Login proceeds as expected for a valid format.

---

### TC_VWO_LOGIN_004 — Verify Remember Me functionality

- **PRD Ref:** PRD-3.3
- **Priority:** Medium
- **Test Type:** Functional
- **Preconditions:**
  - Login page is loaded.
  - Valid test credentials are available.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Select the Remember Me checkbox.
  3. Enter valid credentials.
  4. Click the Login button.
  5. Close the browser.
  6. Reopen the browser.
  7. Navigate to the login URL.

- **Test Data:**
  - Email: qa@vwo.com
  - Password: Vwo@12345

- **Expected Result:**
  1. The Remember Me checkbox is selectable.
  2. Login is successful.
  3. Session is maintained after browser close (if supported by the application).

---

### TC_VWO_LOGIN_005 — Verify Forgot Password link navigates correctly

- **PRD Ref:** PRD-3.4
- **Priority:** Medium
- **Test Type:** Functional
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Click the Forgot Password link.
  3. Observe the navigation.

- **Test Data:**
  - None.

- **Expected Result:**
  1. User is redirected to the password reset page.
  2. The password reset page loads successfully.

---

### TC_VWO_LOGIN_006 — Verify dashboard redirection after login

- **PRD Ref:** PRD-3.5
- **Priority:** High
- **Test Type:** Functional / Integration
- **Preconditions:**
  - Login page is loaded.
  - Valid test credentials are available.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Enter valid credentials.
  3. Click the Login button.
  4. Wait for redirection.
  5. Observe the landing page URL and content.

- **Test Data:**
  - Email: qa@vwo.com
  - Password: Vwo@12345

- **Expected Result:**
  1. User is redirected to the correct dashboard/home page.
  2. The dashboard URL is correct.
  3. Dashboard content loads successfully.

---

### TC_VWO_LOGIN_007 — Verify all login-page elements are displayed

- **PRD Ref:** PRD-3.6
- **Priority:** High
- **Test Type:** Functional / UI
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Observe the email field.
  3. Observe the password field.
  4. Observe the Login button.
  5. Observe the Forgot Password link.
  6. Observe the branding/logo.

- **Test Data:**
  - None.

- **Expected Result:**
  1. The email field is visible.
  2. The password field is visible.
  3. The Login button is visible and enabled.
  4. The Forgot Password link is visible.
  5. The VWO branding/logo is visible.

---

## Negative Test Cases

---

### TC_VWO_LOGIN_008 — Verify invalid password shows error message

- **PRD Ref:** PRD-4.1
- **Priority:** High
- **Test Type:** Negative
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Enter a valid email.
  3. Enter an invalid password.
  4. Click the Login button.
  5. Observe the error message.

- **Test Data:**
  - Email: qa@vwo.com
  - Password: wrongpass

- **Expected Result:**
  1. An error message is displayed.
  2. The error message clearly indicates invalid credentials.
  3. The user remains on the login page.

---

### TC_VWO_LOGIN_009 — Verify invalid email shows error message

- **PRD Ref:** PRD-4.1
- **Priority:** High
- **Test Type:** Negative
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Enter an invalid email.
  3. Enter a valid password.
  4. Click the Login button.
  5. Observe the error message.

- **Test Data:**
  - Email: invalid@vwo.com
  - Password: Vwo@12345

- **Expected Result:**
  1. An error message is displayed.
  2. The error message clearly indicates invalid email/credentials.
  3. The user remains on the login page.

---

### TC_VWO_LOGIN_010 — Verify blank email shows validation error

- **PRD Ref:** PRD-4.2
- **Priority:** High
- **Test Type:** Negative
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Leave the email field blank.
  3. Enter a valid password.
  4. Click the Login button.
  5. Observe the validation message.

- **Test Data:**
  - Email: (blank)
  - Password: Vwo@12345

- **Expected Result:**
  1. A validation error is displayed.
  2. The validation error prompts the user to enter an email.
  3. The user cannot proceed without an email.

---

### TC_VWO_LOGIN_011 — Verify blank password shows validation error

- **PRD Ref:** PRD-4.2
- **Priority:** High
- **Test Type:** Negative
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Enter a valid email.
  3. Leave the password field blank.
  4. Click the Login button.
  5. Observe the validation message.

- **Test Data:**
  - Email: qa@vwo.com
  - Password: (blank)

- **Expected Result:**
  1. A validation error is displayed.
  2. The validation error prompts the user to enter a password.
  3. The user cannot proceed without a password.

---

### TC_VWO_LOGIN_012 — Verify both fields blank show validation errors

- **PRD Ref:** PRD-4.2
- **Priority:** High
- **Test Type:** Negative
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Leave both the email and password fields blank.
  3. Click the Login button.
  4. Observe the validation messages.

- **Test Data:**
  - Email: (blank)
  - Password: (blank)

- **Expected Result:**
  1. Validation errors are displayed for both fields.
  2. The user cannot proceed without credentials.

---

### TC_VWO_LOGIN_013 — Verify special characters in email are rejected

- **PRD Ref:** PRD-4.3
- **Priority:** Medium
- **Test Type:** Negative / Validation
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Enter an email with invalid special characters (e.g., user#name@vwo.com).
  3. Enter a valid password.
  4. Click the Login button.
  5. Observe the validation message.

- **Test Data:**
  - Email: user#name@vwo.com
  - Password: Vwo@12345

- **Expected Result:**
  1. The invalid format is rejected.
  2. An error message is displayed indicating an invalid email format.

---

### TC_VWO_LOGIN_014 — Verify minimum length validation for email/password

- **PRD Ref:** PRD-4.3
- **Priority:** Medium
- **Test Type:** Negative / Boundary
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Enter a 1-character email.
  3. Enter a 1-character password.
  4. Click the Login button.
  5. Observe the validation message.

- **Test Data:**
  - Email: a
  - Password: a

- **Expected Result:**
  1. A validation error is displayed.
  2. The validation error indicates the minimum length requirement is not met.

---

## Security Test Cases

---

### TC_VWO_LOGIN_015 — Verify SQL injection prevention

- **PRD Ref:** PRD-5.1
- **Priority:** High
- **Test Type:** Security
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Enter a SQL injection string in the email field.
  3. Enter any password.
  4. Click the Login button.
  5. Observe the application behavior.

- **Test Data:**
  - Email: `' OR '1'='1`
  - Password: any

- **Expected Result:**
  1. Login fails.
  2. No database error is displayed.
  3. No unauthorized access occurs.

---

### TC_VWO_LOGIN_016 — Verify XSS prevention

- **PRD Ref:** PRD-5.1
- **Priority:** High
- **Test Type:** Security
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Enter a script string in the email field.
  3. Enter any password.
  4. Click the Login button.
  5. Observe whether the script executes.

- **Test Data:**
  - Email: `<script>alert(1)</script>`
  - Password: any

- **Expected Result:**
  1. The script is not executed.
  2. The input is treated as plain text.
  3. No alert box appears.

---

### TC_VWO_LOGIN_017 — Verify password masking

- **PRD Ref:** PRD-5.2
- **Priority:** Medium
- **Test Type:** Security
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Click the password field.
  3. Enter a password.
  4. Observe the displayed characters.

- **Test Data:**
  - Password: Vwo@12345

- **Expected Result:**
  1. Password characters are masked.
  2. Characters are displayed as dots or asterisks.
  3. The actual password is not visible.

---

### TC_VWO_LOGIN_018 — Verify no sensitive data in URL or source

- **PRD Ref:** PRD-5.3
- **Priority:** High
- **Test Type:** Security
- **Preconditions:**
  - Login page is loaded.
  - Valid test credentials are available.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Perform a valid login.
  3. Inspect the URL.
  4. Inspect the page source.
  5. Inspect the network payloads in developer tools.

- **Test Data:**
  - Email: qa@vwo.com
  - Password: Vwo@12345

- **Expected Result:**
  1. The password does not appear in the URL.
  2. The password does not appear in the page source.
  3. The password does not appear in network payloads (excluding standard HTTPS encryption).

---

### TC_VWO_LOGIN_019 — Verify session timeout behavior

- **PRD Ref:** PRD-5.4
- **Priority:** Medium
- **Test Type:** Security
- **Preconditions:**
  - User is logged in.

- **Test Steps:**
  1. Log in with valid credentials.
  2. Wait for the idle period to elapse.
  3. Attempt to perform an action.

- **Test Data:**
  - Email: qa@vwo.com
  - Password: Vwo@12345

- **Expected Result:**
  1. The session expires after the idle period.
  2. The user is redirected to the login page.
  3. An appropriate session-expired message is displayed.

---

### TC_VWO_LOGIN_020 — Verify brute-force protection

- **PRD Ref:** PRD-5.5
- **Priority:** Medium
- **Test Type:** Security
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Attempt multiple failed logins consecutively.
  3. Observe the application behavior.

- **Test Data:**
  - Repeated invalid credentials.

- **Expected Result:**
  1. The account is locked after a defined number of failed attempts.
  2. Or the user is rate-limited.
  3. An appropriate message is displayed.

---

## Accessibility Test Cases

---

### TC_VWO_LOGIN_021 — Verify keyboard navigation

- **PRD Ref:** PRD-6.1
- **Priority:** Medium
- **Test Type:** Accessibility
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Press the Tab key repeatedly.
  3. Observe the focus movement through fields and buttons.

- **Test Data:**
  - None.

- **Expected Result:**
  1. All interactive elements are reachable with the Tab key.
  2. The focus is visible on each element.
  3. The focus order is logical.

---

### TC_VWO_LOGIN_022 — Verify screen-reader compatibility

- **PRD Ref:** PRD-6.2
- **Priority:** Medium
- **Test Type:** Accessibility
- **Preconditions:**
  - A screen reader is enabled.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Enable the screen reader.
  3. Navigate through the login page.
  4. Listen to the announced elements.

- **Test Data:**
  - None.

- **Expected Result:**
  1. Field labels are announced correctly.
  2. Buttons and links are announced correctly.
  3. Error messages are announced correctly.

---

### TC_VWO_LOGIN_023 — Verify color contrast (WCAG 2.1 AA)

- **PRD Ref:** PRD-6.3
- **Priority:** Medium
- **Test Type:** Accessibility
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Inspect the contrast ratios of text, labels, and buttons.
  3. Compare against WCAG 2.1 AA requirements.

- **Test Data:**
  - None.

- **Expected Result:**
  1. Text and UI elements meet WCAG AA contrast requirements.
  2. No contrast-related accessibility violations are found.

---

### TC_VWO_LOGIN_024 — Verify ARIA labels and roles on fields

- **PRD Ref:** PRD-6.4
- **Priority:** Medium
- **Test Type:** Accessibility
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Open developer tools.
  3. Inspect the DOM for ARIA attributes on fields and buttons.
  4. Observe the ARIA roles and labels.

- **Test Data:**
  - None.

- **Expected Result:**
  1. Fields have proper ARIA labels.
  2. Buttons have proper ARIA roles.
  3. Error messages are associated with the correct fields.

---

## Performance Test Cases

---

### TC_VWO_LOGIN_025 — Verify login-page load time

- **PRD Ref:** PRD-7.1
- **Priority:** High
- **Test Type:** Performance
- **Preconditions:**
  - Login page is accessible.
  - Performance measurement tool is available (Lighthouse / DevTools).

- **Test Steps:**
  1. Open the performance measurement tool.
  2. Navigate to https://app.vwo.com/#/login
  3. Measure the page load time.
  4. Record the result.

- **Test Data:**
  - URL: https://app.vwo.com/#/login

- **Expected Result:**
  1. The page loads within the defined baseline (e.g., less than 3 seconds).
  2. No performance regression is observed.

---

### TC_VWO_LOGIN_026 — Verify login response time

- **PRD Ref:** PRD-7.2
- **Priority:** High
- **Test Type:** Performance
- **Preconditions:**
  - Login page is loaded.
  - Valid and invalid test credentials are available.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Enter credentials.
  3. Click the Login button.
  4. Measure the time from click to the dashboard or error message.
  5. Record the result.

- **Test Data:**
  - Email: qa@vwo.com
  - Password: Vwo@12345

- **Expected Result:**
  1. The login action responds within the defined baseline (e.g., less than 5 seconds).
  2. No performance regression is observed.

---

### TC_VWO_LOGIN_027 — Verify performance on slow network

- **PRD Ref:** PRD-7.3
- **Priority:** Medium
- **Test Type:** Performance
- **Preconditions:**
  - Browser network throttling is available.

- **Test Steps:**
  1. Enable network throttling (slow profile) in developer tools.
  2. Navigate to https://app.vwo.com/#/login
  3. Observe the page loading behavior.

- **Test Data:**
  - Throttled network profile.

- **Expected Result:**
  1. The page loads gracefully on a slow network.
  2. No broken UI elements appear.
  3. A loading indicator is shown if needed.

---

## Integration Test Cases

---

### TC_VWO_LOGIN_028 — Verify dashboard integration after login

- **PRD Ref:** PRD-8.1
- **Priority:** High
- **Test Type:** Integration
- **Preconditions:**
  - Login page is loaded.
  - Valid test credentials are available.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Enter valid credentials.
  3. Click the Login button.
  4. Wait for the dashboard to load.
  5. Observe the dashboard modules and campaigns.

- **Test Data:**
  - Email: qa@vwo.com
  - Password: Vwo@12345

- **Expected Result:**
  1. The dashboard loads successfully.
  2. The correct user data is displayed.
  3. Campaigns and modules are accessible.

---

### TC_VWO_LOGIN_029 — Verify Forgot Password integration

- **PRD Ref:** PRD-8.2
- **Priority:** Medium
- **Test Type:** Integration
- **Preconditions:**
  - Login page is loaded.
  - Valid email is available.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Click the Forgot Password link.
  3. Complete the reset flow.
  4. Check the registered email inbox.

- **Test Data:**
  - Email: qa@vwo.com

- **Expected Result:**
  1. The password reset page loads.
  2. A password reset email is sent.
  3. The user can reset the password successfully.

---

### TC_VWO_LOGIN_030 — Verify Remember Me session persistence

- **PRD Ref:** PRD-8.3
- **Priority:** Medium
- **Test Type:** Integration
- **Preconditions:**
  - Login page is loaded.
  - Valid test credentials are available.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Select the Remember Me checkbox.
  3. Enter valid credentials.
  4. Click the Login button.
  5. Close the browser.
  6. Reopen the browser.
  7. Navigate to the login URL.

- **Test Data:**
  - Email: qa@vwo.com
  - Password: Vwo@12345

- **Expected Result:**
  1. The session persists after the browser is reopened (if supported).
  2. The user is not required to log in again.

---

### TC_VWO_LOGIN_031 — Verify logout redirects to login page

- **PRD Ref:** PRD-8.4
- **Priority:** Medium
- **Test Type:** Integration
- **Preconditions:**
  - User is logged in.

- **Test Steps:**
  1. Log in with valid credentials.
  2. Click the Logout option.
  3. Observe the redirection.

- **Test Data:**
  - Email: qa@vwo.com
  - Password: Vwo@12345

- **Expected Result:**
  1. The user is logged out successfully.
  2. The user is redirected to the login page.

---

## Compliance Test Cases

---

### TC_VWO_LOGIN_032 — Verify GDPR consent or notice (if applicable)

- **PRD Ref:** PRD-9.1
- **Priority:** Medium
- **Test Type:** Compliance
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Observe the page for consent or notice elements.
  3. Verify the notice content and behavior.

- **Test Data:**
  - None.

- **Expected Result:**
  1. Required consent/notice is displayed per regulation.
  2. The notice is clear and accessible.

---

### TC_VWO_LOGIN_033 — Verify password policy compliance

- **PRD Ref:** PRD-9.2
- **Priority:** Medium
- **Test Type:** Compliance
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Attempt to enter a weak password.
  3. Observe the validation behavior.

- **Test Data:**
  - Weak password value.

- **Expected Result:**
  1. The password policy is enforced.
  2. Minimum length and complexity requirements are validated.
  3. An appropriate message is displayed.

---

### TC_VWO_LOGIN_034 — Verify data privacy (no sensitive data leak)

- **PRD Ref:** PRD-9.3
- **Priority:** High
- **Test Type:** Compliance
- **Preconditions:**
  - Login page is loaded.
  - Valid test credentials are available.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Perform a valid login.
  3. Inspect the page source.
  4. Inspect the network payloads.

- **Test Data:**
  - Email: qa@vwo.com
  - Password: Vwo@12345

- **Expected Result:**
  1. No unnecessary personal information is exposed.
  2. Sensitive data is not visible in the source or payloads.

---

## UX Test Cases

---

### TC_VWO_LOGIN_035 — Verify login-page layout and alignment

- **PRD Ref:** PRD-10.1
- **Priority:** Medium
- **Test Type:** UX
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Observe the layout of fields, labels, and buttons.
  3. Check alignment and spacing.

- **Test Data:**
  - None.

- **Expected Result:**
  1. All elements are aligned properly.
  2. Spacing is consistent.
  3. The page looks visually consistent.

---

### TC_VWO_LOGIN_036 — Verify branding and logo display

- **PRD Ref:** PRD-10.2
- **Priority:** Low
- **Test Type:** UX
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Observe the top section of the page.
  3. Check the logo and branding.

- **Test Data:**
  - None.

- **Expected Result:**
  1. The VWO logo is displayed correctly.
  2. The branding is consistent with the product.

---

### TC_VWO_LOGIN_037 — Verify error messages are clear and user-friendly

- **PRD Ref:** PRD-10.3
- **Priority:** High
- **Test Type:** UX
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Submit invalid credentials.
  3. Observe the error message.

- **Test Data:**
  - Email: invalid@vwo.com
  - Password: wrongpass

- **Expected Result:**
  1. A clear error message is displayed.
  2. The message explains the issue in user-friendly language.
  3. The message is displayed near the relevant fields.

---

### TC_VWO_LOGIN_038 — Verify responsive design

- **PRD Ref:** PRD-10.4
- **Priority:** Medium
- **Test Type:** UX / Responsive
- **Preconditions:**
  - Login page is loaded.

- **Test Steps:**
  1. Navigate to https://app.vwo.com/#/login
  2. Resize the browser to different viewports.
  3. Observe the page rendering at each viewport.

- **Test Data:**
  - Viewports: 375px, 768px, 1280px, 1920px

- **Expected Result:**
  1. The page renders correctly at all viewports.
  2. No elements overlap.
  3. No horizontal scroll appears.

---

## Traceability Matrix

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

*End of Test Case Document*

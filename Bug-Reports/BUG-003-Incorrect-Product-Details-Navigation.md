# BUG-003: Incorrect Product Details Navigation

**Bug ID:** BUG-003  
**Module:** Product Details  
**Test Account:** problem_user  
**Severity:** High  
**Priority:** High  
**Status:** Open

## Steps to Reproduce
1. Open https://www.saucedemo.com/
2. Login using `problem_user` / `secret_sauce`.
3. Navigate to the Products page.
4. Click on Sauce Labs Backpack.

## Expected Result
The product details page should display Sauce Labs Backpack with its correct name, image, description, and price ($29.99).

## Actual Result
Clicking Sauce Labs Backpack opens the Sauce Labs Fleece Jacket details page instead.

## Evidence
Screenshot: `BUG-003-incorrect-product-details.png`

## Test Result
Fail

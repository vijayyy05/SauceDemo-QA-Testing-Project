# BUG-002: Incorrect Product Images

**Bug ID:** BUG-002  
**Module:** Product Listing  
**Test Account:** problem_user  
**Severity:** Medium  
**Priority:** Medium  
**Status:** Open

## Steps to Reproduce
1. Open https://www.saucedemo.com/
2. Login using `problem_user` / `secret_sauce`.
3. Navigate to the Products page.
4. Observe all product images.

## Expected Result
Each product should display its correct corresponding product image.

## Actual Result
All six products display incorrect dog images instead of their actual product images.

## Evidence
Screenshot: `BUG-002-incorrect-product-images.png`

## Test Result
Fail

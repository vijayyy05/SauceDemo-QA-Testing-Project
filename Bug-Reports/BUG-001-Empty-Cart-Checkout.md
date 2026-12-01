# BUG-001: Checkout Allows Proceeding with an Empty Cart

**Bug ID:** BUG-001  
**Module:** Checkout  
**Test Case ID:** TC019  
**Severity:** Medium  
**Priority:** Medium  
**Status:** Open

## Steps to Reproduce
1. Open https://www.saucedemo.com/
2. Login using valid credentials.
3. Add a product to the cart.
4. Remove all products from the cart.
5. Open the shopping cart.
6. Click Checkout.

## Expected Result
The application should prevent the user from proceeding to checkout when the cart is empty.

## Actual Result
The Checkout Overview page opens even when the cart is empty. It displays:

- Item total: $0
- Tax: $0.00
- Total: $0.00
- Finish button is available.

## Evidence
Observed on the SauceDemo Checkout Overview page with zero items in the cart.

## Test Result
TC019 – FAIL

## Status
Open

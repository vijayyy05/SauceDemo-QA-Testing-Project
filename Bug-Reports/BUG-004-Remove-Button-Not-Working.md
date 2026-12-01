# BUG-004: Remove Button Not Working on Products Page

**Bug ID:** BUG-004  
**Module:** Product Listing / Shopping Cart  
**Test Account:** problem_user  
**Severity:** Medium  
**Priority:** Medium  
**Status:** Open

## Steps to Reproduce
1. Open https://www.saucedemo.com/
2. Login using `problem_user` / `secret_sauce`.
3. Navigate to the Products page.
4. Click Add to cart for any product.
5. Click the Remove button for that product on the Products page.
6. Observe the cart.

## Expected Result
The product should be removed from the cart when the Remove button is clicked on the Products page. The cart count should also update.

## Actual Result
The Remove action on the Products page does not properly remove the product. However, removing the same product from the Cart page works.

## Evidence
Screenshot: `BUG-004-remove-button-not-working.png`

## Test Result
Fail

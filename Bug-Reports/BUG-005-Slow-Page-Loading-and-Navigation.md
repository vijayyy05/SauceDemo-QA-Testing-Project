# BUG-005: Slow Page Loading and Navigation

**Bug ID:** BUG-005  
**Module:** Performance / Navigation  
**Test Account:** performance_glitch_user  
**Severity:** Medium  
**Priority:** Medium  
**Status:** Open

### Steps to Reproduce
1. Open https://www.saucedemo.com/
2. Login using `performance_glitch_user` / `secret_sauce`.
3. Observe Products page loading time.
4. Open any product and click Back.
5. Add a product to the cart.
6. Open Cart and click Continue Shopping.

### Expected Result
Pages and actions should respond within a reasonable time without noticeable delays.

### Actual Result
- Products page took approximately 7 seconds to load after login.
- Returning from Product Details took approximately 6 seconds.
- Continue Shopping took approximately 6–7 seconds.
- Add to Cart occasionally took approximately 4 seconds.
- Similar delays were not observed with `standard_user`.

### Evidence
Screenshot attached showing the observed performance issue.

### Test Environment
**Application:** SauceDemo  
**Browser:** Google Chrome  
**Test Account:** performance_glitch_user

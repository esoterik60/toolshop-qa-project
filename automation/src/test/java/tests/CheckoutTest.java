package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;

public class CheckoutTest extends BaseTest {

    @Test(description = "TC-030 signed-in customer is recognised at checkout and the address form starts invalid")
    public void signedInCustomerSeesAlreadySignedInStep() {
        HomePage home = loginAsCustomer();
        home.openFirstProduct().addToCart();

        CheckoutPage checkout = new CartPage(driver).open(BASE_URL).proceedToSignIn();

        Assert.assertTrue(checkout.alreadySignedInMessage().contains("already logged in"),
                "Expected the 'already logged in' message for a signed-in customer");
        checkout.proceedToAddress();
        Assert.assertFalse(checkout.isAddressFormValid(),
                "Proceed button must stay disabled while required address fields are empty");
    }

    @Test(description = "TC-031 order reaches payment success with Cash on Delivery")
    public void cashOnDeliveryReachesPaymentSuccess() {
        HomePage home = loginAsCustomer();
        home.openFirstProduct().addToCart();

        CheckoutPage checkout = new CartPage(driver).open(BASE_URL)
                .proceedToSignIn()
                .proceedToAddress()
                .fillAddress("RS", "11000", "143", "Bulevar Kralja Aleksandra", "Belgrade", "Centralna Srbija")
                .waitUntilAddressFormValid()
                .proceedToPayment()
                .selectPaymentMethod("cash-on-delivery")
                .clickFinish();

        Assert.assertEquals(checkout.paymentResultMessage(), "Payment was successful",
                "Unexpected payment confirmation text");
    }
}

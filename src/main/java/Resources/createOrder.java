package Resources;


import functionality.checking;
import functionality.payment;
import functionality.upi;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping
@RestController
public class createOrder {

    private static final Logger log = LoggerFactory.getLogger(createOrder.class);
    private final checking check;

    public createOrder(checking check) {
        this.check = check;
    }

    @PostMapping("/create")
    public String createorder(@RequestParam String product)
    {
        boolean available = check.checkAvalaibality(product);
        if (available) {
            payment pay = new upi();
            if (((upi) pay).isSucess()) {
                log.info("Order successfully created");
                // decrease the item from the db
                check.decreaseQuantity(product);
                return "Order successfully created";
            }
            log.info("Payment failed; please pay again or wait for some time");
            return "Payment failed; please pay again or wait for some time";
        }

        log.info("Product is not available");
        return "Product is not available";
    }

    @PostMapping("/cancel")
    public void cancelorder(int orderID)
    {
        // check the order details from order table
        // cancel the order
        // increment the items count inside the db
        // return sucess of order cancel

    }

}

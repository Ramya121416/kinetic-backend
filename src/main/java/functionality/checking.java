package functionality;

import dataBase.WomensRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class checking {

    private final WomensRepository repository;

    public checking(WomensRepository repository) {
        this.repository = repository;
    }

    public  boolean checkAvalaibality(String product)
    {

        int value = repository.findByProductName(product)
                .map(main.java.dataBase.Womens::getQuantity)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + product));

          if(value >0) return true;
          return false;
    }

    public boolean checkorderDeatils(int orderId)
    {
//        int value = repository.findByProductId(orderId)
//                .map(main.java.dataBase.Womens::getId)
//                .orElseThrow(() -> new IllegalArgumentException("orderId not found: " + orderId));
//
//        if(value >0) return true;
        return false;
    }


    @Transactional
    public void decreaseQuantity(String productName) {
        main.java.dataBase.Womens product = repository.findByProductName(productName)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productName));

        if (product.getQuantity() <= 0) {
            throw new IllegalStateException("Out of stock");
        }
        product.setQuantity(product.getQuantity() - 1);
        repository.save(product);
    }
}

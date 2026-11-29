package dataBase;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WomensRepository extends JpaRepository<main.java.dataBase.Womens, Integer> {
    Optional<main.java.dataBase.Womens> findByProductName(String productName);
  //  Optional<main.java.dataBase.Womens> findByProductId(int Id);

}

package univ.ecommerce.catalogueservice.repository;


import univ.ecommerce.catalogueservice.domain.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {
}

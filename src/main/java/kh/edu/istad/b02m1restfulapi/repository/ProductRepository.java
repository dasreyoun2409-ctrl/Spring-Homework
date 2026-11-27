package kh.edu.istad.b02m1restfulapi.repository;


import kh.edu.istad.b02m1restfulapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository <Product, UUID> {
}

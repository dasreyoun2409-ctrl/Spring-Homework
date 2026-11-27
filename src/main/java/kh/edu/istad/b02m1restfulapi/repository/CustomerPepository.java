package kh.edu.istad.b02m1restfulapi.repository;

import kh.edu.istad.b02m1restfulapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerPepository extends JpaRepository <Product, Integer>{
}

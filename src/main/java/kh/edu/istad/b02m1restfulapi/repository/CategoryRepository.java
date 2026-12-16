package kh.edu.istad.b02m1restfulapi.repository;

import kh.edu.istad.b02m1restfulapi.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Integer> {
}

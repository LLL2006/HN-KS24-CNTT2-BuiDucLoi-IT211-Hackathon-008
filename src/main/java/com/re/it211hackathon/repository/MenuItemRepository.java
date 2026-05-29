package com.re.it211hackathon.repository;

import com.re.it211hackathon.model.entity.MenuItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MenuItemRepository extends JpaRepository<MenuItem,Long> {
    @Query("SELECT m FROM MenuItem m WHERE m.isDeleted = false AND " +
            "(:keyword IS NULL OR LOWER(m.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(m.category) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<MenuItem> findByKeyword(@Param("keyword") String keyword, Pageable pageable);

    @Query("SELECT m FROM MenuItem m WHERE m.id = :id AND m.isDeleted = false")
    java.util.Optional<MenuItem> findActiveById(@Param("id") Long id);
}

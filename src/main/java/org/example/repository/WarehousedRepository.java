package org.example.repository;

import com.example.demo.entity.Warehoused;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WarehousedRepository extends JpaRepository<Warehoused, Long> {
}


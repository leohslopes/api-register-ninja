package com.leonardo.apiregisterninja.repository;

import com.leonardo.apiregisterninja.entity.Ninja;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NinjaRepository extends JpaRepository<Ninja, Long> {
}

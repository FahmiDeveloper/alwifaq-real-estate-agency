package com.alwifaq.agency.repository;

import com.alwifaq.agency.domain.Amenity;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Amenity entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AmenityRepository extends JpaRepository<Amenity, Long> {}

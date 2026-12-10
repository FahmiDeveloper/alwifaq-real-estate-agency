package com.alwifaq.agency.repository;

import com.alwifaq.agency.domain.AgencyInfo;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AgencyInfo entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AgencyInfoRepository extends JpaRepository<AgencyInfo, Long> {}

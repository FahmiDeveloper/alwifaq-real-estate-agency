package com.alwifaq.agency.repository;

import com.alwifaq.agency.domain.Inquiry;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Inquiry entity.
 */
@Repository
public interface InquiryRepository extends JpaRepository<Inquiry, Long>, JpaSpecificationExecutor<Inquiry> {
    @Query("select inquiry from Inquiry inquiry where inquiry.enteredBy.login = ?#{authentication.name}")
    List<Inquiry> findByEnteredByIsCurrentUser();

    @Query("select inquiry from Inquiry inquiry where inquiry.processedBy.login = ?#{authentication.name}")
    List<Inquiry> findByProcessedByIsCurrentUser();

    default Optional<Inquiry> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Inquiry> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Inquiry> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select inquiry from Inquiry inquiry left join fetch inquiry.client left join fetch inquiry.property left join fetch inquiry.enteredBy left join fetch inquiry.processedBy",
        countQuery = "select count(inquiry) from Inquiry inquiry"
    )
    Page<Inquiry> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select inquiry from Inquiry inquiry left join fetch inquiry.client left join fetch inquiry.property left join fetch inquiry.enteredBy left join fetch inquiry.processedBy"
    )
    List<Inquiry> findAllWithToOneRelationships();

    @Query(
        "select inquiry from Inquiry inquiry left join fetch inquiry.client left join fetch inquiry.property left join fetch inquiry.enteredBy left join fetch inquiry.processedBy where inquiry.id =:id"
    )
    Optional<Inquiry> findOneWithToOneRelationships(@Param("id") Long id);
}

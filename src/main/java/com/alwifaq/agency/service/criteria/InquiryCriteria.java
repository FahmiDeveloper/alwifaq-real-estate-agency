package com.alwifaq.agency.service.criteria;

import com.alwifaq.agency.domain.enumeration.InquirySource;
import com.alwifaq.agency.domain.enumeration.InquiryStatus;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.alwifaq.agency.domain.Inquiry} entity. This class is used
 * in {@link com.alwifaq.agency.web.rest.InquiryResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /inquiries?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class InquiryCriteria implements Serializable, Criteria {

    /**
     * Class for filtering InquirySource
     */
    public static class InquirySourceFilter extends Filter<InquirySource> {

        public InquirySourceFilter() {}

        public InquirySourceFilter(InquirySourceFilter filter) {
            super(filter);
        }

        @Override
        public InquirySourceFilter copy() {
            return new InquirySourceFilter(this);
        }
    }

    /**
     * Class for filtering InquiryStatus
     */
    public static class InquiryStatusFilter extends Filter<InquiryStatus> {

        public InquiryStatusFilter() {}

        public InquiryStatusFilter(InquiryStatusFilter filter) {
            super(filter);
        }

        @Override
        public InquiryStatusFilter copy() {
            return new InquiryStatusFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private InquirySourceFilter source;

    private InquiryStatusFilter status;

    private InstantFilter createdAt;

    private LongFilter clientId;

    private LongFilter propertyId;

    private LongFilter enteredById;

    private LongFilter processedById;

    private Boolean distinct;

    public InquiryCriteria() {}

    public InquiryCriteria(InquiryCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.source = other.optionalSource().map(InquirySourceFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(InquiryStatusFilter::copy).orElse(null);
        this.createdAt = other.optionalCreatedAt().map(InstantFilter::copy).orElse(null);
        this.clientId = other.optionalClientId().map(LongFilter::copy).orElse(null);
        this.propertyId = other.optionalPropertyId().map(LongFilter::copy).orElse(null);
        this.enteredById = other.optionalEnteredById().map(LongFilter::copy).orElse(null);
        this.processedById = other.optionalProcessedById().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public InquiryCriteria copy() {
        return new InquiryCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public InquirySourceFilter getSource() {
        return source;
    }

    public Optional<InquirySourceFilter> optionalSource() {
        return Optional.ofNullable(source);
    }

    public InquirySourceFilter source() {
        if (source == null) {
            setSource(new InquirySourceFilter());
        }
        return source;
    }

    public void setSource(InquirySourceFilter source) {
        this.source = source;
    }

    public InquiryStatusFilter getStatus() {
        return status;
    }

    public Optional<InquiryStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public InquiryStatusFilter status() {
        if (status == null) {
            setStatus(new InquiryStatusFilter());
        }
        return status;
    }

    public void setStatus(InquiryStatusFilter status) {
        this.status = status;
    }

    public InstantFilter getCreatedAt() {
        return createdAt;
    }

    public Optional<InstantFilter> optionalCreatedAt() {
        return Optional.ofNullable(createdAt);
    }

    public InstantFilter createdAt() {
        if (createdAt == null) {
            setCreatedAt(new InstantFilter());
        }
        return createdAt;
    }

    public void setCreatedAt(InstantFilter createdAt) {
        this.createdAt = createdAt;
    }

    public LongFilter getClientId() {
        return clientId;
    }

    public Optional<LongFilter> optionalClientId() {
        return Optional.ofNullable(clientId);
    }

    public LongFilter clientId() {
        if (clientId == null) {
            setClientId(new LongFilter());
        }
        return clientId;
    }

    public void setClientId(LongFilter clientId) {
        this.clientId = clientId;
    }

    public LongFilter getPropertyId() {
        return propertyId;
    }

    public Optional<LongFilter> optionalPropertyId() {
        return Optional.ofNullable(propertyId);
    }

    public LongFilter propertyId() {
        if (propertyId == null) {
            setPropertyId(new LongFilter());
        }
        return propertyId;
    }

    public void setPropertyId(LongFilter propertyId) {
        this.propertyId = propertyId;
    }

    public LongFilter getEnteredById() {
        return enteredById;
    }

    public Optional<LongFilter> optionalEnteredById() {
        return Optional.ofNullable(enteredById);
    }

    public LongFilter enteredById() {
        if (enteredById == null) {
            setEnteredById(new LongFilter());
        }
        return enteredById;
    }

    public void setEnteredById(LongFilter enteredById) {
        this.enteredById = enteredById;
    }

    public LongFilter getProcessedById() {
        return processedById;
    }

    public Optional<LongFilter> optionalProcessedById() {
        return Optional.ofNullable(processedById);
    }

    public LongFilter processedById() {
        if (processedById == null) {
            setProcessedById(new LongFilter());
        }
        return processedById;
    }

    public void setProcessedById(LongFilter processedById) {
        this.processedById = processedById;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final InquiryCriteria that = (InquiryCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(source, that.source) &&
            Objects.equals(status, that.status) &&
            Objects.equals(createdAt, that.createdAt) &&
            Objects.equals(clientId, that.clientId) &&
            Objects.equals(propertyId, that.propertyId) &&
            Objects.equals(enteredById, that.enteredById) &&
            Objects.equals(processedById, that.processedById) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, source, status, createdAt, clientId, propertyId, enteredById, processedById, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "InquiryCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalSource().map(f -> "source=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalCreatedAt().map(f -> "createdAt=" + f + ", ").orElse("") +
            optionalClientId().map(f -> "clientId=" + f + ", ").orElse("") +
            optionalPropertyId().map(f -> "propertyId=" + f + ", ").orElse("") +
            optionalEnteredById().map(f -> "enteredById=" + f + ", ").orElse("") +
            optionalProcessedById().map(f -> "processedById=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}

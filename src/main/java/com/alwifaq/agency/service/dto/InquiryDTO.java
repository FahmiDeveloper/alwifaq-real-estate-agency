package com.alwifaq.agency.service.dto;

import com.alwifaq.agency.domain.enumeration.InquirySource;
import com.alwifaq.agency.domain.enumeration.InquiryStatus;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.alwifaq.agency.domain.Inquiry} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class InquiryDTO implements Serializable {

    private Long id;

    @Lob
    private String message;

    @NotNull
    private InquirySource source;

    @NotNull
    private InquiryStatus status;

    @Lob
    private String privateNote;

    @NotNull
    private Instant createdAt;

    @NotNull
    private ClientDTO client;

    private PropertyDTO property;

    private UserDTO enteredBy;

    private UserDTO processedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public InquirySource getSource() {
        return source;
    }

    public void setSource(InquirySource source) {
        this.source = source;
    }

    public InquiryStatus getStatus() {
        return status;
    }

    public void setStatus(InquiryStatus status) {
        this.status = status;
    }

    public String getPrivateNote() {
        return privateNote;
    }

    public void setPrivateNote(String privateNote) {
        this.privateNote = privateNote;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public ClientDTO getClient() {
        return client;
    }

    public void setClient(ClientDTO client) {
        this.client = client;
    }

    public PropertyDTO getProperty() {
        return property;
    }

    public void setProperty(PropertyDTO property) {
        this.property = property;
    }

    public UserDTO getEnteredBy() {
        return enteredBy;
    }

    public void setEnteredBy(UserDTO enteredBy) {
        this.enteredBy = enteredBy;
    }

    public UserDTO getProcessedBy() {
        return processedBy;
    }

    public void setProcessedBy(UserDTO processedBy) {
        this.processedBy = processedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InquiryDTO)) {
            return false;
        }

        InquiryDTO inquiryDTO = (InquiryDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, inquiryDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "InquiryDTO{" +
            "id=" + getId() +
            ", message='" + getMessage() + "'" +
            ", source='" + getSource() + "'" +
            ", status='" + getStatus() + "'" +
            ", privateNote='" + getPrivateNote() + "'" +
            ", createdAt='" + getCreatedAt() + "'" +
            ", client=" + getClient() +
            ", property=" + getProperty() +
            ", enteredBy=" + getEnteredBy() +
            ", processedBy=" + getProcessedBy() +
            "}";
    }
}

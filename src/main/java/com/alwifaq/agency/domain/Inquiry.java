package com.alwifaq.agency.domain;

import com.alwifaq.agency.domain.enumeration.InquirySource;
import com.alwifaq.agency.domain.enumeration.InquiryStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Inquiry.
 */
@Entity
@Table(name = "inquiry")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Inquiry implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Lob
    @Column(name = "message")
    private String message;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "source", nullable = false)
    private InquirySource source;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private InquiryStatus status;

    @Lob
    @Column(name = "private_note")
    private String privateNote;

    @NotNull
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @ManyToOne(optional = false)
    @NotNull
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "city", "district", "createdBy", "amenities" }, allowSetters = true)
    private Property property;

    @ManyToOne(fetch = FetchType.LAZY)
    private User enteredBy;

    @ManyToOne(fetch = FetchType.LAZY)
    private User processedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Inquiry id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return this.message;
    }

    public Inquiry message(String message) {
        this.setMessage(message);
        return this;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public InquirySource getSource() {
        return this.source;
    }

    public Inquiry source(InquirySource source) {
        this.setSource(source);
        return this;
    }

    public void setSource(InquirySource source) {
        this.source = source;
    }

    public InquiryStatus getStatus() {
        return this.status;
    }

    public Inquiry status(InquiryStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(InquiryStatus status) {
        this.status = status;
    }

    public String getPrivateNote() {
        return this.privateNote;
    }

    public Inquiry privateNote(String privateNote) {
        this.setPrivateNote(privateNote);
        return this;
    }

    public void setPrivateNote(String privateNote) {
        this.privateNote = privateNote;
    }

    public Instant getCreatedAt() {
        return this.createdAt;
    }

    public Inquiry createdAt(Instant createdAt) {
        this.setCreatedAt(createdAt);
        return this;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Client getClient() {
        return this.client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Inquiry client(Client client) {
        this.setClient(client);
        return this;
    }

    public Property getProperty() {
        return this.property;
    }

    public void setProperty(Property property) {
        this.property = property;
    }

    public Inquiry property(Property property) {
        this.setProperty(property);
        return this;
    }

    public User getEnteredBy() {
        return this.enteredBy;
    }

    public void setEnteredBy(User user) {
        this.enteredBy = user;
    }

    public Inquiry enteredBy(User user) {
        this.setEnteredBy(user);
        return this;
    }

    public User getProcessedBy() {
        return this.processedBy;
    }

    public void setProcessedBy(User user) {
        this.processedBy = user;
    }

    public Inquiry processedBy(User user) {
        this.setProcessedBy(user);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Inquiry)) {
            return false;
        }
        return getId() != null && getId().equals(((Inquiry) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Inquiry{" +
            "id=" + getId() +
            ", message='" + getMessage() + "'" +
            ", source='" + getSource() + "'" +
            ", status='" + getStatus() + "'" +
            ", privateNote='" + getPrivateNote() + "'" +
            ", createdAt='" + getCreatedAt() + "'" +
            "}";
    }
}

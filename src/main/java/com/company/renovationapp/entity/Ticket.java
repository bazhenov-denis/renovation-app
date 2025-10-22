package com.company.renovationapp.entity;

import io.jmix.core.FileRef;
import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;

@JmixEntity
@Table(name = "TICKET", indexes = {
    @Index(name = "IDX_TICKET_REPORTER", columnList = "REPORTER_ID"),
    @Index(name = "IDX_TICKET_ASSIGNEE", columnList = "ASSIGNEE_ID")
})
@Entity
public class Ticket {
  @JmixGeneratedValue
  @Column(name = "ID", nullable = false)
  @Id
  private UUID id;

  @Lob
  @Column(name = "PHOTO")
  private FileRef photo;

  @NotNull
  @Column(name = "TYPE_")
  private String type;

  @NotNull
  @Column(name = "STATUS", nullable = false)
  private String status;

  @NotNull
  @InstanceName
  @Column(name = "DESCRIPTION", nullable = false, length = 1000)
  private String description;

  @Column(name = "CONTACT_NAME")
  private String contactName;

  @Column(name = "CONTACT_PHONE")
  private String contactPhone;

  @NotNull
  @Column(name = "CREATED_AT", nullable = false)
  private LocalDateTime createdAt;

  @JoinColumn(name = "REPORTER_ID", nullable = false)
  @NotNull
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  private User reporter;

  @Column(name = "APARTMENT")
  private String apartment;

  @JoinColumn(name = "ASSIGNEE_ID")
  @ManyToOne(fetch = FetchType.LAZY)
  private User assignee;

  public FileRef getPhoto() {
    return photo;
  }

  public void setPhoto(FileRef photo) {
    this.photo = photo;
  }

  public User getAssignee() {
    return assignee;
  }

  public void setAssignee(User assignee) {
    this.assignee = assignee;
  }

  public User getReporter() {
    return reporter;
  }

  public void setReporter(User reporter) {
    this.reporter = reporter;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public String getContactPhone() {
    return contactPhone;
  }

  public void setContactPhone(String contactPhone) {
    this.contactPhone = contactPhone;
  }

  public String getContactName() {
    return contactName;
  }

  public void setContactName(String contactName) {
    this.contactName = contactName;
  }

  public String getApartment() {
    return apartment;
  }

  public void setApartment(String apartment) {
    this.apartment = apartment;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public TicketStatus getStatus() {
    return status == null ? null : TicketStatus.fromId(status);
  }

  public void setStatus(TicketStatus status) {
    this.status = status == null ? null : status.getId();
  }

  public TicketType getType() {
    return type == null ? null : TicketType.fromId(type);
  }

  public void setType(TicketType type) {
    this.type = type == null ? null : type.getId();
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

}
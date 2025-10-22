package com.company.renovationapp.entity;

import io.jmix.core.FileRef;
import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;

@JmixEntity
@Table(name = "TICKET_ATTACHMENT", indexes = {
    @Index(name = "IDX_TICKET_ATTACHMENT_TICKET", columnList = "TICKET_ID"),
    @Index(name = "IDX_TICKET_ATTACHMENT_UPLOADED_BY", columnList = "UPLOADED_BY_ID")
})
@Entity
public class TicketAttachment {
  @JmixGeneratedValue
  @Column(name = "ID", nullable = false)
  @Id
  private UUID id;

  @JoinColumn(name = "TICKET_ID", nullable = false)
  @NotNull
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  private Ticket ticket;

  @Column(name = "FILE_", nullable = false, length = 1024)
  @NotNull
  private FileRef file;

  @Column(name = "CREATED_AT", nullable = false)
  @NotNull
  private LocalDateTime createdAt;

  @JoinColumn(name = "UPLOADED_BY_ID")
  @ManyToOne(fetch = FetchType.LAZY)
  private User uploadedBy;

  public User getUploadedBy() {
    return uploadedBy;
  }

  public void setUploadedBy(User uploadedBy) {
    this.uploadedBy = uploadedBy;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public FileRef getFile() {
    return file;
  }

  public void setFile(FileRef file) {
    this.file = file;
  }

  public Ticket getTicket() {
    return ticket;
  }

  public void setTicket(Ticket ticket) {
    this.ticket = ticket;
  }

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

}
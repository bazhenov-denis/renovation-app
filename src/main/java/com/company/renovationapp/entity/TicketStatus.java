package com.company.renovationapp.entity;

import io.jmix.core.metamodel.datatype.EnumClass;

import org.springframework.lang.Nullable;


public enum TicketStatus implements EnumClass<String> {

  NEW("A"),
    IN_PROGRESS("B"),
    DONE("C"),
    CANCELED("D");

  private final String id;

  TicketStatus(String id) {
    this.id = id;
  }

  public String getId() {
    return id;
  }

  @Nullable
  public static TicketStatus fromId(String id) {
    for (TicketStatus at : TicketStatus.values()) {
      if (at.getId().equals(id)) {
        return at;
      }
    }
    return null;
  }
}
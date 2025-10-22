package com.company.renovationapp.entity;

import io.jmix.core.metamodel.datatype.EnumClass;

import org.springframework.lang.Nullable;


public enum TicketType implements EnumClass<String> {

  LEAK("A"),
    ENTRANCE_LIGHT("B"),
    BULK_WASTE("C");

  private final String id;

  TicketType(String id) {
    this.id = id;
  }

  public String getId() {
    return id;
  }

  @Nullable
  public static TicketType fromId(String id) {
    for (TicketType at : TicketType.values()) {
      if (at.getId().equals(id)) {
        return at;
      }
    }
    return null;
  }
}
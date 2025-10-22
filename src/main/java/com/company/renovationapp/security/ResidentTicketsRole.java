package com.company.renovationapp.security;

import com.company.renovationapp.entity.Ticket;
import io.jmix.security.role.annotation.JpqlRowLevelPolicy;
import io.jmix.security.role.annotation.RowLevelRole;

@RowLevelRole(name = "Resident Tickets", code = ResidentTicketsRole.CODE)
public interface ResidentTicketsRole {
  String CODE = "resident-tickets";

  @JpqlRowLevelPolicy(entityClass = Ticket.class, where = "{E}.reporter.id = :current_user_id")
  void ticket();
}
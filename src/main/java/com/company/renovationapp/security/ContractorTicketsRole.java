package com.company.renovationapp.security;

import com.company.renovationapp.entity.Ticket;
import io.jmix.security.role.annotation.JpqlRowLevelPolicy;
import io.jmix.security.role.annotation.RowLevelRole;

@RowLevelRole(name = "Contractor Tickets", code = ContractorTicketsRole.CODE)
public interface ContractorTicketsRole {
  String CODE = "contractor-tickets";

  @JpqlRowLevelPolicy(entityClass = Ticket.class, where = "{E}.assignee.id = :current_user_id")
  void ticket();
}
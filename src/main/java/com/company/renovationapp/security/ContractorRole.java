package com.company.renovationapp.security;

import com.company.renovationapp.entity.AppNotification;
import com.company.renovationapp.entity.Ticket;
import com.company.renovationapp.entity.TicketAttachment;
import com.company.renovationapp.entity.User;
import io.jmix.security.model.EntityAttributePolicyAction;
import io.jmix.security.model.EntityPolicyAction;
import io.jmix.security.role.annotation.EntityAttributePolicy;
import io.jmix.security.role.annotation.EntityPolicy;
import io.jmix.security.role.annotation.ResourceRole;
import io.jmix.securityflowui.role.annotation.MenuPolicy;
import io.jmix.securityflowui.role.annotation.ViewPolicy;

@ResourceRole(name = "Contractor Role", code = ContractorRole.CODE)
public interface ContractorRole {
  String CODE = "contractor-role";

  @EntityAttributePolicy(entityClass = Ticket.class, attributes = {"status", "description"}, action = EntityAttributePolicyAction.MODIFY)
  @EntityAttributePolicy(entityClass = Ticket.class, attributes = {"id", "type", "contactName", "contactPhone", "createdAt", "reporter", "apartment", "assignee", "photo"}, action = EntityAttributePolicyAction.VIEW)
  @EntityPolicy(entityClass = Ticket.class, actions = {EntityPolicyAction.READ, EntityPolicyAction.UPDATE})
  void ticket();

  @MenuPolicy(menuIds = {"Ticket.list", "ContractorMyTicketsView", "AppNotification.list"})
  @ViewPolicy(viewIds = {"Ticket.detail", "Ticket.list", "ContractorMyTicketsView", "AppNotification.list"})
  void screens();

  @EntityAttributePolicy(entityClass = User.class, attributes = {"firstName", "lastName"}, action = EntityAttributePolicyAction.VIEW)
  @EntityPolicy(entityClass = User.class, actions = EntityPolicyAction.READ)
  void user();

  @EntityAttributePolicy(entityClass = AppNotification.class, attributes = "*", action = EntityAttributePolicyAction.VIEW)
  @EntityPolicy(entityClass = AppNotification.class, actions = {EntityPolicyAction.UPDATE, EntityPolicyAction.READ})
  void appNotification();

  @EntityAttributePolicy(entityClass = TicketAttachment.class, attributes = "*", action = EntityAttributePolicyAction.VIEW)
  @EntityPolicy(entityClass = TicketAttachment.class, actions = EntityPolicyAction.READ)
  void ticketAttachment();
}
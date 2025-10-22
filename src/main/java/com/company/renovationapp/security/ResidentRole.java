package com.company.renovationapp.security;

import com.company.renovationapp.entity.Ticket;
import com.company.renovationapp.entity.TicketAttachment;
import io.jmix.security.model.EntityAttributePolicyAction;
import io.jmix.security.model.EntityPolicyAction;
import io.jmix.security.role.annotation.EntityAttributePolicy;
import io.jmix.security.role.annotation.EntityPolicy;
import io.jmix.security.role.annotation.ResourceRole;
import io.jmix.securityflowui.role.annotation.MenuPolicy;
import io.jmix.securityflowui.role.annotation.ViewPolicy;

@ResourceRole(name = "Resident Role", code = ResidentRole.CODE)
public interface ResidentRole {
  String CODE = "resident-role";

  @EntityAttributePolicy(entityClass = Ticket.class, attributes = {"description", "contactName", "contactPhone", "apartment", "type", "photo"}, action = EntityAttributePolicyAction.MODIFY)
  @EntityPolicy(entityClass = Ticket.class, actions = {EntityPolicyAction.READ, EntityPolicyAction.CREATE, EntityPolicyAction.UPDATE})
  void ticket();

  @MenuPolicy(menuIds = "Ticket.list")
  @ViewPolicy(viewIds = {"Ticket.detail", "Ticket.list"})
  void screens();

  @EntityAttributePolicy(entityClass = TicketAttachment.class, attributes = "*", action = EntityAttributePolicyAction.MODIFY)
  @EntityPolicy(entityClass = TicketAttachment.class, actions = {EntityPolicyAction.READ, EntityPolicyAction.CREATE, EntityPolicyAction.UPDATE})
  void ticketAttachment();
}
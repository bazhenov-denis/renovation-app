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

@ResourceRole(name = "Dispatcher Role", code = DispatcherRole.CODE)
public interface DispatcherRole {
  String CODE = "dispatcher-role";

  @EntityAttributePolicy(entityClass = Ticket.class, attributes = "*", action = EntityAttributePolicyAction.MODIFY)
  @EntityPolicy(entityClass = Ticket.class, actions = {EntityPolicyAction.READ, EntityPolicyAction.UPDATE, EntityPolicyAction.CREATE})
  void ticket();

  @MenuPolicy(menuIds = {"Ticket.list", "User.list", "DispatcherBoardView"})
  @ViewPolicy(viewIds = {"Ticket.list", "Ticket.detail", "User.list", "User.detail", "DispatcherBoardView"})
  void screens();

  @EntityAttributePolicy(entityClass = User.class, attributes = "*", action = EntityAttributePolicyAction.VIEW)
  @EntityPolicy(entityClass = User.class, actions = EntityPolicyAction.READ)
  void user();

  @EntityAttributePolicy(entityClass = AppNotification.class, attributes = "*", action = EntityAttributePolicyAction.MODIFY)
  @EntityPolicy(entityClass = AppNotification.class, actions = EntityPolicyAction.CREATE)
  void appNotification();

  @EntityPolicy(entityClass = TicketAttachment.class, actions = EntityPolicyAction.READ)
  @EntityAttributePolicy(entityClass = TicketAttachment.class, attributes = "*", action = EntityAttributePolicyAction.VIEW)
  void ticketAttachment();
}
package com.company.renovationapp.view.contractormytickets;


import com.company.renovationapp.entity.Ticket;
import com.company.renovationapp.entity.TicketStatus;
import com.company.renovationapp.entity.User;
import com.company.renovationapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.core.security.CurrentAuthentication;
import io.jmix.flowui.model.CollectionLoader;
import io.jmix.flowui.view.StandardView;
import io.jmix.flowui.view.Subscribe;
import io.jmix.flowui.view.ViewComponent;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

@Route(value = "contractor-my-tickets-view", layout = MainView.class)
@ViewController(id = "ContractorMyTicketsView")
@ViewDescriptor(path = "contractor-my-tickets-view.xml")
public class ContractorMyTicketsView extends StandardView {
  @ViewComponent
  private CollectionLoader<Ticket> ticketsDl;

  @Autowired
  private CurrentAuthentication currentAuthentication;


  @Subscribe
  public void onBeforeShow(BeforeShowEvent event) {
    ticketsDl.setParameter("me", (User) currentAuthentication.getUser());
    ticketsDl.setParameter("statuses", List.of(TicketStatus.NEW, TicketStatus.IN_PROGRESS));
    ticketsDl.load();
  }
}
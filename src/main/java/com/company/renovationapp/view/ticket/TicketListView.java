package com.company.renovationapp.view.ticket;

import com.company.renovationapp.entity.Ticket;
import com.company.renovationapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.DialogMode;
import io.jmix.flowui.view.LookupComponent;
import io.jmix.flowui.view.StandardListView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;


@Route(value = "tickets", layout = MainView.class)
@ViewController(id = "Ticket.list")
@ViewDescriptor(path = "ticket-list-view.xml")
@LookupComponent("ticketsDataGrid")
@DialogMode(width = "64em")
public class TicketListView extends StandardListView<Ticket> {
}
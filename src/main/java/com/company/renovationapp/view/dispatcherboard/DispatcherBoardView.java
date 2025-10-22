package com.company.renovationapp.view.dispatcherboard;


import com.company.renovationapp.entity.Ticket;
import com.company.renovationapp.entity.TicketStatus;
import com.company.renovationapp.entity.User;
import com.company.renovationapp.view.main.MainView;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.Route;
import io.jmix.core.DataManager;
import io.jmix.core.Messages;
import io.jmix.core.security.UserRepository;
import io.jmix.flowui.Notifications;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.model.CollectionLoader;
import io.jmix.flowui.model.InstanceContainer;
import io.jmix.flowui.view.StandardView;
import io.jmix.flowui.view.Subscribe;
import io.jmix.flowui.view.ViewComponent;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;

@Route(value = "dispatcher-board-view", layout = MainView.class)
@ViewController(id = "DispatcherBoardView")
@ViewDescriptor(path = "dispatcher-board-view.xml")
public class DispatcherBoardView extends StandardView {

  @ViewComponent
  private CollectionLoader<Ticket> ticketsDl;

  @ViewComponent
  private DataGrid<Ticket> ticketsGrid;

  @ViewComponent
  private Button assignPlumberBtn;
  @ViewComponent
  private Button assignElectricBtn;
  @ViewComponent
  private Button assignCleanerBtn;
  @ViewComponent
  private Button refreshBtn;

  @Autowired
  private com.company.renovationapp.service.NotificationService notificationService;

  @ViewComponent
  private Button presetTodayBtn;
  @ViewComponent
  private Button preset7dBtn;
  @ViewComponent
  private Button presetAllBtn;

  @Autowired
  private UserRepository userRepository;
  @Autowired
  private DataManager dataManager;
  @Autowired
  private Notifications notifications;

  @Subscribe
  public void onInit(InitEvent event) {
    // задаём параметр статуса вместо <parameter/> в XML
    ticketsDl.setParameter("status", TicketStatus.NEW);
    ticketsDl.setParameter("fromDate", null);
    ticketsDl.load();

    assignPlumberBtn.addClickListener(e -> assignTo("plumber1"));
    assignElectricBtn.addClickListener(e -> assignTo("electric1"));
    assignCleanerBtn.addClickListener(e -> assignTo("cleaner1"));
    refreshBtn.addClickListener(e -> ticketsDl.load());

    // пресеты
    presetTodayBtn.addClickListener(e -> {
      ticketsDl.setParameter("fromDate", LocalDate.now().atStartOfDay());
      ticketsDl.load();
    });
    preset7dBtn.addClickListener(e -> {
      ticketsDl.setParameter("fromDate", LocalDateTime.now().minusDays(7));
      ticketsDl.load();
    });
    presetAllBtn.addClickListener(e -> {
      ticketsDl.setParameter("fromDate", null);
      ticketsDl.load();
    });
  }

  private void assignTo(String username) {
    Ticket t = ticketsGrid.getSingleSelectedItem();
    if (t == null) {
      notifications.create("Выберите заявку в таблице")
          .withType(Notifications.Type.WARNING)
          .show();
      return;
    }

    User contractor = loadUserByUsername(username).orElse(null);
    if (contractor == null) {
      notifications.create("Пользователь не найден: " + username)
          .withType(Notifications.Type.ERROR)
          .show();
      return;
    }
    t.setAssignee(contractor);
    t.setStatus(TicketStatus.IN_PROGRESS);
    dataManager.save(t);

    ticketsDl.load();
    notificationService.notify(contractor,
        "Вам назначена заявка: " + t.getType() + " — " + t.getDescription());

    notifications.create("Назначено: " + username)
        .withType(Notifications.Type.SUCCESS)
        .show();
    ticketsDl.load();
  }

  private Optional<User> loadUserByUsername(String username) {
    return dataManager.load(User.class)
        .query("select u from User u where u.username = :un")
        .parameter("un", username)
        .optional();
  }

}
package com.company.renovationapp.view.appnotification;

import com.company.renovationapp.entity.User;
import com.company.renovationapp.entity.AppNotification;
import com.company.renovationapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.core.DataManager;
import io.jmix.core.security.CurrentAuthentication;
import io.jmix.flowui.Notifications;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.kit.action.ActionPerformedEvent;
import io.jmix.flowui.model.CollectionLoader;
import io.jmix.flowui.view.DialogMode;
import io.jmix.flowui.view.LookupComponent;
import io.jmix.flowui.view.StandardListView;
import io.jmix.flowui.view.Subscribe;
import io.jmix.flowui.view.ViewComponent;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;
import org.springframework.beans.factory.annotation.Autowired;


@Route(value = "app-notifications", layout = MainView.class)
@ViewController(id = "AppNotification.list")
@ViewDescriptor(path = "app-notification-list-view.xml")
@LookupComponent("appNotificationsDataGrid")
@DialogMode(width = "64em")
public class AppNotificationListView extends StandardListView<AppNotification> {

  @ViewComponent
  private CollectionLoader<AppNotification> appNotificationsDl;

  @ViewComponent
  private DataGrid<AppNotification> appNotificationsDataGrid;

  @Autowired
  private CurrentAuthentication currentAuthentication;

  @Autowired
  private DataManager dataManager;

  @Autowired
  private Notifications notifications;

  @Subscribe
  public void onInit(InitEvent event) {
    appNotificationsDl.setParameter("recipient", (User) currentAuthentication.getUser());
    appNotificationsDl.load();
  }

  @Subscribe("appNotificationsDataGrid.markRead")
  public void onMarkRead(ActionPerformedEvent event) {
    AppNotification n = appNotificationsDataGrid.getSingleSelectedItem();
    if (n == null) {
      notifications.create("Выберите уведомление")
          .withType(Notifications.Type.WARNING)
          .show();
      return;
    }
    n.setRead(true);
    dataManager.save(n);
    appNotificationsDl.load();
    notifications.create("Отмечено прочитанным")
        .withType(Notifications.Type.SUCCESS)
        .show();
  }
}
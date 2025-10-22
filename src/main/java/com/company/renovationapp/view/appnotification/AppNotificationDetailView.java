package com.company.renovationapp.view.appnotification;

import com.company.renovationapp.entity.AppNotification;
import com.company.renovationapp.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "app-notifications/:id", layout = MainView.class)
@ViewController(id = "AppNotification.detail")
@ViewDescriptor(path = "app-notification-detail-view.xml")
@EditedEntityContainer("appNotificationDc")
public class AppNotificationDetailView extends StandardDetailView<AppNotification> {
}
package com.company.renovationapp.service;

import com.company.renovationapp.entity.AppNotification;
import com.company.renovationapp.entity.User;
import io.jmix.core.DataManager;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class NotificationService {

  private final DataManager dataManager;

  public NotificationService(DataManager dataManager) {
    this.dataManager = dataManager;
  }

  public void notify(User recipient, String text) {
    AppNotification n = dataManager.create(AppNotification.class);
    n.setRecipient(recipient);
    n.setText(text);
    n.setCreatedAt(LocalDateTime.now());
    n.setRead(false);
    dataManager.save(n);
  }
}

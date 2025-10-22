package com.company.renovationapp.view.ticket;

import com.company.renovationapp.entity.Ticket;
import com.company.renovationapp.entity.TicketAttachment;
import com.company.renovationapp.entity.TicketStatus;
import com.company.renovationapp.entity.User;
import com.company.renovationapp.view.main.MainView;
import com.vaadin.flow.component.AbstractField;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.StreamResource;
import io.jmix.core.FileRef;
import io.jmix.core.FileStorage;
import io.jmix.core.FileStorageLocator;
import io.jmix.core.security.CurrentAuthentication;
import io.jmix.flowui.Notifications;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.component.upload.FileStorageUploadField;
import io.jmix.flowui.component.valuepicker.EntityPicker;
import io.jmix.flowui.download.Downloader;
import io.jmix.flowui.kit.action.ActionPerformedEvent;
import io.jmix.flowui.model.CollectionContainer;
import io.jmix.flowui.model.CollectionLoader;
import io.jmix.flowui.model.DataContext;
import io.jmix.flowui.model.InstanceContainer;
import io.jmix.flowui.view.EditedEntityContainer;
import io.jmix.flowui.view.StandardDetailView;
import io.jmix.flowui.view.Subscribe;
import io.jmix.flowui.view.Target;
import io.jmix.flowui.view.ViewComponent;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;


import java.time.LocalDateTime;

@Route(value = "tickets/:id", layout = MainView.class)
@ViewController(id = "Ticket.detail")
@ViewDescriptor(path = "ticket-detail-view.xml")
@EditedEntityContainer("ticketDc")
public class TicketDetailView extends StandardDetailView<Ticket> {

  @Autowired private Downloader downloader;
  @Autowired private Notifications notifications;
  @Autowired private FileStorageLocator fileStorageLocator;
  @Autowired private CurrentAuthentication currentAuthentication;


  @ViewComponent private EntityPicker<User> assigneeField;
  @ViewComponent private Button toInProgressBtn;
  @ViewComponent private Button toDoneBtn;
  @ViewComponent private Button toCanceledBtn;
  @ViewComponent private InstanceContainer<Ticket> ticketDc;
  @ViewComponent private DataContext dataContext;
  @ViewComponent private FileStorageUploadField attachmentsUpload;
  @ViewComponent private CollectionContainer<TicketAttachment> attachmentsDc;
  @ViewComponent private CollectionLoader<TicketAttachment> attachmentsDl;
  @ViewComponent private DataGrid<TicketAttachment> attachmentsGrid;

  @Subscribe
  public void onInitEntity(InitEntityEvent<Ticket> event) {
    User me = (User) currentAuthentication.getUser();
    Ticket t = event.getEntity();
    t.setReporter(me);
    t.setCreatedAt(LocalDateTime.now());
    t.setStatus(TicketStatus.NEW); // важно, чтобы не было "may not be null"
  }

  @Subscribe("attachmentsUpload")
  public void onAttachmentsUploadValueChange(
      AbstractField.ComponentValueChangeEvent<FileStorageUploadField, FileRef> e) {

    FileRef ref = e.getValue();
    if (ref == null) return; // очистка поля — выходим

    TicketAttachment att = dataContext.create(TicketAttachment.class);
    att.setTicket(getEditedEntity());
    att.setFile(ref);
    att.setCreatedAt(LocalDateTime.now());
    att.setUploadedBy((User) currentAuthentication.getUser());

    // показать сразу в гриде
    attachmentsDc.getMutableItems().add(att);

    // дать выбрать следующий файл
    attachmentsUpload.setValue(null);
  }

  @Subscribe
  public void onInit(InitEvent event) {
    toInProgressBtn.addClickListener(e -> setStatusAndMarkDirty(TicketStatus.IN_PROGRESS));
    toDoneBtn.addClickListener(e -> setStatusAndMarkDirty(TicketStatus.DONE));
    toCanceledBtn.addClickListener(e -> setStatusAndMarkDirty(TicketStatus.CANCELED));

  }


  private void setStatusAndMarkDirty(TicketStatus status) {
    Ticket t = ticketDc.getItem();
    t.setStatus(status);
    dataContext.setModified(t, true);
  }

  private boolean hasRoleCode(String roleCode) {
    return currentAuthentication.getAuthentication().getAuthorities().stream()
        .map(GrantedAuthority::getAuthority)
        .anyMatch(a -> a != null && a.endsWith(roleCode)); // напр., "...:resident-role"
  }

  @Subscribe
  public void onReady(ReadyEvent event) throws InterruptedException {
    currentAuthentication.getAuthentication().getAuthorities()
        .forEach(a -> System.out.println("AUTH: " + a.getAuthority()));

    boolean isDispatcher = hasRoleCode("dispatcher-role");
    boolean isContractor = hasRoleCode("contractor-role");
    boolean isResident = hasRoleCode("resident-role");

    boolean showStatusButtons = isDispatcher || isContractor;

    toInProgressBtn.setVisible(showStatusButtons);
    toDoneBtn.setVisible(showStatusButtons);
    toCanceledBtn.setVisible(showStatusButtons);

    toInProgressBtn.setEnabled(showStatusButtons);
    toDoneBtn.setEnabled(showStatusButtons);
    toCanceledBtn.setEnabled(showStatusButtons);

    if (assigneeField != null) {
      assigneeField.setReadOnly(!isDispatcher);
    }
    attachmentsDl.setParameter("ticket", getEditedEntity());
    attachmentsDl.load();
  }

/*  @Subscribe(id = "ticketDc", target = Target.DATA_CONTAINER)
  public void onItemPropertyChange(InstanceContainer.ItemPropertyChangeEvent<Ticket> e) {
    if ("photo".equals(e.getProperty())) {
      updatePreviewWith((FileRef) e.getValue());
    }
  }

  private void updatePreviewWith(FileRef ref) {
    if (ref != null) {
      FileStorage fs = fileStorageLocator.getDefault();
      StreamResource sr = new StreamResource(ref.getFileName(), () -> fs.openStream(ref));
      sr.setCacheTime(100);
      photoPreview.setSrc(sr);
      photoPreview.setAlt(ref.getFileName());
      photoPreview.setMaxWidth("420px");
      photoPreview.setVisible(true);
    } else {
      photoPreview.setVisible(false);
      photoPreview.getElement().setProperty("src", "");
      photoPreview.setAlt("");
    }
  }*/



/*  @Subscribe("openPhotoBtn")
  public void onOpenPhoto(ClickEvent<Button> e) {
    FileRef ref = getEditedEntity().getPhoto();
    if (ref == null) {
      notifications.create("Фото не прикреплено")
          .withType(Notifications.Type.WARNING)
          .show();
      return;
    }
    // сам найдёт файловое хранилище и отдаст файл
    downloader.download(ref);
  }*/

  @Subscribe("attachmentsGrid.openSelected")
  public void onAttachmentsOpenSelected(ActionPerformedEvent e) {
    var selected = attachmentsGrid.getSelectedItems();
    if (selected.isEmpty()) {
      notifications.create("Ничего не выбрано").show();
      return;
    }
    selected.forEach(a -> {
      if (a.getFile() != null) {
        downloader.download(a.getFile());
      }
    });
  }

  // Удалить выделенные (до сохранения)
  @Subscribe("attachmentsGrid.removeSelected")
  public void onAttachmentsRemoveSelected(ActionPerformedEvent e) {
    var selected = attachmentsGrid.getSelectedItems();
    if (selected.isEmpty()) return;

    selected.forEach(a -> dataContext.remove(a));
    attachmentsDc.getMutableItems().removeAll(selected);
  }
}

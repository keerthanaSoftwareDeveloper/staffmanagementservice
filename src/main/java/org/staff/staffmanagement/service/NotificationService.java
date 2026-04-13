package org.staff.staffmanagement.service;

public interface NotificationService {

    void sendEmail(String to, String subject, String body);
    void sendSms(String to, String message);
}

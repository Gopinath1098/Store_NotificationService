package com.store.notification.repository;


import com.store.notification.entity.NotificationOrder;
import com.store.notification.entity.NotificationPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationPaymentRepo extends JpaRepository<NotificationPayment,String> {

}

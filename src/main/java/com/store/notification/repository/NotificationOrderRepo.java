package com.store.notification.repository;


import com.store.notification.entity.NotificationOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationOrderRepo extends JpaRepository<NotificationOrder,String> {

}

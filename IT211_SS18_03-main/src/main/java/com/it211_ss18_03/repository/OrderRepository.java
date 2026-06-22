package com.it211_ss18_03.repository;

import com.it211_ss18_03.entity.Order;
import com.it211_ss18_03.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository
        extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);
}
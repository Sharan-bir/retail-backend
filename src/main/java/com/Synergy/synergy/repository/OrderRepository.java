package com.Synergy.synergy.repository;

import com.Synergy.synergy.entity.Order;
import com.Synergy.synergy.entity.User;
import com.Synergy.synergy.entity.enums.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    boolean existsByOrderId(String orderId);

    Page<Order> findByUser(
            User user,
            Pageable pageable
    );

    Page<Order> findByUserAndOrderIdContainingIgnoreCaseOrUserAndCustomerFirstNameContainingIgnoreCase(
            User user1,
            String orderId,
            User user2,
            String customerName,
            Pageable pageable
    );

    Long countByUser(User user);

    Long countByUserAndStatus(
            User user,
            OrderStatus status
    );

    @Query("""
            SELECT COALESCE(SUM(o.totalPrice), 0)
            FROM Order o
            WHERE o.user = :user
            AND o.status = 'DELIVERED'
            """)
    BigDecimal getTotalRevenue(
            @Param("user") User user
    );

    @Query("""
            SELECT DATE(o.createdAt), COUNT(o)
            FROM Order o
            WHERE o.user = :user
            AND o.createdAt >= :startDate
            GROUP BY DATE(o.createdAt)
            ORDER BY DATE(o.createdAt)
            """)
    List<Object[]> getOrdersByDate(
            @Param("user") User user,
            @Param("startDate") LocalDateTime startDate
    );

    @Query("""
            SELECT FUNCTION('DATE_FORMAT', o.createdAt, '%Y-%m'),
                   COALESCE(SUM(o.totalPrice), 0)
            FROM Order o
            WHERE o.user = :user
            AND o.status = 'DELIVERED'
            AND o.createdAt >= :startDate
            GROUP BY FUNCTION('DATE_FORMAT', o.createdAt, '%Y-%m')
            ORDER BY FUNCTION('DATE_FORMAT', o.createdAt, '%Y-%m')
            """)
    List<Object[]> getRevenueByMonth(
            @Param("user") User user,
            @Param("startDate") LocalDateTime startDate
    );
}
package com.example.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.Model.Order;
import com.example.Response.UsersOrderDetails;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer>{

	@Query(value = "SELECT o.*,u.email FROM orders o,users u where o.usersid=u.id and u.id = ?1",nativeQuery = true)
	List<UsersOrderDetails> getOrderOfUser(int id);

}

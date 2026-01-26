package com.example.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.GlobalException.NotFoundException;
import com.example.GlobalException.UserException;
import com.example.Model.Order;
import com.example.Model.Product;
import com.example.Model.Users;
import com.example.Repository.OrderRepository;
import com.example.Repository.ProductRepository;
import com.example.Repository.UsersRepository;
import com.example.Request.OrderRequest;
import com.example.Request.ProductRequest;
import com.example.Response.UsersOrderDetails;
import com.example.Security.UserPrincipal;
import com.example.Utils.ErrorMessages;
import com.example.Utils.SuccessMessages;

@Service
public class OrderService {
	
	@Autowired private OrderRepository orderRepository;
	@Autowired private ProductRepository productRepository;
	@Autowired private UsersRepository usersRepository;
	
	public String saveProduct(ProductRequest request) {
		Product product=new Product(request.getProductName(),request.getPrice(),request.getQuantity());
		productRepository.save(product);
		return SuccessMessages.PRODUCT_SAVED;
	}
	
	public Product getProduct(int id) {
		return productRepository.findById(id).orElseThrow(()-> new NotFoundException(ErrorMessages.PRODUCT_NOT_FOUND));
	}

	public List<Product> getAllProduct() {
		List<Product> list=productRepository.findAll();
		
		if(list.isEmpty()) {
			throw new NotFoundException(ErrorMessages.PRODUCT_NOT_FOUND);
		}		
		return list;
	}

	public String placeOrder(OrderRequest request,Integer tax,UserPrincipal principal) {
		Product product = productRepository.findByProductName(request.getPname());
		Users users=usersRepository.findById(principal.getId()).orElseThrow(()-> new UserException(ErrorMessages.USER_NOT_FOUND));
		
		if(product == null) {
			throw new NotFoundException(ErrorMessages.PRODUCT_NOT_FOUND);
		}
		long totalAmount = (product.getPrice() + (product.getPrice() * tax)/100) * request.getQuantity();
		
		Order order = new Order(users.getId(),product.getPrice(),request.getQuantity(),totalAmount,product);
		
		orderRepository.save(order);
		return SuccessMessages.ORDER_PLACED;		
	}

	public List<Order> getOrderHistory() {
		return orderRepository.findAll();
	}

	public List<UsersOrderDetails> getUserOrder(int id) {
		return orderRepository.getOrderOfUser(id);		
	}

	public Page<Product> searchProduct(Pageable pageable) {
	 return productRepository.findAll(pageable);
	}

	public List<Order> getTodayOrder() {
		LocalDate today = LocalDate.now();
		System.out.println("today : "+today);
		LocalDateTime start = today.atStartOfDay();
		System.out.println("today : "+start);
		LocalDateTime end = today.plusDays(1).atStartOfDay(); 
		System.out.println("today : "+end);
		 return orderRepository.getTodayOrder(start,end);
	}		
}

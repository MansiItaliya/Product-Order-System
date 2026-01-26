package com.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Model.Product;
import com.example.Request.OrderRequest;
import com.example.Request.ProductRequest;
import com.example.Response.ApiResponse;
import com.example.Security.UserPrincipal;
import com.example.Service.OrderService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/order")
@Tag(name="Order Controller")
public class OrderController {  
	
	@Autowired private OrderService orderService;
	
	@PostMapping("/save-product")
	public ResponseEntity<ApiResponse> saveProduct(ProductRequest productRequest){
		return new ResponseEntity<>(new ApiResponse(orderService.saveProduct(productRequest)),HttpStatus.CREATED);
	}
	
	@GetMapping("/get-product")
	public ResponseEntity<ApiResponse> getProduct(@RequestParam int id) {
		return ResponseEntity.ok(new ApiResponse(orderService.getProduct(id))) ;
	}

	@GetMapping("/get-all-product")
	public ResponseEntity<ApiResponse> getAllProduct() {
		return ResponseEntity.ok(new ApiResponse(orderService.getAllProduct())) ;
	}
	
	@PostMapping("/place-order")
	public ResponseEntity<ApiResponse> placeOrder(@RequestBody OrderRequest orderRequest,@RequestParam Integer tax,Authentication authentication){
		UserPrincipal principal=(UserPrincipal) authentication.getPrincipal();
		return new ResponseEntity<>(new ApiResponse(orderService.placeOrder(orderRequest,tax,principal)), HttpStatus.CREATED);
	}
	
	@GetMapping("/get-order-history")
	public ResponseEntity<ApiResponse> getOrderHistory() {
		return ResponseEntity.ok(new ApiResponse(orderService.getOrderHistory()));
	}		
	
	@GetMapping("/get-user-order")
	public ResponseEntity<ApiResponse> getUserOrder(Authentication authentication){
		UserPrincipal principal = (UserPrincipal) authentication.getPrincipal();
		return ResponseEntity.ok(new ApiResponse(orderService.getUserOrder(principal.getId()))) ;
	}
	
	@GetMapping("/search-product")
	public Page<Product> searchProduct(@RequestParam(defaultValue = "1") int pageNumber,
			@RequestParam(defaultValue = "5") int pageSize,
			@RequestParam(defaultValue = "id") String sortBy,
			@RequestParam(defaultValue = "true") boolean ascending){
		
		Sort sort= ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		Pageable pageable=PageRequest.of(pageNumber, pageSize, sort);
		return orderService.searchProduct(pageable) ;
	}
	
	@GetMapping("/get-today-order")
	public ResponseEntity<ApiResponse> getTodayOrder(){
		return new ResponseEntity<>(new ApiResponse(orderService.getTodayOrder()),HttpStatus.OK);
	}
}

package jsp.springfoodorder.entity;

import jakarta.persistence.*;
import java.util.List;
import jsp.springfoodorder.util.OrderStatus;

import java.time.LocalDateTime;

@Entity
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LocalDateTime orderTime;
    private double totalAmount;
    
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> orderItems;
	public int getId() {
		return id;
	}
	public List<OrderItem> getOrderItems() {
	    return orderItems;
	}

	public void setOrderItems(List<OrderItem> orderItems) {
	    this.orderItems = orderItems;
	}
	public void setId(int id) {
		this.id = id;
	}
	public LocalDateTime getOrderTime() {
		return orderTime;
	}
	public void setOrderTime(LocalDateTime orderTime) {
		this.orderTime = orderTime;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	
	
	@ManyToOne
	@JoinColumn(name = "customer_id")
	private Customer customer;
    
	@OneToOne(mappedBy = "order")
	private Payment payment;
	
	@Enumerated(EnumType.STRING)
	private OrderStatus status;
	
	

}
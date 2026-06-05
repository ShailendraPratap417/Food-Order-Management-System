package jsp.springfoodorder.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class OrderItem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int orderItemId;
	private int quantity;
	private double subtotal;
	public int getOrderItemId() {
		return orderItemId;
	}
	public void setOrderItemId(int orderItemId) {
		this.orderItemId = orderItemId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getSubtotal() {
		return subtotal;
	}
	public void setSubtotal(double subtotal) {
		this.subtotal = subtotal;
	}
	@ManyToOne
	@JoinColumn(name = "order_id")
	private Orders order;
	
	
	@ManyToOne
	@JoinColumn(name = "item_id")
	private MenuItem menuItem;
	
	public Orders getOrder() {
	    return order;
	}

	public void setOrder(Orders order) {
	    this.order = order;
	}
	
	public MenuItem getMenuItem() {
	    return menuItem;
	}

	public void setMenuItem(MenuItem menuItem) {
	    this.menuItem = menuItem;
	}

}

package Service;

import java.util.List;

import Model.Orders;

public interface OrderService {

	void createOrder(Orders order);

    Orders getOrderById(long id);

    List<Orders> getAllOrders();
}

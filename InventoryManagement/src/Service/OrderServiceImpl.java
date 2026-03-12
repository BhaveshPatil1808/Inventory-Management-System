package Service;

import java.util.ArrayList;
import java.util.List;

import Dao.OrderDao;
import Model.Orders;

public class OrderServiceImpl implements OrderService {

    private OrderDao dao = new OrderDao();

    public void createOrder(Orders order) {
        dao.orders.put(order.getOrderId(), order);
    }

    public Orders getOrderById(long id) {
        return dao.orders.get(id);
    }

    public List<Orders> getAllOrders() {
        return new ArrayList<>(dao.orders.values());
    }
}
package input;

import enums.OrderStatus;
import model.Order;

public interface ChangeOrderStatusInput {
    public Order changeStatus (Long orderId, OrderStatus newStatus);
}

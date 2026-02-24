package output;

import model.Order;

import java.util.Optional;

public interface OrderOutPut {

    Boolean save(Order order);
    Order findById(Long id);

}

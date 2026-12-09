package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import ua.edu.ucu.apps.orders.order.Item;

/** Return a tracking note that starts with "DHL". */
public class DhlDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        int count = items == null ? 0 : items.size();
        return "DHL delivery (" + count + " item(s))";
    }
}

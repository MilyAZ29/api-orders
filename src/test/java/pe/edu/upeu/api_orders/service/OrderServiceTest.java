package pe.edu.upeu.api_orders.service;

import pe.edu.upeu.api_orders.model.Order;
import pe.edu.upeu.api_orders.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository repository;

    @InjectMocks
    private OrderService service;

    @Test
    void createOrderWithDiscount() {

        Order order = new Order();
        order.setCustomer("Juan");
        order.setAmount(1200.0);

        when(repository.save(any(Order.class))).thenReturn(order);

        Order result = service.createOrder(order);

        assertNotNull(result);
        assertEquals(1080.0, result.getAmount());

        verify(repository, times(1)).save(order);
    }

    @Test
    void createOrderWithoutDiscount() {

        Order order = new Order();
        order.setCustomer("Maria");
        order.setAmount(500.0);

        when(repository.save(any(Order.class))).thenReturn(order);

        Order result = service.createOrder(order);

        assertNotNull(result);
        assertEquals(500.0, result.getAmount());

        verify(repository, times(1)).save(order);
    }

    @Test
    void getAllOrders() {

        Order o1 = new Order();
        o1.setCustomer("Carlos");

        Order o2 = new Order();
        o2.setCustomer("Ana");

        when(repository.findAll()).thenReturn(Arrays.asList(o1, o2));

        List<Order> orders = service.getAllOrders();

        assertEquals(2, orders.size());

        verify(repository, times(1)).findAll();
    }
}
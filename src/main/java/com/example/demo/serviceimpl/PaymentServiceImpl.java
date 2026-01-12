package com.example.demo.serviceimpl;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Date;
import java.util.Optional;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.example.demo.converters.ObjectConverter;
import com.example.demo.dto.PaymentDto;
import com.example.demo.dto.PaymentRequestDto;
import com.example.demo.dto.WrapperDto;
import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.PaymentEntity;
import com.example.demo.enums.ErrorCodeDescription;
import com.example.demo.exception.RestException;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.PaymentRepository;
import com.example.demo.service.PaymentService;

import jakarta.transaction.Transactional;

@Service
public class PaymentServiceImpl  implements PaymentService{

	PaymentRepository paymentRepository;
	OrderRepository orderRepository;

	
    public PaymentServiceImpl(OrderRepository orderRepository,
            PaymentRepository paymentRepository) {
this.orderRepository = orderRepository;
this.paymentRepository = paymentRepository;
}
	
@Transactional
public WrapperDto processPayment(PaymentRequestDto requestDto) {
  
	WrapperDto response = new WrapperDto();

    try {
        if (requestDto == null) {
            throw new RestException(
                    ErrorCodeDescription.ERROR_PAYMENT_REQUEST_IS_NULL,
                    "Payment request cannot be null"
            );
        }
        if (requestDto.getOrderId() == null || requestDto.getOrderId() <= 0) {
            throw new RestException(
                    ErrorCodeDescription.ERROR_ORDER_ID_IS_NOT_FOUND,
                    "Invalid order id"
            );
        }
        if (requestDto.getPaymentMethod() == null ||
                requestDto.getPaymentMethod().isBlank()) {

                throw new RestException(
                        ErrorCodeDescription.ERROR_PAYMENT_METHOD_IS_NULL,
                        "Payment method is required"
                );
        }
        if (requestDto.getAmount() == null ||
                requestDto.getAmount().compareTo(BigDecimal.ZERO) <= 0) {

                throw new RestException(
                        ErrorCodeDescription.ERROR_PAYMENT_AMOUNT_INVALID,
                        "Payment amount must be greater than zero"
                );
            }
    	
       /* OrderEntity order = orderRepository.findById(requestDto.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));
*/
        
        OrderEntity order = orderRepository.findById(requestDto.getOrderId())
                .orElseThrow(() -> new RestException(
                        ErrorCodeDescription.ERROR_ORDER_ID_IS_NOT_FOUND,
                        "Order not found with id: " + requestDto.getOrderId()
                ));
        
        if ("PAID".equals(order.getStatus())) {
            throw new RestException(
                    ErrorCodeDescription.ERROR_PAYMENT_ALREADY_DONE,
                    "Payment already processed for this order"
            );
        }
        if ("CANCELLED".equals(order.getStatus())) {
            throw new RestException(
                    ErrorCodeDescription.ERROR_PAYMENT_NOT_ALLOWED,
                    "Payment not allowed for cancelled order"
            );
        }
        
        if (order.getTotalAmount().compareTo(requestDto.getAmount()) != 0) {
            throw new RestException(
                    ErrorCodeDescription.ERROR_PAYMENT_AMOUNT_MISMATCH,
                    "Payment amount does not match order total"
            );
        }
        
        PaymentEntity payment = new PaymentEntity();
        payment.setOrder(order);
        payment.setPaymentMethod(requestDto.getPaymentMethod());
        payment.setAmount(requestDto.getAmount());
        payment.setPaymentDate(new Date());
        payment.setStatus("SUCCESS");
        payment.setCreatedDate(new Date());
        payment.setCreatedBy("SYSTEM");

        paymentRepository.save(payment);

        //  Update order status on successful payment
        order.setStatus("PAID");
        order.setModifiedDate(new Date());
        orderRepository.save(order);

        
        response.setErrorDescription("Payment processed successfully");
        response.setStatusCode(0);
        response.setCount(1);

    } catch (RestException ex) {
    	saveFailedPayment(requestDto, ex.getMessage());
        response.setStatusCode(ex.getErrorCodeDescription().getErrorCode());
        response.setErrorDescription(ex.getMessage());

    } catch (DataAccessException dae) {
    	saveFailedPayment(requestDto, "Database error");
        response.setStatusCode(ErrorCodeDescription.ERROR_DATABASE.getErrorCode());
        response.setErrorDescription("Database error while processing payment");

    } catch (Exception e) {
        saveFailedPayment(requestDto, "Unexpected payment failure");
        e.printStackTrace();
        response.setStatusCode(500);
        response.setErrorDescription("Payment failed");
    }
    return response;
}

private void saveFailedPayment(PaymentRequestDto requestDto, String reason) {
    if (requestDto == null || requestDto.getOrderId() == null) return;

    orderRepository.findById(requestDto.getOrderId()).ifPresent(order -> {
        PaymentEntity failedPayment = new PaymentEntity();
        failedPayment.setOrder(order);
        failedPayment.setPaymentMethod(requestDto.getPaymentMethod());
        failedPayment.setAmount(requestDto.getAmount());
        failedPayment.setStatus("FAILED");
        failedPayment.setPaymentDate(new Date());
        failedPayment.setCreatedDate(new Date());
        failedPayment.setCreatedBy("SYSTEM");
        paymentRepository.save(failedPayment);
    });
}



public WrapperDto getPaymentById(Long id) {
   
	WrapperDto response = new WrapperDto();
try {

    Optional<PaymentEntity> paymentOpt = paymentRepository.findById(id);

    if (paymentOpt.isPresent()) {
        PaymentDto dto = ObjectConverter.paymentToPaymentDto(paymentOpt.get()); // Correct converter call
        response.setPaymentDtoList(Collections.singletonList(dto)); // populate the correct list
        response.setStatusCode(0);
        response.setErrorDescription("Payment data found");
        response.setCount(1);
    } else {
    	response.setStatusCode(404);
    	response.setErrorDescription("Payment not found");
    	response.setCount(0);
    }

} catch (RestException ex) {
    response.setStatusCode(ex.getErrorCodeDescription().getErrorCode());
    response.setErrorDescription(ex.getMessage());

} catch (DataAccessException dae) {
    response.setStatusCode(ErrorCodeDescription.ERROR_DATABASE.getErrorCode());
    response.setErrorDescription("Database error while processing payment");

} catch (Exception e) {
    e.printStackTrace();
    response.setStatusCode(500);
    response.setErrorDescription("Payment failed");
}
return response;

}






}

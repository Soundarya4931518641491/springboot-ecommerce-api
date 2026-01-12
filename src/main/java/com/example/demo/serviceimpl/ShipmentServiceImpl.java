package com.example.demo.serviceimpl;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ShipmentDto;
import com.example.demo.dto.ShipmentRequestDto;
import com.example.demo.dto.WrapperDto;
import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.ShipmentEntity;
import com.example.demo.enums.ErrorCodeDescription;
import com.example.demo.exception.RestException;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ShipmentRepository;
import com.example.demo.service.ShipmentService;

import jakarta.transaction.Transactional;

@Service
public class ShipmentServiceImpl implements ShipmentService {


     
     private final OrderRepository orderRepository;
     private final ShipmentRepository shipmentRepository;

     public ShipmentServiceImpl(OrderRepository orderRepository,
                                ShipmentRepository shipmentRepository) {
         this.orderRepository = orderRepository;
         this.shipmentRepository = shipmentRepository;
     }
     
    @Override
    @Transactional
 /*   public WrapperDto createShipment(ShipmentRequestDto requestDto) {
        WrapperDto response = new WrapperDto();
try {
        OrderEntity order = orderRepository.findById(requestDto.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        
        if (!"PAID".equalsIgnoreCase(order.getStatus())) {
            throw new RuntimeException("Shipment allowed only for PAID orders");
        }

        ShipmentEntity shipment = new ShipmentEntity();
        shipment.setOrder(order);
        shipment.setShipmentDate(new Date());
        shipment.setCarrier(requestDto.getCarrier());
        shipment.setTrackingNumber(UUID.randomUUID().toString());
        shipment.setStatus(requestDto.getStaus());
        shipment.setCreatedDate(new Date());
        shipment.setCreatedBy("SYSTEM");
        shipment.setDeliveryDate(new Date());
        shipment.setModifiedBy("system");
        shipment.setModifiedDate(new Date());

        shipmentRepository.save(shipment);
       
        order.setStatus("SHIPPED");
        orderRepository.save(order);

        
        response.setErrorDescription("Shipment created successfully");
        response.setCount(1);
        response.setStatusCode(0);
    } catch (RestException ex) {
        response.setStatusCode(ex.getErrorCodeDescription().getErrorCode());
        response.setErrorDescription(ex.getMessage());

    } catch (DataAccessException dae) {
        response.setStatusCode(ErrorCodeDescription.ERROR_DATABASE.getErrorCode());
        response.setErrorDescription("Database error while processing Shipment");

    } catch (Exception e) {
        e.printStackTrace();
        response.setStatusCode(500);
        response.setErrorDescription("Shipment Creation Failed");
    }
        return response;
    }

  */  
  
    public WrapperDto createShipment(ShipmentRequestDto requestDto) {

        WrapperDto response = new WrapperDto();

        try {
            // 1. Validate request
            if (requestDto == null || requestDto.getOrderId() == null) {
                throw new RestException(
                        ErrorCodeDescription.ERROR_ORDER_ID_IS_NOT_FOUND,
                        "Order id is required"
                );
            }

            // 2. Fetch order
            OrderEntity order = orderRepository.findById(requestDto.getOrderId())
                    .orElseThrow(() -> new RestException(
                            ErrorCodeDescription.ERROR_ORDER_ID_IS_NOT_FOUND,
                            "Order not found"
                    ));

            // 3. Allow shipment ONLY for PLACED orders
            if (!"PLACED".equalsIgnoreCase(order.getStatus())) {
                throw new RestException(
                        ErrorCodeDescription.ERROR_SHIPMENT_NOT_ALLOWED,
                        "Shipment allowed only for PLACED orders"
                );
            }

            // 4. Create shipment
            ShipmentEntity shipment = new ShipmentEntity();
            shipment.setOrder(order);
            shipment.setShipmentDate(new Date());
            shipment.setCarrier(requestDto.getCarrier());
            shipment.setTrackingNumber(UUID.randomUUID().toString());
            shipment.setStatus("IN_TRANSIT");
            shipment.setCreatedDate(new Date());
            shipment.setCreatedBy("SYSTEM");
            shipment.setModifiedBy("SYSTEM");
            shipment.setModifiedDate(new Date());
            shipment.setDeliveryDate(requestDto.getDeliveryDate());

            shipmentRepository.save(shipment);

            // 5. Update order status
            order.setStatus("SHIPPED");
            order.setModifiedDate(new Date());
            orderRepository.save(order);

            // 6. Success response
            response.setStatusCode(0);
            response.setCount(1);
            response.setErrorDescription("Shipment created successfully");

        } catch (RestException ex) {
            response.setStatusCode(ex.getErrorCodeDescription().getErrorCode());
            response.setErrorDescription(ex.getMessage());

        } catch (DataAccessException dae) {
            response.setStatusCode(ErrorCodeDescription.ERROR_DATABASE.getErrorCode());
            response.setErrorDescription("Database error while creating shipment");

        } catch (Exception ex) {
            response.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
            response.setErrorDescription("Shipment creation failed");
        }

        return response;
    }

    
    @Override
    public WrapperDto trackShipment(Long orderId) {
        WrapperDto response = new WrapperDto();
try {
        List<ShipmentEntity> shipments = shipmentRepository.findByOrderId(orderId);

        if (shipments.isEmpty()) {
        	response.setStatusCode(404);
        	response.setErrorDescription("No shipment found for this order");
            return response;
        }

        List<ShipmentDto> shipmentDtos = shipments.stream().map(s -> {
            ShipmentDto dto = new ShipmentDto();
            dto.setId(s.getId());
            dto.setOrderId(s.getOrder().getId());
            dto.setShipmentDate(s.getShipmentDate());
            dto.setDeliveryDate(s.getDeliveryDate());
            dto.setCarrier(s.getCarrier());
            dto.setTrackingNumber(s.getTrackingNumber());
            dto.setStatus(s.getStatus());
            return dto;
        }).collect(Collectors.toList());

        
        response.setErrorDescription("Shipment tracking details");
        response.setCount(shipmentDtos.size());
        response.setStatusCode(0);
        // Add list to WrapperDto if required
        // wrapperDto.setShipmentDtoList(shipmentDtos);
    } catch (RestException ex) {
        response.setStatusCode(ex.getErrorCodeDescription().getErrorCode());
        response.setErrorDescription(ex.getMessage());

    } catch (DataAccessException dae) {
        response.setStatusCode(ErrorCodeDescription.ERROR_DATABASE.getErrorCode());
        response.setErrorDescription("Database error while processing Shipment Tracking");

    } catch (Exception e) {
        e.printStackTrace();
        response.setStatusCode(500);
        response.setErrorDescription("Shipment Tracking Failed");
    }
        return response;
        
    }
}

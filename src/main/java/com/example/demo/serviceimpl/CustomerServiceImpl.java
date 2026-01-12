package com.example.demo.serviceimpl;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CustomerDto;
import com.example.demo.dto.WrapperDto;
import com.example.demo.entity.CustomerEntity;
import com.example.demo.enums.ErrorCodeDescription;
import com.example.demo.exception.RestException;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.service.CustomerService;

import lombok.extern.log4j.Log4j2;

@Log4j2
@Service
public class CustomerServiceImpl implements CustomerService{

    @Autowired
    private CustomerRepository customerRepository;
    
    @Override
    public WrapperDto createCustomer(CustomerDto customerDto) {

        WrapperDto response = new WrapperDto();

        try {
            // 1. Validate input
            validateCustomer(customerDto);

            // 2. Duplicate email check
            if (customerRepository.existsByEmail(customerDto.getEmail())) {
                throw new RestException(
                        ErrorCodeDescription.ERROR_CUSTOMER_EMAIL_ALREADY_EXIST,
                        "Email already exists"
                );
            }

            // 3. Convert DTO → Entity
            CustomerEntity entity = new CustomerEntity();
            entity.setName(customerDto.getName());
            entity.setEmail(customerDto.getEmail());
            entity.setAddress(customerDto.getAddress());
            entity.setCreatedDate(new Date());

            // 4. Save
            CustomerEntity saved = customerRepository.save(entity);

            // 5. Convert Entity → DTO
            CustomerDto result = new CustomerDto();
            result.setId(saved.getId());
            result.setName(saved.getName());
            result.setEmail(saved.getEmail());
            result.setAddress(saved.getAddress());

            //response.setData(result);
            response.setStatusCode(ErrorCodeDescription.SUCCESS.getErrorCode());
            response.setErrorDescription("Customer created successfully");
            response.setStatusCode(0);

        }
        catch (RestException ex) {
            response.setStatusCode(ex.getErrorCodeDescription().getErrorCode());
            response.setErrorDescription(ex.getMessage());
        }
        catch (DataAccessException dae) {
            response.setStatusCode(ErrorCodeDescription.ERROR_DATABASE.getErrorCode());
            response.setErrorDescription("Database error while creating customer");
            log.error("Database error in createCustomer()", dae);
        }
        catch (Exception ex) {
            response.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
            response.setErrorDescription(
                    ErrorCodeDescription.ERROR_GENERIC.getErrorDescription()
            );
            log.error("Unexpected error in createCustomer()", ex);
        }

        return response;
    }


    
    private void validateCustomer(CustomerDto customerDto) {

        if (customerDto == null) {
            throw new RestException(
                    ErrorCodeDescription.ERROR_CUSTOMER_DATA_IS_NULL,"Customer data must not be null");
        }

        if (customerDto.getName() == null || customerDto.getName().trim().isEmpty()) {
            throw new RestException(
                    ErrorCodeDescription.ERROR_CUSTOMER_NAME_IS_EMPTY,
                    "Customer name is required"
            );
        }

        if (customerDto.getEmail() == null || customerDto.getEmail().trim().isEmpty()) {
            throw new RestException(
                    ErrorCodeDescription.ERROR_CUSTOMER_EMAIL_IS_EMPTY,
                    "Email is required"
            );
        }
    }

    
    
}
    
package com.example.demo.enums;

public enum ErrorCodeDescription {

    // Success Messages	
	STATUS_SIGNUP_SUCCESS(0, "User Created Successfully"), 
	STATUS_SIGNIN_SUCCESS(0, "Login Success"),
	STATUS_USER_UPDATED(0, "User Details Updated"), 
	STATUS_CATEGORY_ADDED(0, "Category Added Successfully"),
	STATUS_CATEGORY_UPDATED(0, "Category Details Updated"), 
	STATUS_CATEGORY_DELETED(0, "Category Deleted Successfully"), 
	STATUS_USER_DELETED(0, "User Deleted Successfully"),
	
	// Error Messages
	ERROR_GENERIC(100000, "There was some problem"), 
	ERROR_INVALID_USER(201, "No Users Found"),
	ERROR_WRONG_PASSWORD(202, "Incorrect Password"), 
	ERROR_DUPLICATE_MOBILE_NO(203, "Mobile number already present"),
	ERROR_INVALID_CATEGORY(204, "No Categories Found"),
	ERROR_NO_DATA(210,"No Data Available"), 
	SUCCESS(200,"Success"),
	
    
    ERROR_VALIDATION(400, "Validation failed"),
    ERROR_DATABASE(500, "Database error"),
    ERROR_PRODCUT_DATA_IS_NULL(211,"Product Data is Null"),
    ERROR_PRODCUT_NAME_IS_EMPTY(212,"Product Name is Empty"),
    ERROR_PRODCUT_PRICE_IS_SHOULD_BE_GREATER_THAN_ZERO(213,"Product price must be greater than zero"),
    ERROR_CREATED_BY_IS_NULL(214,"CreatedBy is required"),
    ERROR_NOT_FOUND(404, "Resource not found"),
    ERROR_INVALID_ID(215,"Invavlid Id"),
    ERROR_STOCK_MUST_NOT_BE_ZERO(216,"Stock must be zero or greater"),
    
    ERROR_CUSTOMER_DATA_IS_NULL(217,"Customer Data Is Null"),
    ERROR_CUSTOMER_NAME_IS_EMPTY(218,"Customer Name is Empty"),
    ERROR_CUSTOMER_EMAIL_IS_EMPTY(219,"Customer Email is Empty"),
    ERROR_CUSTOMER_EMAIL_ALREADY_EXIST(220,"Customer Email Already Exist"),
    
    ERROR_ORDER_DATA_IS_NULL(221,"Customer Data Is Null"),
    ERROR_CUSTOMER_ID_IS_INVALID(222,"Invalid Customer Id"),
    ERROR_ORDER_ITEMS_IS_EMPTY(223,"Order Items Is Empty"),
    
    ERROR_ORDER_STATUS_IS_NULL(224,"Order Status Is Null"),
    ERROR_ORDER_STATUS_IS_INVALID(225,"Order Status Is Invalid"),
    ERROR_ORDER_ID_IS_NOT_FOUND(226,"Order is not Found"),
    ERROR_ORDER_CANNOT_BE_CANCELLED(227,"Order Cannot cancelled"),
    
    ERROR_PAYMENT_REQUEST_IS_NULL(228,"Payment Data Is Empty"),
    ERROR_PAYMENT_METHOD_IS_NULL(229,"Payment Method Is Empty"),
    ERROR_PAYMENT_AMOUNT_INVALID(230,"Payment Amount is Zero"),
    ERROR_PAYMENT_ALREADY_DONE(231,"Payment Already Is Done"),
    ERROR_PAYMENT_AMOUNT_MISMATCH(232,"Payment Amount Is Mismatch"),
    ERROR_SHIPMENT_NOT_ALLOWED(233,"Shipment Only allowed Placed Order"),
    ERROR_OUT_OF_STOCK(234,"Product Stock Not available"),
    ERROR_ORDER_STATUS_TRANSITION_INVALID(235,"Order Status Cannot change"),
    ERROR_PAYMENT_NOT_ALLOWED(236,"Payment not allowed for cancelled order"),
    
	;

	private int statusCode;
	private String errorDescription;

	private ErrorCodeDescription(int statusCode, String errorDescription) {
		this.errorDescription = errorDescription;
		this.statusCode = statusCode;
	}

	public int getErrorCode() {
		return statusCode;
	}

	public String getErrorDescription() {
		return errorDescription;
	}

	public static String getDescription(int code) {
		for (ErrorCodeDescription codes : values()) {
			if (codes.getErrorCode() == code)
				return codes.getErrorDescription();
		}
		return null;
	}
}

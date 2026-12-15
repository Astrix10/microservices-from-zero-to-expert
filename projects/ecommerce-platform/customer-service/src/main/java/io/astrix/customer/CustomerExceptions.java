package io.astrix.customer;

/** Raised when a customer identifier cannot be resolved. */
class CustomerNotFoundException extends RuntimeException { CustomerNotFoundException(Long id){super("Customer %d was not found".formatted(id));} }
/** Raised when an email address is already registered. */
class DuplicateCustomerEmailException extends RuntimeException { DuplicateCustomerEmailException(String email){super("Email is already registered: "+email);} }

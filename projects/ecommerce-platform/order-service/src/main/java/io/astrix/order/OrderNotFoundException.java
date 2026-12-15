package io.astrix.order;
/** Indicates that the requested order does not exist. */
class OrderNotFoundException extends RuntimeException{OrderNotFoundException(Long id){super("Order %d was not found".formatted(id));}}

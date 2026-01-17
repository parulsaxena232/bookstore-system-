package com.bookstore.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public String handleRuntimeException(RuntimeException e, Model model) {
        model.addAttribute("errorCode", "Error");
        model.addAttribute("errorMessage", "An error occurred");
        model.addAttribute("errorDescription", e.getMessage());
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String handleException(Exception e, Model model) {
        model.addAttribute("errorCode", "500");
        model.addAttribute("errorMessage", "Internal Server Error");
        model.addAttribute("errorDescription", "An unexpected error occurred. Please try again later.");
        return "error";
    }
}

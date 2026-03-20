package com.example.Zomato_Sprint.Exception;

public class NoAuthority extends RuntimeException {
    public NoAuthority(String message) {
        super(message);
    }
}

package org.example.stockpilot.exception;

public class ItemDoesNotFound extends RuntimeException{
    public ItemDoesNotFound(String msg)
    {
        super(msg);
    }
}

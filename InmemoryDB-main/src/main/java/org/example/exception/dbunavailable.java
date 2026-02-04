
package org.example.exception;

public class DbUnavailable extends RuntimeException{
    public DbUnavailable(String message) {
        super(message);
    }
}
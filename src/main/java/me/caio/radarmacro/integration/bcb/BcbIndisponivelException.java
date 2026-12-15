package me.caio.radarmacro.integration.bcb;

public class BcbIndisponivelException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public BcbIndisponivelException(String message, Throwable cause) {
        super(message, cause);
    }
}
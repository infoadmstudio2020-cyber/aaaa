package com.example.library;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/**
 * Base exception for Aaaa.
 *
 * @author 
 */
public class AaaaException extends RuntimeException {

    private final int code;

    /** Create exception with message. */
    public AaaaException(@NonNull String message) {
        super(message);
        this.code = -1;
    }

    /** Create exception with message and cause. */
    public AaaaException(@NonNull String message, @Nullable Throwable cause) {
        super(message, cause);
        this.code = -1;
    }

    /** Create exception with error code. */
    public AaaaException(@NonNull String message, int code) {
        super(message);
        this.code = code;
    }

    /** @return numeric error code, or -1 if not set */
    public int getCode() { return code; }
}

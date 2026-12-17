package com.example.library.interfaces;

import androidx.annotation.NonNull;

/**
 * Listener interface for Aaaa events.
 *
 * @author 
 */
public interface IAaaaListener {

    /**
     * Called when the library is successfully initialized.
     */
    void onInitialized();

    /**
     * Called when an error occurs.
     *
     * @param errorCode numeric error code
     * @param message   human-readable message
     */
    void onError(int errorCode, @NonNull String message);
}

package com.example.library;

import android.content.Context;
import androidx.annotation.NonNull;

/**
 * Aaaa — main entry point.
 *
 * <p>Usage:
 * <pre>
 *   Aaaa lib = Aaaa.getInstance();
 *   lib.init(context, new AaaaConfig.Builder().build());
 * </pre>
 *
 * @author  
 * @version 1.0.0
 */
public final class Aaaa {

    private static volatile Aaaa sInstance;
    private AaaaConfig mConfig;
    private boolean mInitialized;

    /** Private constructor — use {@link #getInstance()}. */
    private Aaaa() {}

    /**
     * Returns the singleton instance of {@link Aaaa}.
     *
     * @return singleton instance
     */
    @NonNull
    public static Aaaa getInstance() {
        if (sInstance == null) {
            synchronized (Aaaa.class) {
                if (sInstance == null) {
                    sInstance = new Aaaa();
                }
            }
        }
        return sInstance;
    }

    /**
     * Initialize the library.
     *
     * @param context application context
     * @param config  library configuration
     */
    public void init(@NonNull Context context, @NonNull AaaaConfig config) {
        if (mInitialized) {
            AaaaLogger.w("Aaaa", "Already initialized");
            return;
        }
        mConfig      = config;
        mInitialized = true;
        AaaaLogger.i("Aaaa", "Initialized — version 1.0.0");
    }

    /**
     * Check if the library has been initialized.
     *
     * @return true if initialized
     */
    public boolean isInitialized() { return mInitialized; }

    /**
     * Return the current configuration.
     *
     * @return config, or null if not initialized
     */
    public AaaaConfig getConfig() { return mConfig; }

    /** Release all resources held by this instance. */
    public void release() {
        mInitialized = false;
        mConfig      = null;
        sInstance    = null;
    }
}

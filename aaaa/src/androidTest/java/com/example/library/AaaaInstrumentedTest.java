package com.example.library;

import android.content.Context;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

/**
 * Instrumented tests for {@link Aaaa}.
 * Run on a real device or emulator.
 *
 * @author 
 */
@RunWith(AndroidJUnit4.class)
public class AaaaInstrumentedTest {

    @Test
    public void useAppContext() {
        Context ctx = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("com.example.library.test", ctx.getPackageName());
    }

    @Test
    public void init_withContext_succeeds() {
        Context ctx = InstrumentationRegistry.getInstrumentation().getTargetContext();
        AaaaConfig config = new AaaaConfig.Builder()
            .debugEnabled(true)
            .build();
        Aaaa lib = Aaaa.getInstance();
        lib.init(ctx, config);
        assertTrue(lib.isInitialized());
        lib.release();
    }
}

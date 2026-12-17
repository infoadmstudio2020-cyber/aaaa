package com.example.library;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for {@link Aaaa}.
 *
 * @author 
 */
public class AaaaTest {

    @Test
    public void getInstance_returnsSameInstance() {
        Aaaa a = Aaaa.getInstance();
        Aaaa b = Aaaa.getInstance();
        assertSame(a, b);
    }

    @Test
    public void isInitialized_falseBeforeInit() {
        // Reset singleton for test isolation
        Aaaa lib = Aaaa.getInstance();
        assertFalse("Should not be initialized before init()", lib.isInitialized());
    }

    @Test
    public void config_builder_defaults() {
        AaaaConfig config = new AaaaConfig.Builder().build();
        assertFalse(config.isDebugEnabled());
        assertEquals("Aaaa", config.getTag());
        assertEquals(30_000, config.getTimeout());
    }
}

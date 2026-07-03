import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SmartMeterTest {

    @Test
    public void testLoadTokenReopensValve() {

        SmartMeter meter = new SmartMeter("SM001", 100);

        // Consume more than the available credit
        meter.recordConsumption(3);

        // Load a new token
        meter.loadToken(500);

        // Valve should open again
        assertTrue(meter.isValveOpen());
    }

    @Test
    public void testConsumptionClosesValve() {

        SmartMeter meter = new SmartMeter("SM002", 100);

        // Cost = 5 × 50 = 250, which is more than the available credit
        meter.recordConsumption(5);

        // Valve should close and balance should be zero
        assertFalse(meter.isValveOpen());
        assertEquals(0, meter.getCreditBalance());
    }
}
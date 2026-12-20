package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class TicketPricingPropertyTest {
    private static final long SEED = 20261220L;
    private static final int SAMPLES = 10000;

    @Test
    void pricesRespectDayAndGroupOrdering() {
        Random random = new Random(SEED);
        TicketPricing pricing = new TicketPricing();
        for (int i = 0; i < SAMPLES; i++) {
            int age = random.nextInt(121);
            int small = random.nextInt(1, 10);
            int large = random.nextInt(10, 1001);
            int weekday = pricing.finalPrice(age, false, small);
            int weekend = pricing.finalPrice(age, true, small);
            int groupWeekday = pricing.finalPrice(age, false, large);
            int groupWeekend = pricing.finalPrice(age, true, large);
            String sample = "seed=" + SEED + ", index=" + i + ", age=" + age
                    + ", small=" + small + ", large=" + large
                    + ", weekday=" + weekday + "/" + groupWeekday
                    + ", weekend=" + weekend + "/" + groupWeekend;
            assertTrue(weekday >= 0 && weekend >= 0 && groupWeekday >= 0 && groupWeekend >= 0,
                    "Negative price: " + sample);
            assertTrue(groupWeekday <= weekday && groupWeekend <= weekend,
                    "Discount increased price: " + sample);
            assertTrue(weekend >= weekday && groupWeekend >= groupWeekday,
                    "Weekend reduced price: " + sample);
        }
        System.out.printf("Property search: seed=%d, samples=%d, properties=3%n", SEED, SAMPLES);
    }
}

package com.example;


import java.util.Map;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;
import org.kie.kogito.process.Process;
import org.kie.kogito.process.ProcessInstance;
import jakarta.inject.Inject;
import static org.assertj.core.api.Assertions.assertThat;
import org.kie.kogito.Model;

@QuarkusTest
public class CheckoutProcessTest {
    
    
    @Inject
    Process<? extends Model> checkout_process;

    @Test
    public void testCheckoutFlow() {
        // buat model baru
        Model model = checkout_process.createModel();
        model.fromMap(Map.of(
            "cartId", "CART123",
            "userId", "USER001"
        ));

        ProcessInstance<?> instance = checkout_process.createInstance(model);
        instance.start();

        assertThat(instance.status()).isEqualTo(ProcessInstance.STATE_COMPLETED);
        System.out.println("✅ Checkout process completed successfully!");
    }
    
}

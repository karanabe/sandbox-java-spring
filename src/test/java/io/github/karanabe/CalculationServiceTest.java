package io.github.karanabe;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class CalculationServiceTest {

    private final CalculationService calculationService = new CalculationService();

    @Test
    void addsIntegers() {
        assertThat(calculationService.add(12, 30)).isEqualTo(42);
    }

    @Test
    void rejectsIntegerOverflow() {
        assertThatThrownBy(() -> calculationService.add(Integer.MAX_VALUE, 1))
                .isInstanceOf(ArithmeticException.class)
                .hasMessage("integer overflow");
    }
}

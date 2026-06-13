package io.github.karanabe;

import org.springframework.stereotype.Service;

@Service
public final class CalculationService {

    public int add(int left, int right) {
        return Math.addExact(left, right);
    }
}

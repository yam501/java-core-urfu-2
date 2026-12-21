package ru.arkhipov.MyRestService.service;

import org.junit.jupiter.api.Test;
import ru.arkhipov.MyRestService.model.Positions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AnnualBonusServiceImplTest {

    private final AnnualBonusServiceImpl service = new AnnualBonusServiceImpl();

    @Test
    void calculate() {
        Positions position = Positions.HR;
        double bonus = 2.0;
        int workDays = 243;
        double salary = 100000.00;

        double result = service.calculate(position, salary, bonus, workDays, 2026);

        double expected = 360493.8271604938;
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void calculateLeapYear() {
        Positions position = Positions.HR;
        double bonus = 2.0;
        int workDays = 243;
        double salary = 100000.00;

        double result = service.calculate(position, salary, bonus, workDays, 2024);

        double expected = 100000.00 * 2.0 * 366 * 1.2 / 243;
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void calculateQuarterlyForManager() {
        double result = service.calculateQuarterly(Positions.TL, 100000.00, 2.0);

        assertThat(result).isEqualTo(130000.0);
    }

    @Test
    void calculateQuarterlyForNotManagerThrows() {
        assertThatThrownBy(() -> service.calculateQuarterly(Positions.DEV, 100000.00, 2.0))
                .isInstanceOf(IllegalArgumentException.class);
    }
}

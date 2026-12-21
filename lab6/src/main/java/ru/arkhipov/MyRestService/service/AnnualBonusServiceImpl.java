package ru.arkhipov.MyRestService.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.arkhipov.MyRestService.model.Positions;

import java.time.Year;

@Slf4j
@Service
public class AnnualBonusServiceImpl implements AnnualBonusService {

    private static final int QUARTERS_IN_YEAR = 4;

    @Override
    public double calculate(Positions positions, double salary, double bonus, int workDays) {
        return calculate(positions, salary, bonus, workDays, Year.now().getValue());
    }

    @Override
    public double calculate(Positions positions, double salary, double bonus, int workDays, int year) {
        int daysInYear = Year.isLeap(year) ? 366 : 365;
        double result = salary * bonus * daysInYear * positions.getPositionCoefficient() / workDays;
        log.info("Annual bonus for {} (year {}, {} days): {}", positions, year, daysInYear, result);
        return result;
    }

    @Override
    public double calculateQuarterly(Positions positions, double salary, double bonus) {
        if (!positions.isManager()) {
            log.error("Quarterly bonus is available only for managers, position: {}", positions);
            throw new IllegalArgumentException("Квартальная премия доступна только для управленцев: " + positions);
        }
        double result = salary * bonus * positions.getPositionCoefficient() / QUARTERS_IN_YEAR;
        log.info("Quarterly bonus for {}: {}", positions, result);
        return result;
    }
}

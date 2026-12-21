package ru.arkhipov.MyRestService.service;

import ru.arkhipov.MyRestService.model.Positions;

public interface AnnualBonusService {

    double calculate(Positions positions, double salary, double bonus, int workDays);

    double calculate(Positions positions, double salary, double bonus, int workDays, int year);

    double calculateQuarterly(Positions positions, double salary, double bonus);
}

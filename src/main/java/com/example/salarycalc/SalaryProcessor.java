package com.example.salarycalc;

import com.example.salarycalc.model.SalaryRequest;
import com.example.salarycalc.model.SalaryResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;

@Configuration
public class SalaryProcessor {

    @Bean
    public Function<SalaryRequest, SalaryResponse> salaryCalculator() {
        return new Function<SalaryRequest, SalaryResponse>() {
            @Override
            public SalaryResponse apply(SalaryRequest request) {
                double bonus = request.getBaseSalary() * (request.getBonusPercentage() / 100.0);
                double totalSalary = request.getBaseSalary() + bonus;
                return new SalaryResponse(request.getEmployeeId(), totalSalary);
            }
        };
    }
}

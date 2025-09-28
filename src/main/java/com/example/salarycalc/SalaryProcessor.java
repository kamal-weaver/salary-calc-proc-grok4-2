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
        return request -> {
            double totalSalary = request.getBaseSalary() + request.getBonus();
            return new SalaryResponse(request.getEmployeeId(), totalSalary);
        };
    }

}
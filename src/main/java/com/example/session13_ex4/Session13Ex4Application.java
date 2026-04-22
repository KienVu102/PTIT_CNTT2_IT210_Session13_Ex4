package com.example.session13_ex4;

import com.pharmacy.repository.MedicineRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication(scanBasePackages = {"com.example", "com.pharmacy"})
public class Session13Ex4Application {

    public static void main(String[] args) {
        SpringApplication.run(Session13Ex4Application.class, args);
    }

    @Bean
    public CommandLineRunner runTest(MedicineRepository repo) {
        return args -> {
            System.out.println("--- THỰC THI TRUY VẤN HQL ---");
            repo.findExpiredMedicines().forEach(m ->
                    System.out.println("Hết hạn: " + m.getName() + " [" + m.getExpiryDate() + "]")
            );
        };
    }
}
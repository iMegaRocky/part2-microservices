package ma.fs.customerservice;

import ma.fs.customerservice.entities.Customer;
import ma.fs.customerservice.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
        return args -> {
            customerRepository.save(Customer.builder()
                    .firstName("Mohamed")
                    .lastName("Alami")
                    .email("mohamed.alami@gmail.com")
                    .build());

            customerRepository.save(Customer.builder()
                    .firstName("Imane")
                    .lastName("El Fassi")
                    .email("imane.elfassi@gmail.com")
                    .build());

            customerRepository.save(Customer.builder()
                    .firstName("Yassine")
                    .lastName("Bennani")
                    .email("yassine.bennani@gmail.com")
                    .build());
        };
    }
}
package cryptoconversion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"util.exceptions", "cryptoconversion"})
@EnableFeignClients(basePackages = {"api.proxies"})
public class CryptoConversionServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CryptoConversionServiceApplication.class, args);
	}

}

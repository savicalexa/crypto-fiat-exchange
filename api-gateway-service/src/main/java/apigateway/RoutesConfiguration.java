package apigateway;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RoutesConfiguration {
	private static final Logger logger = LogManager.getLogger(RoutesConfiguration.class);
	
	@Bean
	RouteLocator gatewayRouting(RouteLocatorBuilder builder) {
		logger.info("gatewayRouting() -> Configuring routes.");
		return builder.routes().route(p -> p.path("/currency-exchange/**").uri("lb://currency-exchange-service"))
				.route(p -> p.path("/currency-conversion/**").uri("lb://currency-conversion-service"))
				
				.route(p -> p.path("/crypto-exchange-service/**").uri("lb://crypto-exchange-service"))
				
				.route(p -> p.path("/bank-service/**").uri("lb://bank-service"))
				
				.route(p -> p.path("/crypto-wallet/**").uri("lb://crypto-wallet-service"))
				
				.route(p -> p.path("/crypto-conversion/**").uri("lb://crypto-conversion-service"))
				
				.route(p -> p.path("/trade-service/**").uri("lb://trade-service"))
				.route(p -> p.path("/users/**").uri("lb://user-service"))
				.build();
	}
}

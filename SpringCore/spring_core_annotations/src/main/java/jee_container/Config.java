package jee_container;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration

// for multiple packages 
// @ComponentScan(basePackages = {"jee_container", "jee_container"})
@ComponentScan(basePackages = "jee_container")
public class Config {

}

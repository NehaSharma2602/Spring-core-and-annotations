package value_propertysource_annotation;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "value_propertysource_annotation")
@PropertySource("config.properties")
public class MyPropertyConfig {

}

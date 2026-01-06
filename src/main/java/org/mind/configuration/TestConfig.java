package org.mind.configuration;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

// @Configuration  -> he je aahe bean as a configuration mhanun treat kar t i.e. like a XML 
// file sarkh treat kar t or call an bean of a scan class or object refernece 
@Configuration 
// saglya pakages madhun bean scan kar t i.e. kon tya class che bean , object create zale te 
@ComponentScan(basePackages= {"org.mind"})
public class TestConfig {

}

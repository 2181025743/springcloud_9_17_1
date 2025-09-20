package yx.consume_nacos_8002;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("yx.consume_nacos_8002.mapper")
public class ConsumeNacos8002Application {
    public static void main(String[] args) {
        SpringApplication.run(ConsumeNacos8002Application.class, args);
    }
}
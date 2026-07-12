package cn.edu.aqnu.springai_day02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringaiDay02Application {
    //程序入口
    public static void main(String[] args) {
        System.out.println("-------------------------------->" + System.getenv("QWEN_API_KEY"));
        SpringApplication.run(SpringaiDay02Application.class, args);
    }
}

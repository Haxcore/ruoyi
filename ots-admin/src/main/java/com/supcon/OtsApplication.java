package com.supcon;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.metrics.buffering.BufferingApplicationStartup;

/**
 * 启动程序
 *
 * @author 3362
 */

@SpringBootApplication
public class OtsApplication {

        public static void main(String[] args) {
            SpringApplication application = new SpringApplication(OtsApplication.class);
            application.setApplicationStartup(new BufferingApplicationStartup(2048));
            application.run(args);
            System.out.println("(♥◠‿◠)ﾉﾞ  supcon-ots 启动成功   ლ(´ڡ`ლ)ﾞ");
        }

}

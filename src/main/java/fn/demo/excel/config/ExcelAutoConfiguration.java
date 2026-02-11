package fn.demo.excel.config;

import fn.demo.excel.core.ExcelExportFactory;
import fn.demo.excel.core.ExcelExporter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// 自动配置类，如果需要制作成 Spring Boot Starter 可以使用
@Configuration
@RequiredArgsConstructor
public class ExcelAutoConfiguration {
    // @Bean
    // public ExcelExportFactory excelExportFactory(MessageSource messageSource) {
    //     return new ExcelExportFactory(messageSource);
    // }
    //
    // @Bean
    // public ExcelExporter excelExporter(ExcelExportFactory excelExportFactory) {
    //     return new ExcelExporter(excelExportFactory);
    // }
}

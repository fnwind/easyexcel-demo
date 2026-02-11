package fn.demo.excel.demo;

import fn.demo.excel.core.ExcelExporter;
import fn.demo.excel.core.ExportOptions;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.print.attribute.standard.PrinterURI;
import java.nio.file.Path;
import java.util.Locale;

/**
 * @author chenshoufeng
 * @since 2026/2/11 下午1:38
 **/
@RestController
@RequestMapping("/api/excel")
@RequiredArgsConstructor
public class ExcelController {
    private final ExcelExporter excelExporter;
    private final MessageSource messageSource;

    // 示例：从浏览器下载
    @GetMapping("/download")
    public void export(HttpServletResponse response) {
        // 本例中导出的文件名，Sheet 名称无任何封装
        // 需自行根据请求的区域生成或提供固定值
        Locale locale = LocaleContextHolder.getLocale();
        String filename = messageSource.getMessage("excel.demo.filename", null, locale);
        String sheetName = messageSource.getMessage("excel.demo.sheet-name", null, locale);

        excelExporter.exportToWeb(response, ExcelData.class, ExcelData.createTestData(), filename, sheetName);
    }

    // 示例：导出多个 Sheet 页到本地文件系统
    @GetMapping("/export")
    public void export() {
        String filename = "d:/demo.xlsx";

        // 导出附加选项，不传递则使用默认选项
        ExportOptions options = ExportOptions.builder()
                .autoWidth(true)
                .i18n(true)
                .locale(Locale.ENGLISH)
                .build();

        // headClass 可以传递，也可以不传递会自动从数据中获取
        // 但如果数据为空则必须传递 headClass
        excelExporter.exportToFile(Path.of(filename), sheetCollector -> {
            sheetCollector.add("user-1", ExcelData.class, ExcelData.createTestData());
            sheetCollector.add("user-2", ExcelData.class, ExcelData.createTestData());
        }, options);
    }
}

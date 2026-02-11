package fn.demo.excel.core;

import fn.demo.excel.model.SheetCollector;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

@Component
@RequiredArgsConstructor
public class ExcelExporter {
    private final ExcelExportFactory exportFactory;

    public <T> void exportToWeb(HttpServletResponse response,
                                List<T> data, String filename, String sheetName) {
        exportToWeb(response, resolveHeadClass(data), data, filename, sheetName, null);
    }

    public <T> void exportToWeb(HttpServletResponse response,
                                List<T> data, String filename, String sheetName,
                                ExportOptions options) {
        exportToWeb(response, resolveHeadClass(data), data, filename, sheetName, options);
    }

    public <T> void exportToWeb(HttpServletResponse response,
                                Class<T> headClass, List<T> data, String filename, String sheetName) {
        exportToWeb(response, headClass, data, filename, sheetName, null);
    }

    public <T> void exportToWeb(HttpServletResponse response,
                                Class<T> headClass, List<T> data, String filename, String sheetName,
                                ExportOptions options) {
        Objects.requireNonNull(headClass, "headClass must not be null");

        prepareResponse(response, filename);

        try (OutputStream os = response.getOutputStream()) {
            exportFactory.write(os, headClass, data, sheetName, options);
        } catch (IOException e) {
            throw new RuntimeException("Excel export to web failed", e);
        }
    }

    public void exportToWeb(
            HttpServletResponse response,
            String filename,
            Consumer<SheetCollector> sheetConsumer
    ) {
        exportToWeb(response, filename, sheetConsumer, null);
    }

    public void exportToWeb(
            HttpServletResponse response,
            String filename,
            Consumer<SheetCollector> sheetConsumer,
            ExportOptions options
    ) {
        prepareResponse(response, filename);

        SheetCollector collector = new SheetCollector();
        sheetConsumer.accept(collector);

        if (collector.getSheets().isEmpty()) {
            throw new IllegalArgumentException("No sheets defined for export");
        }

        try (OutputStream os = response.getOutputStream()) {
            exportFactory.write(os, collector.getSheets(), options);
        } catch (IOException e) {
            throw new RuntimeException("Excel multi-sheet export failed", e);
        }
    }

    public <T> void exportToFile(List<T> data, Path filePath, String sheetName) {
        exportToFile(resolveHeadClass(data), data, filePath, sheetName, null);
    }

    public <T> void exportToFile(List<T> data, Path filePath, String sheetName,
                                 ExportOptions options) {
        exportToFile(resolveHeadClass(data), data, filePath, sheetName, options);
    }

    public <T> void exportToFile(Class<T> headClass,
                                 List<T> data, Path filePath, String sheetName) {
        exportToFile(headClass, data, filePath, sheetName, null);
    }

    public <T> void exportToFile(Class<T> headClass,
                                 List<T> data, Path filePath, String sheetName,
                                 ExportOptions options) {
        Objects.requireNonNull(headClass, "headClass must not be null");

        try {
            Path parent = filePath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }

            try (OutputStream os = Files.newOutputStream(filePath)) {
                exportFactory.write(os, headClass, data, sheetName, options);
            }
        } catch (IOException e) {
            throw new RuntimeException("Excel export to file failed: " + filePath, e);
        }
    }

    public void exportToFile(Path filePath, Consumer<SheetCollector> sheetConsumer) {
        exportToFile(filePath, sheetConsumer, null);
    }

    public void exportToFile(Path filePath, Consumer<SheetCollector> sheetConsumer,
                             ExportOptions options) {
        SheetCollector collector = new SheetCollector();
        sheetConsumer.accept(collector);

        if (collector.getSheets().isEmpty()) {
            throw new IllegalArgumentException("No sheets defined for export");
        }

        try {
            Path parent = filePath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }

            try (OutputStream os = Files.newOutputStream(filePath)) {
                exportFactory.write(os, collector.getSheets(), options);
            }
        } catch (IOException e) {
            throw new RuntimeException("Excel multi-sheet export failed: " + filePath, e);
        }
    }

    private void prepareResponse(HttpServletResponse response, String filename) {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("UTF-8");

        String encoded = URLEncoder.encode(filename, StandardCharsets.UTF_8);
        response.setHeader("Content-Disposition", "attachment;filename*=UTF-8''" + encoded);
    }

    @SuppressWarnings("unchecked")
    private <T> Class<T> resolveHeadClass(List<T> data) {
        if (data == null || data.isEmpty()) {
            throw new IllegalArgumentException("Cannot resolve head class from empty export data. Please specify headClass explicitly.");
        }
        return (Class<T>) data.getFirst().getClass();
    }
}

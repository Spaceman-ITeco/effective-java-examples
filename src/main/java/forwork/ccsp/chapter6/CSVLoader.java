package forwork.ccsp.chapter6;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Загружает CSV-файл, в котором каждая строка — один DataPoint,
 * а столбцы — числовые координаты в пространстве признаков.
 */
public final class CSVLoader {

    private CSVLoader() {}

    /**
     * Загружает CSV целиком.
     *
     * @param path        путь к файлу
     * @param hasHeader   true, если первая строка — заголовок (будет пропущена)
     * @param delimiter   разделитель, обычно "," или ";"
     * @return список DataPoint в порядке строк файла
     * @throws IOException при проблемах чтения
     * @throws NumberFormatException при нечисловых данных
     */
    public static List<DataPoint> load(Path path,
                                       boolean hasHeader,
                                       String delimiter) throws IOException {
        List<DataPoint> result = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                // Пропускаем заголовок
                if (firstLine && hasHeader) {
                    firstLine = false;
                    continue;
                }
                firstLine = false;

                // Пропускаем пустые строки
                if (line.isBlank()) continue;

                List<Double> values = parseLine(line, delimiter);
                if (values.isEmpty()) continue;

                result.add(new DataPoint(values));
            }
        }
        return result;
    }

    /** Удобные перегрузки. */
    public static List<DataPoint> load(Path path) throws IOException {
        return load(path, true, ",");
    }

    public static List<DataPoint> load(Path path, boolean hasHeader) throws IOException {
        return load(path, hasHeader, ",");
    }

    /** Удобно для ресурсов в classpath (например, из тестов). */
    public static List<DataPoint> loadFromClasspath(String resource,
                                                    boolean hasHeader,
                                                    String delimiter) throws IOException {
        var url = CSVLoader.class.getClassLoader().getResource(resource);
        if (url == null) {
            throw new IOException("Ресурс не найден: " + resource);
        }
        try (var in = url.openStream()) {
            Path tmp = Files.createTempFile("csv-loader", ".csv");
            Files.copy(in, tmp, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            try {
                return load(tmp, hasHeader, delimiter);
            } finally {
                Files.deleteIfExists(tmp);
            }
        }
    }

    // ---------- Парсинг строки ----------

    /**
     * Разбирает одну CSV-строку в список Double.
     * Поддерживает пробелы вокруг значений, пустые значения игнорирует.
     */
    private static List<Double> parseLine(String line, String delimiter) {
        String[] parts = line.split(java.util.regex.Pattern.quote(delimiter), -1);
        List<Double> values = new ArrayList<>(parts.length);

        for (String part : parts) {
            String trimmed = part.trim();
            if (trimmed.isEmpty()) continue;      // пропускаем "пустые" ячейки
            values.add(Double.parseDouble(trimmed));
        }
        return values;
    }
}

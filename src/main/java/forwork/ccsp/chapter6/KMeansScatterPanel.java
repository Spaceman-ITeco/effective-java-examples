package forwork.ccsp.chapter6;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Random;

/**
 * Окно с диаграммой разброса результатов KMeans.
 * Каждый кластер — своим цветом, центроиды — крупными крестиками.
 */
public class KMeansScatterPanel extends JPanel {

    /** Палитра для кластеров. Легко расширяется. */
    private static final Color[] CLUSTER_COLORS = {
            new Color(0xE63946),   // красный
            new Color(0x457B9D),   // синий
            new Color(0x2A9D8F),   // зелёный
            new Color(0xF4A261),   // оранжевый
            new Color(0x9B5DE5),   // фиолетовый
            new Color(0xE9C46A),   // жёлтый
            new Color(0x06D6A0),   // изумрудный
            new Color(0xEF476F),   // розовый
            new Color(0x118AB2),   // тёмно-синий
            new Color(0x073B4C),   // почти чёрный
    };

    private final List<DataPoint> points;
    private final int[] assignments;
    private final List<DataPoint> centroids;

    private final double minX, maxX, minY, maxY;

    private static final int PADDING = 40;

    public KMeansScatterPanel(KMeans kmeans) {
        this.points = kmeans.points;
        this.assignments = kmeans.assignments;
        this.centroids = kmeans.centroids;

        // Границы по данным (плюс центроиды — они могут вылезать за пределы)
        double minX = Double.MAX_VALUE, maxX = -Double.MAX_VALUE;
        double minY = Double.MAX_VALUE, maxY = -Double.MAX_VALUE;

        for (DataPoint p : points) {
            minX = Math.min(minX, p.dimensions.get(0));
            maxX = Math.max(maxX, p.dimensions.get(0));
            minY = Math.min(minY, p.dimensions.get(1));
            maxY = Math.max(maxY, p.dimensions.get(1));
        }
        for (DataPoint c : centroids) {
            minX = Math.min(minX, c.dimensions.get(0));
            maxX = Math.max(maxX, c.dimensions.get(0));
            minY = Math.min(minY, c.dimensions.get(1));
            maxY = Math.max(maxY, c.dimensions.get(1));
        }

        // Немного раздвигаем границы, чтобы точки не липли к краю
        double marginX = (maxX - minX) * 0.05 + 1e-9;
        double marginY = (maxY - minY) * 0.05 + 1e-9;
        this.minX = minX - marginX;
        this.maxX = maxX + marginX;
        this.minY = minY - marginY;
        this.maxY = maxY + marginY;

        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();
        int plotW = w - 2 * PADDING;
        int plotH = h - 2 * PADDING;

        // 1. Оси
        g2.setColor(Color.LIGHT_GRAY);
        g2.drawRect(PADDING, PADDING, plotW, plotH);

        // 2. Метки осей
        g2.setColor(Color.DARK_GRAY);
        g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
        for (int i = 0; i <= 5; i++) {
            double xVal = minX + (maxX - minX) * i / 5.0;
            double yVal = minY + (maxY - minY) * i / 5.0;

            int xPix = PADDING + (int) (plotW * i / 5.0);
            int yPix = PADDING + plotH - (int) (plotH * i / 5.0);

            g2.drawLine(xPix, PADDING + plotH, xPix, PADDING + plotH + 4);
            g2.drawLine(PADDING - 4, yPix, PADDING, yPix);

            String xs = String.format("%.2f", xVal);
            String ys = String.format("%.2f", yVal);
            g2.drawString(xs, xPix - g2.getFontMetrics().stringWidth(xs) / 2,
                    PADDING + plotH + 18);
            g2.drawString(ys, PADDING - g2.getFontMetrics().stringWidth(ys) - 6,
                    yPix + 4);
        }

        // 3. Точки
        for (int i = 0; i < points.size(); i++) {
            DataPoint p = points.get(i);
            int px = toPixelX(p.dimensions.get(0), plotW);
            int py = toPixelY(p.dimensions.get(1), plotH);

            Color color = CLUSTER_COLORS[assignments[i] % CLUSTER_COLORS.length];
            g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 180));
            g2.fillOval(px - 4, py - 4, 8, 8);

            g2.setColor(color.darker());
            g2.drawOval(px - 4, py - 4, 8, 8);
        }

        // 4. Центроиды — крупные крестики в цвете кластера
        for (int c = 0; c < centroids.size(); c++) {
            DataPoint center = centroids.get(c);
            int cx = toPixelX(center.dimensions.get(0), plotW);
            int cy = toPixelY(center.dimensions.get(1), plotH);

            Color color = CLUSTER_COLORS[c % CLUSTER_COLORS.length];
            g2.setColor(color);
            g2.setStroke(new BasicStroke(3f));
            g2.drawLine(cx - 10, cy, cx + 10, cy);
            g2.drawLine(cx, cy - 10, cx, cy + 10);

            g2.setColor(Color.WHITE);
            g2.fillOval(cx - 3, cy - 3, 6, 6);
            g2.setColor(color.darker());
            g2.drawOval(cx - 3, cy - 3, 6, 6);
            g2.setStroke(new BasicStroke(1f));
        }

        // 5. Легенда
        g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        int legendX = PADDING + 8;
        int legendY = PADDING + 8;
        for (int c = 0; c < centroids.size(); c++) {
            Color color = CLUSTER_COLORS[c % CLUSTER_COLORS.length];
            g2.setColor(color);
            g2.fillOval(legendX, legendY + c * 18, 10, 10);
            g2.setColor(Color.BLACK);
            int count = countInCluster(c);
            g2.drawString("Кластер " + c + " (" + count + " точек)",
                    legendX + 16, legendY + c * 18 + 10);
        }
    }

    private int countInCluster(int c) {
        int n = 0;
        for (int a : assignments) if (a == c) n++;
        return n;
    }

    private int toPixelX(double value, int plotW) {
        return PADDING + (int) (plotW * (value - minX) / (maxX - minX));
    }

    private int toPixelY(double value, int plotH) {
        return PADDING + plotH - (int) (plotH * (value - minY) / (maxY - minY));
    }

    // ---------- Фабрика: окно с диаграммой ----------

    /**
     * Создаёт и показывает окно с диаграммой разброса для произвольного запуска KMeans.
     */
    public static JFrame showScatter(KMeans kmeans, String title) {
        JFrame frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setContentPane(new KMeansScatterPanel(kmeans));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        return frame;
    }

    // ---------- Демонстрация ----------

    public static void main(String[] args) {
        // 1. Генерируем 2D-данные: три «облака» точек
        Random rng = new Random(42);
        var points = new java.util.ArrayList<DataPoint>();
        for (int i = 0; i < 60; i++) points.add(new DataPoint(List.of(
                rng.nextGaussian() * 1.0 + 2, rng.nextGaussian() * 1.0 + 2)));
        for (int i = 0; i < 60; i++) points.add(new DataPoint(List.of(
                rng.nextGaussian() * 1.2 + 7, rng.nextGaussian() * 1.2 + 5)));
        for (int i = 0; i < 60; i++) points.add(new DataPoint(List.of(
                rng.nextGaussian() * 0.8 + 5, rng.nextGaussian() * 0.8 + 9)));

        // 2. Запускаем KMeans
        KMeans kmeans = new KMeans(points, 3, rng);

        // 3. Показываем результат
        SwingUtilities.invokeLater(() ->
                showScatter(kmeans, "KMeans: 3 кластера"));
    }
}

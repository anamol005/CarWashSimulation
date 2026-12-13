package simu.view;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

/** Draws a donut chart showing the number of cars in each package. */
public class PackageChart extends Canvas {
    private int[] counts = {0, 0, 0};
    private final Color[] colors = {
            Color.web("#0B3D78"), Color.web("#0878D8"), Color.web("#55B8F5")
    };

    public PackageChart() {
        super(125, 125);
        draw();
    }

    /** Updates the package counts and redraws the chart. */
    public void setCounts(int[] values) {
        counts = values.clone();
        draw();
    }

    private void draw() {
        GraphicsContext gc = getGraphicsContext2D();
        gc.clearRect(0, 0, getWidth(), getHeight());

        int total = counts[0] + counts[1] + counts[2];
        double start = -90;
        if (total == 0) {
            gc.setFill(Color.web("#E5EDF5"));
            gc.fillOval(8, 8, 109, 109);
        } else {
            for (int i = 0; i < 3; i++) {
                double angle = counts[i] * 360.0 / total;
                gc.setFill(colors[i]);
                gc.fillArc(8, 8, 109, 109, start, angle, javafx.scene.shape.ArcType.ROUND);
                start += angle;
            }
        }

        gc.setFill(Color.WHITE);
        gc.fillOval(34, 34, 57, 57);
        gc.setFill(Color.web("#102F54"));
        gc.setFont(Font.font("Arial", 18));
        gc.fillText(String.valueOf(total), 53, 58);
        gc.setFont(Font.font("Arial", 10));
        gc.fillText("Cars", 51, 72);
    }
}

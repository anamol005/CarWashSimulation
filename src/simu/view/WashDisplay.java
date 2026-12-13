
package simu.view;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class WashDisplay extends Canvas {

    private GraphicsContext gc;

    private String[] names = {
            "Payment", "Washing", "Interior Cleaning", "Waxing"
    };

    private Color navy = Color.web("#123F70");
    private Color[] carColors = {
            Color.web("#0785D8"),
            Color.web("#E53935"),
            Color.web("#F5B82E"),
            Color.web("#16A765"),
            Color.web("#8956C8")
    };

    public WashDisplay() {
        super(900, 355);
        gc = getGraphicsContext2D();
        draw(0, new int[4], new boolean[4], 0);
    }

    public void draw(double time, int[] queues, boolean[] busy, int count) {

        // Background
        gc.setFill(Color.web("#E8F4FC"));
        gc.fillRect(0, 0, 900, 355);

        gc.setFill(Color.web("#D6EAF8"));
        gc.fillRect(0, 0, 900, 245);

        // Building
        gc.setFill(Color.web("#A7C6DF"));
        gc.fillRoundRect(155, 44, 610, 205, 10, 10);

        gc.setFill(Color.web("#F9FCFF"));
        gc.fillRect(165, 55, 590, 185);

        // Car wash sign
        gc.setFill(navy);
        gc.fillRoundRect(350, 16, 200, 55, 15, 15);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", 23));
        gc.fillText("CAR WASH", 385, 51);

        // Roof
        gc.setFill(Color.web("#47718F"));
        gc.fillRoundRect(145, 66, 610, 12, 4, 4);

        // Road
        gc.setFill(Color.web("#536A7C"));
        gc.fillRect(0, 245, 900, 65);

        gc.setStroke(Color.WHITE);
        gc.setLineWidth(3);

        for (int x = 20; x < 890; x += 65) {
            gc.strokeLine(x, 281, x + 35, 281);
        }

        // Waiting cars outside
        for (int i = 0; i < Math.min(queues[0], 3); i++) {
            drawCar(18 + i * 42, 185, 0.48, i);
        }

        // Draw all four service bays first
        for (int i = 0; i < 4; i++) {
            drawBay(i, queues[i], busy[i]);
        }

        // Draw arrows AFTER the bays so they remain visible
        for (int i = 0; i < 3; i++) {
            drawArrow(298 + i * 145, 169);
        }

        // Footer
        gc.setFill(Color.web("#EAF3FA"));
        gc.fillRect(0, 310, 900, 45);

        gc.setStroke(Color.web("#C6D7E8"));
        gc.setLineWidth(1);
        gc.strokeLine(0, 310, 900, 310);

        gc.setFill(Color.web("#173A5E"));
        gc.setFont(Font.font("Arial", 13));

        gc.fillText(
                "Simulation time: " + String.format("%.1f", time)
                        + " min     |     Cars finished: " + count,
                18, 337
        );
    }

    // Draw a clear arrow between two service bays
    private void drawArrow(double x, double y) {

        gc.setFill(Color.web("#123F70"));

        double[] arrowX = {
                x, x + 10, x + 10, x + 19,
                x + 10, x + 10, x
        };

        double[] arrowY = {
                y - 5, y - 5, y - 11, y,
                y + 11, y + 5, y + 5
        };

        gc.fillPolygon(arrowX, arrowY, arrowX.length);
    }

    private void drawBay(int index, int waiting, boolean busy) {

        double x = 175 + index * 145;
        double width = 122;

        // Bay shadow
        gc.setFill(Color.web("#B6C9D9"));
        gc.fillRoundRect(x + 2, 94, width, 145, 7, 7);

        // Bay background
        gc.setFill(Color.WHITE);
        gc.fillRoundRect(x, 91, width, 145, 7, 7);

        // Bay heading
        gc.setFill(navy);
        gc.fillRoundRect(x + 3, 94, width - 6, 34, 6, 6);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", index == 2 ? 11 : 13));
        gc.fillText(names[index], x + 9, 116);

        // Service floor
        gc.setFill(Color.web("#DCE7F0"));
        gc.fillRoundRect(x + 9, 139, width - 18, 59, 4, 4);

        // Washing brushes
        if (index == 1 && busy) {

            gc.setFill(Color.web("#168BE0"));
            gc.fillRoundRect(x + 12, 139, 10, 48, 5, 5);
            gc.fillRoundRect(x + width - 22, 139, 10, 48, 5, 5);

            gc.setStroke(Color.web("#75C8F5"));
            gc.setLineWidth(2);

            for (int line = 0; line < 5; line++) {

                gc.strokeLine(
                        x + 13, 145 + line * 8,
                        x + 21, 151 + line * 8
                );

                gc.strokeLine(
                        x + width - 21, 145 + line * 8,
                        x + width - 13, 151 + line * 8
                );
            }
        }

        // Floor edge
        gc.setFill(Color.web("#9EABB7"));
        gc.fillRect(x + 9, 187, width - 18, 7);

        if (busy) {

            gc.setFill(Color.web("#148B45"));
            gc.fillOval(x + 10, 205, 9, 9);

            gc.setFill(Color.web("#24394C"));
            gc.setFont(Font.font("Arial", 11));
            gc.fillText("In service", x + 24, 214);

            // Different colour for each service bay
            drawCar(x + 28, 160, 0.88, index);

        } else {

            gc.setFill(Color.web("#77899A"));
            gc.fillOval(x + 10, 205, 9, 9);

            gc.setFill(Color.web("#24394C"));
            gc.setFont(Font.font("Arial", 11));
            gc.fillText("Available", x + 24, 214);

            gc.setFill(Color.web("#385467"));
            gc.setFont(Font.font("Arial", 10));
            gc.fillText("Empty bay", x + 34, 169);
        }

        // Waiting count
        gc.setFill(Color.web("#385467"));
        gc.setFont(Font.font("Arial", 11));
        gc.fillText("Waiting: " + waiting, x + 9, 229);
    }

    private void drawCar(double x, double y, double scale, int colorIndex) {

        Color carColor = carColors[colorIndex % carColors.length];

        // Shadow
        gc.setFill(Color.web("#AABBC8"));
        gc.fillOval(
                x + 5 * scale,
                y + 23 * scale,
                66 * scale,
                7 * scale
        );

        // Wheels
        gc.setFill(Color.web("#263746"));

        gc.fillOval(
                x + 10 * scale, y + 17 * scale,
                15 * scale, 15 * scale
        );

        gc.fillOval(
                x + 48 * scale, y + 17 * scale,
                15 * scale, 15 * scale
        );

        // Wheel centres
        gc.setFill(Color.web("#DCE7EF"));

        gc.fillOval(
                x + 14 * scale, y + 21 * scale,
                7 * scale, 7 * scale
        );

        gc.fillOval(
                x + 52 * scale, y + 21 * scale,
                7 * scale, 7 * scale
        );

        // Sports car body
        double[] bodyX = {
                x,
                x + 5 * scale,
                x + 14 * scale,
                x + 22 * scale,
                x + 47 * scale,
                x + 58 * scale,
                x + 68 * scale,
                x + 68 * scale,
                x
        };

        double[] bodyY = {
                y + 17 * scale,
                y + 10 * scale,
                y + 8 * scale,
                y + 1 * scale,
                y + 1 * scale,
                y + 10 * scale,
                y + 13 * scale,
                y + 22 * scale,
                y + 22 * scale
        };

        gc.setFill(carColor);
        gc.fillPolygon(bodyX, bodyY, bodyX.length);

        // Windows
        gc.setFill(Color.web("#BFEAFF"));

        double[] windowX = {
                x + 22 * scale,
                x + 28 * scale,
                x + 43 * scale,
                x + 48 * scale
        };

        double[] windowY = {
                y + 3 * scale,
                y - 5 * scale,
                y - 5 * scale,
                y + 3 * scale
        };

        gc.fillPolygon(windowX, windowY, windowX.length);

        // Headlight
        gc.setFill(Color.WHITE);
        gc.fillRoundRect(
                x + 62 * scale,
                y + 13 * scale,
                5 * scale,
                3 * scale,
                2 * scale,
                2 * scale
        );

        // Front bumper
        gc.setFill(Color.web("#075A9B"));
        gc.fillRoundRect(
                x + 3 * scale,
                y + 20 * scale,
                60 * scale,
                3 * scale,
                2 * scale,
                2 * scale
        );
    }
}

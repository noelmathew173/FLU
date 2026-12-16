
package edu.sdmesa.cisc191;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Dimension;
/**
 * Lead Author(s):
 * @author Noel Mathew
 * Resources:
 * https://docs.oracle.com/javase/tutorial/uiswing/painting/
 * https://docs.oracle.com/en/java/javase/25/docs/api/java.desktop/java/awt/Graphics2D.html
 * https://docs.oracle.com/javase/tutorial/2d/basic2d/?
 * https://www.youtube.com/watch?v=9wAOe62KBtM
 * https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/time/format/DateTimeFormatter.html?
 * ChatGPT link: https://chatgpt.com/c/6b1ef0bf-c510-83e8-874a-2f5ee0ed50d4
 * Responsibilities of interface:
 * - Creates all the Graphs.
 * - Other Contributers
 * - Dad(Helped me with some of the coding especially for the date validation)
 */
public class StatisticsGraphPanel extends JPanel
{
    private String title;
    private String[] labels;
    private int[] values;
    private boolean lineGraph;

    public StatisticsGraphPanel(String title, String[] labels,
                                int[] values, boolean lineGraph)
    {
        this.title = title;
        this.labels = labels;
        this.values = values;
        this.lineGraph = lineGraph;

        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(800, 280));
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 18));
        g2.drawString(title, 30, 30);

        if (values.length == 0)
        {
            g2.drawString("No data available", 30, 100);
        }
        else if (lineGraph)
        {
            drawLineGraph(g2);
        }
        else
        {
            drawBarGraph(g2);
        }

        g2.dispose();
    }

    private void drawBarGraph(Graphics2D g)
    {
        int max = 1;

        for (int value : values)
        {
            max = Math.max(max, value);
        }

        int left = 160;
        int availableWidth = Math.max(1, getWidth() - left - 90);
        int spacing = 55;

        for (int i = 0; i < values.length; i++)
        {
            int y = 60 + i * spacing;
            int width = (int) ((double) values[i] / max
                               * availableWidth);

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.PLAIN, 13));
            g.drawString(labels[i], 20, y + 20);

            g.setColor(new Color(65, 125, 210));
            g.fillRect(left, y, width, 30);

            g.setColor(Color.BLACK);
            g.drawString(String.valueOf(values[i]),
                         left + width + 10, y + 20);
        }
    }

    private void drawLineGraph(Graphics2D g)
    {
        int left = 70;
        int top = 55;
        int width = Math.max(1, getWidth() - 130);
        int height = 155;

        int max = 1;

        for (int value : values)
        {
            max = Math.max(max, value);
        }

        // Draw the X and Y axes
        g.setColor(Color.BLACK);
        g.drawLine(left, top, left, top + height);
        g.drawLine(left, top + height,
                   left + width, top + height);

        int previousX = 0;
        int previousY = 0;

        for (int i = 0; i < values.length; i++)
        {
            int x;

            if (values.length == 1)
            {
                x = left + width / 2;
            }
            else
            {
                x = left + i * width / (values.length - 1);
            }

            int y = top + height -
                    (int) ((double) values[i] / max * height);

            // Connect each point to the previous point
            if (i > 0)
            {
                g.setColor(new Color(65, 125, 210));
                g.drawLine(previousX, previousY, x, y);
            }

            // Draw a point for each date
            g.setColor(Color.RED);
            g.fillOval(x - 4, y - 4, 8, 8);

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.PLAIN, 11));

            // Display the number of cases
            g.drawString(String.valueOf(values[i]),
                         x - 5, Math.max(48, y - 10));

            // Show a selection of dates to prevent overlap
            int labelStep = Math.max(1, (values.length + 5) / 6);

            if (i % labelStep == 0 || i == values.length - 1)
            {
                String dateLabel = labels[i];

                if (dateLabel.length() >= 10)
                {
                    dateLabel = dateLabel.substring(5);
                }

                g.drawString(dateLabel, x - 15,
                             top + height + 20);
            }

            previousX = x;
            previousY = y;
        }

        g.drawString("Date Reported", left + width / 2 - 40,
                     top + height + 45);
    }
}

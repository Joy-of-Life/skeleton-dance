package com.skeletondance;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Skeleton Dance");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 600);
            BufferedImage img = null;
            try {
                java.net.URL imgUrl = Main.class.getResource("/images/Skeleton.png");
                if (imgUrl != null) {
                    img = ImageIO.read(imgUrl);
                }
            } catch (IOException ex) {
                // Image not found or failed to read - programmatic fallback
                ex.printStackTrace();
            }
            frame.add(new SkeletonPanel(img));
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
class SkeletonPanel extends JPanel implements ActionListener {
    private double t = 0;
    private final Timer timer;
    private final BufferedImage skeletonImage;

    SkeletonPanel(BufferedImage image) {
        this.skeletonImage = image;
        timer = new Timer(40, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        t += 0.12;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int cx = getWidth() / 2;
        int cy = getHeight() / 2;

        // If an image is provided, draw it centered and scaled. Otherwise, draw the programmatic skeleton.
        if (skeletonImage != null) {
            int iw = skeletonImage.getWidth();
            int ih = skeletonImage.getHeight();
            double scale = Math.min((getWidth() * 0.6) / iw, (getHeight() * 0.6) / ih);
            int w = (int) (iw * scale);
            int h = (int) (ih * scale);
            int x = (getWidth() - w) / 2;
            int y = (getHeight() - h) / 2;
            // gentle bob + slight rotation animation
            int bob = (int) (Math.sin(t) * 8);
            AffineTransform old = g2.getTransform();
            g2.translate(x + w / 2.0, y + h / 2.0 + bob);
            g2.rotate(Math.sin(t * 0.7) * 0.06);
            g2.drawImage(skeletonImage, -w / 2, -h / 2, w, h, null);
            g2.setTransform(old);
        } else {
            g2.setStroke(new BasicStroke(4));
            g2.setColor(Color.BLACK);

            // Skull
            g2.drawOval(cx - 20, cy - 120, 40, 40);

            // Neck/body
            g2.drawLine(cx, cy - 80, cx, cy - 30);

            // Hips
            g2.drawLine(cx, cy - 30, cx - 15, cy + 20);
            g2.drawLine(cx, cy - 30, cx + 15, cy + 20);

            // Arms (swinging)
            double armAngle = Math.sin(t) * 0.9;
            drawLimb(g2, cx, cy - 70, armAngle, 60);
            drawLimb(g2, cx, cy - 70, -armAngle, 60);

            // Legs (swinging)
            double legAngle = Math.sin(t * 0.9) * 0.7;
            drawLimb(g2, cx - 15, cy + 20, legAngle, 70);
            drawLimb(g2, cx + 15, cy + 20, -legAngle, 70);
        }
    }

    private void drawLimb(Graphics2D g2, int x, int y, double ang, int len) {
        int x2 = x + (int) (Math.sin(ang) * len);
        int y2 = y + (int) (Math.cos(ang) * len);
        g2.drawLine(x, y, x2, y2);

        // lower segment
        int x3 = x2 + (int) (Math.sin(ang * 1.2) * (len * 0.5));
        int y3 = y2 + (int) (Math.cos(ang * 1.2) * (len * 0.5));
        g2.drawLine(x2, y2, x3, y3);
    }
}

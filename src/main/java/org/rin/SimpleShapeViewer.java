package org.rin;

import com.jogamp.opengl.awt.GLCanvas;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

// Lớp chính cho ứng dụng OpenGL140925
public class SimpleShapeViewer {
    private JFrame frame;
    private GLCanvas canvas;
    private ShapeRenderer renderer;
    private JCheckBox borderCheck; // Biến thành viên để điều khiển hiển thị

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SimpleShapeViewer().createAndShowGUI());
    }

    // Khởi tạo giao diện
    private void createAndShowGUI() {
        frame = new JFrame("OpenGL140925"); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        renderer = new ShapeRenderer(); // Sử dụng renderer tách riêng
        canvas = renderer.createCanvas();

        addMouseListeners();

        frame.setLayout(new BorderLayout());
        frame.add(canvas, BorderLayout.CENTER);
        createToolbar();
        createMenu();

        frame.setVisible(true);
        new Timer(16, e -> canvas.repaint()).start();
    }

    // Xử lý xoay hình bằng chuột
    private void addMouseListeners() {
        final float[] prevX = new float[1];
        final float[] prevY = new float[1];

        canvas.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    prevX[0] = e.getX();
                    prevY[0] = e.getY();
                }
            }
        });

        canvas.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    int x = e.getX();
                    int y = e.getY();

                    float dx = (x - prevX[0]) * 0.5f;
                    float dy = (y - prevY[0]) * 0.5f;

                    renderer.rotateX += dy;
                    renderer.rotateY += dx;

                    prevX[0] = x;
                    prevY[0] = y;

                    canvas.repaint();
                }
            }
        });
    }

    // Tạo menu chọn hình
    private void createMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu2D = new JMenu("Hình 2D");
        addShapeItems(menu2D, new String[]{
            "Vuông", "Tròn", "Tam giác", "Chữ nhật", "Lục giác", "Ngũ giác", "Elip"
        }, "2D");
        JMenu menu3D = new JMenu("Hình 3D");
        addShapeItems(menu3D, new String[]{
            "Lập phương", "Cầu", "Kim tự tháp", "Trụ", "Nón", "Hộp chữ nhật"
        }, "3D");
        menuBar.add(menu2D);
        menuBar.add(menu3D);
        frame.setJMenuBar(menuBar);
    }

    // Tạo thanh công cụ chọn màu và viền
    private void createToolbar() {
        JToolBar toolbar = new JToolBar();
        toolbar.setFloatable(false);
        toolbar.setLayout(new FlowLayout(FlowLayout.LEFT));

        JLabel colorLabel = new JLabel("Chọn màu:");
        toolbar.add(colorLabel);

        String[] colors = {"Đỏ", "Lá", "Xanh", "Vàng", "Tím"};
        Color[] colorValues = {
                Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW, new Color(128, 0, 128)
        };

        for (int i = 0; i < colors.length; i++) {
            JButton colorButton = new JButton();
            colorButton.setPreferredSize(new Dimension(32, 32));
            colorButton.setBackground(colorValues[i]);
            colorButton.setOpaque(true);
            colorButton.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
            colorButton.setToolTipText(colors[i]);
            final Color color = colorValues[i];
            colorButton.addActionListener(e -> {
                renderer.setColor(
                        color.getRed() / 255.0f,
                        color.getGreen() / 255.0f,
                        color.getBlue() / 255.0f
                );
                canvas.repaint();
            });
            toolbar.add(colorButton);
        }

        borderCheck = new JCheckBox("Có viền");
        borderCheck.setSelected(true);
        borderCheck.setToolTipText("Bật/tắt viền cho hình 3D");
        borderCheck.addActionListener(e -> {
            renderer.setShowBorder(borderCheck.isSelected());
            canvas.repaint();
        });
        toolbar.add(Box.createHorizontalStrut(20));
        toolbar.add(borderCheck);
        borderCheck.setVisible(false); // Mặc định ẩn, chỉ hiện khi chọn hình 3D

        frame.add(toolbar, BorderLayout.NORTH);
    }

    // Thêm các item chọn hình vào menu
    private void addShapeItems(JMenu menu, String[] shapes, String type) {
        for (String shape : shapes) {
            JMenuItem item = new JMenuItem(shape);
            item.addActionListener(e -> {
                renderer.setCurrentShape(type + ":" + shape);
                // Ẩn nút viền nếu là hình 2D, hiện nếu là hình 3D
                if (borderCheck != null) {
                    borderCheck.setVisible("3D".equals(type));
                }
                canvas.repaint();
            });
            menu.add(item);
        }
    }
}
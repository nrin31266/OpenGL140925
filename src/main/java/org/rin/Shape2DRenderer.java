package org.rin;

import com.jogamp.opengl.GL2;

// Lớp chuyên vẽ các hình 2D
public class Shape2DRenderer {
    // Vẽ hình 2D đặc
    public void drawFilled(GL2 gl, String shape, float colorR, float colorG, float colorB) {
        gl.glColor3f(colorR, colorG, colorB);
        switch (shape) {
            case "Vuông":
                gl.glBegin(GL2.GL_QUADS);
                gl.glVertex2f(-0.4f, -0.4f);
                gl.glVertex2f(0.4f, -0.4f);
                gl.glVertex2f(0.4f, 0.4f);
                gl.glVertex2f(-0.4f, 0.4f);
                gl.glEnd();
                break;
            case "Tròn":
                gl.glBegin(GL2.GL_POLYGON);
                for (int i = 0; i < 60; i++) {
                    double angle = 2.0 * Math.PI * i / 60;
                    gl.glVertex2d(0.4 * Math.cos(angle), 0.4 * Math.sin(angle));
                }
                gl.glEnd();
                break;
            case "Tam giác":
                gl.glBegin(GL2.GL_TRIANGLES);
                gl.glVertex2f(0.0f, 0.45f);
                gl.glVertex2f(-0.4f, -0.4f);
                gl.glVertex2f(0.4f, -0.4f);
                gl.glEnd();
                break;
            case "Chữ nhật":
                gl.glBegin(GL2.GL_QUADS);
                gl.glVertex2f(-0.5f, -0.3f);
                gl.glVertex2f(0.5f, -0.3f);
                gl.glVertex2f(0.5f, 0.3f);
                gl.glVertex2f(-0.5f, 0.3f);
                gl.glEnd();
                break;
            case "Lục giác":
                gl.glBegin(GL2.GL_POLYGON);
                for (int i = 0; i < 6; i++) {
                    double angle = 2.0 * Math.PI * i / 6;
                    gl.glVertex2d(0.4 * Math.cos(angle), 0.4 * Math.sin(angle));
                }
                gl.glEnd();
                break;
            case "Ngũ giác":
                gl.glBegin(GL2.GL_POLYGON);
                for (int i = 0; i < 5; i++) {
                    double angle = 2.0 * Math.PI * i / 5;
                    gl.glVertex2d(0.4 * Math.cos(angle), 0.4 * Math.sin(angle));
                }
                gl.glEnd();
                break;
            case "Elip":
                gl.glBegin(GL2.GL_POLYGON);
                for (int i = 0; i < 60; i++) {
                    double angle = 2.0 * Math.PI * i / 60;
                    gl.glVertex2d(0.5 * Math.cos(angle), 0.3 * Math.sin(angle));
                }
                gl.glEnd();
                break;
        }
    }

    // Vẽ viền cho hình 2D
    public void drawBorder(GL2 gl, String shape) {
        gl.glColor3f(0.1f, 0.1f, 0.1f);
        gl.glLineWidth(2.0f);
        switch (shape) {
            case "Vuông":
                gl.glBegin(GL2.GL_LINES);
                gl.glVertex2f(-0.4f, -0.4f); gl.glVertex2f(0.4f, -0.4f);
                gl.glVertex2f(0.4f, -0.4f); gl.glVertex2f(0.4f, 0.4f);
                gl.glVertex2f(0.4f, 0.4f); gl.glVertex2f(-0.4f, 0.4f);
                gl.glVertex2f(-0.4f, 0.4f); gl.glVertex2f(-0.4f, -0.4f);
                gl.glEnd();
                break;
            case "Tròn":
                gl.glBegin(GL2.GL_LINE_LOOP);
                for (int i = 0; i < 60; i++) {
                    double angle = 2.0 * Math.PI * i / 60;
                    gl.glVertex2d(0.4 * Math.cos(angle), 0.4 * Math.sin(angle));
                }
                gl.glEnd();
                break;
            case "Tam giác":
                gl.glBegin(GL2.GL_LINE_LOOP);
                gl.glVertex2f(0.0f, 0.45f);
                gl.glVertex2f(-0.4f, -0.4f);
                gl.glVertex2f(0.4f, -0.4f);
                gl.glEnd();
                break;
            case "Chữ nhật":
                gl.glBegin(GL2.GL_LINE_LOOP);
                gl.glVertex2f(-0.5f, -0.3f);
                gl.glVertex2f(0.5f, -0.3f);
                gl.glVertex2f(0.5f, 0.3f);
                gl.glVertex2f(-0.5f, 0.3f);
                gl.glEnd();
                break;
            case "Lục giác":
                gl.glBegin(GL2.GL_LINE_LOOP);
                for (int i = 0; i < 6; i++) {
                    double angle = 2.0 * Math.PI * i / 6;
                    gl.glVertex2d(0.4 * Math.cos(angle), 0.4 * Math.sin(angle));
                }
                gl.glEnd();
                break;
            case "Ngũ giác":
                gl.glBegin(GL2.GL_LINE_LOOP);
                for (int i = 0; i < 5; i++) {
                    double angle = 2.0 * Math.PI * i / 5;
                    gl.glVertex2d(0.4 * Math.cos(angle), 0.4 * Math.sin(angle));
                }
                gl.glEnd();
                break;
            case "Elip":
                gl.glBegin(GL2.GL_LINE_LOOP);
                for (int i = 0; i < 60; i++) {
                    double angle = 2.0 * Math.PI * i / 60;
                    gl.glVertex2d(0.5 * Math.cos(angle), 0.3 * Math.sin(angle));
                }
                gl.glEnd();
                break;
        }
        gl.glLineWidth(1.0f);
    }
}

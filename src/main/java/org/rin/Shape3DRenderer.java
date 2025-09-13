package org.rin;

import com.jogamp.opengl.GL2;
import com.jogamp.opengl.util.gl2.GLUT;

// Lớp chuyên vẽ các hình 3D
public class Shape3DRenderer {
    // Vẽ hình 3D đặc
    public void drawFilled(GL2 gl, GLUT glut, String shape, float colorR, float colorG, float colorB) {
        gl.glColor3f(colorR, colorG, colorB);
        gl.glEnable(GL2.GL_POLYGON_OFFSET_FILL);
        gl.glPolygonOffset(1.0f, 1.0f);
        switch (shape) {
            case "Lập phương":
                glut.glutSolidCube(1.0f);
                break;
            case "Cầu":
                glut.glutSolidSphere(0.5, 30, 30);
                break;
            case "Kim tự tháp":
                drawPyramid(gl, false);
                break;
            case "Trụ":
                glut.glutSolidCylinder(0.4, 1.0, 30, 1);
                break;
            case "Nón":
                glut.glutSolidCone(0.4, 1.0, 30, 1);
                break;
            case "Hộp chữ nhật":
                drawBox(gl);
                break;
        }
        gl.glDisable(GL2.GL_POLYGON_OFFSET_FILL);
    }

    // Vẽ viền cho hình 3D
    public void drawBorder(GL2 gl, GLUT glut, String shape) {
        gl.glColor3f(0.1f, 0.1f, 0.1f);
        gl.glLineWidth(2.0f);
        switch (shape) {
            case "Lập phương":
                drawCubeWireframe(gl);
                break;
            case "Cầu":
                glut.glutWireSphere(0.5, 30, 30);
                break;
            case "Kim tự tháp":
                drawPyramid(gl, true);
                break;
            case "Trụ":
                glut.glutWireCylinder(0.4, 1.0, 30, 1);
                break;
            case "Nón":
                glut.glutWireCone(0.4, 1.0, 30, 1);
                break;
            case "Hộp chữ nhật":
                drawBoxWireframe(gl);
                break;
        }
        gl.glLineWidth(1.0f);
    }

    // Vẽ viền cho lập phương
    private void drawCubeWireframe(GL2 gl) {
        float s = 0.5f;
        float[][] v = {
            {-s, -s, -s}, {s, -s, -s}, {s, s, -s}, {-s, s, -s},
            {-s, -s, s}, {s, -s, s}, {s, s, s}, {-s, s, s}
        };
        int[][] edges = {
            {0,1},{1,2},{2,3},{3,0},
            {4,5},{5,6},{6,7},{7,4},
            {0,4},{1,5},{2,6},{3,7}
        };
        gl.glBegin(GL2.GL_LINES);
        for (int[] e : edges) {
            gl.glVertex3fv(v[e[0]], 0);
            gl.glVertex3fv(v[e[1]], 0);
        }
        gl.glEnd();
    }

    // Vẽ kim tự tháp đặc hoặc viền
    private void drawPyramid(GL2 gl, boolean wireframe) {
        if (!wireframe) {
            gl.glBegin(GL2.GL_TRIANGLES);
            // Front
            gl.glVertex3f(0.0f, 0.7f, 0.0f);
            gl.glVertex3f(-0.5f, -0.5f, 0.5f);
            gl.glVertex3f(0.5f, -0.5f, 0.5f);
            // Right
            gl.glVertex3f(0.0f, 0.7f, 0.0f);
            gl.glVertex3f(0.5f, -0.5f, 0.5f);
            gl.glVertex3f(0.5f, -0.5f, -0.5f);
            // Back
            gl.glVertex3f(0.0f, 0.7f, 0.0f);
            gl.glVertex3f(0.5f, -0.5f, -0.5f);
            gl.glVertex3f(-0.5f, -0.5f, -0.5f);
            // Left
            gl.glVertex3f(0.0f, 0.7f, 0.0f);
            gl.glVertex3f(-0.5f, -0.5f, -0.5f);
            gl.glVertex3f(-0.5f, -0.5f, 0.5f);
            gl.glEnd();
            // Base
            gl.glBegin(GL2.GL_QUADS);
            gl.glVertex3f(-0.5f, -0.5f, 0.5f);
            gl.glVertex3f(0.5f, -0.5f, 0.5f);
            gl.glVertex3f(0.5f, -0.5f, -0.5f);
            gl.glVertex3f(-0.5f, -0.5f, -0.5f);
            gl.glEnd();
        } else {
            gl.glBegin(GL2.GL_LINE_LOOP); // base
            gl.glVertex3f(-0.5f, -0.5f, 0.5f);
            gl.glVertex3f(0.5f, -0.5f, 0.5f);
            gl.glVertex3f(0.5f, -0.5f, -0.5f);
            gl.glVertex3f(-0.5f, -0.5f, -0.5f);
            gl.glEnd();
            gl.glBegin(GL2.GL_LINES); // sides
            gl.glVertex3f(0.0f, 0.7f, 0.0f);
            gl.glVertex3f(-0.5f, -0.5f, 0.5f);
            gl.glVertex3f(0.0f, 0.7f, 0.0f);
            gl.glVertex3f(0.5f, -0.5f, 0.5f);
            gl.glVertex3f(0.0f, 0.7f, 0.0f);
            gl.glVertex3f(0.5f, -0.5f, -0.5f);
            gl.glVertex3f(0.0f, 0.7f, 0.0f);
            gl.glVertex3f(-0.5f, -0.5f, -0.5f);
            gl.glEnd();
        }
    }

    // Vẽ hộp chữ nhật đặc
    private void drawBox(GL2 gl) {
        float w = 1.0f, h = 0.6f, d = 0.4f;
        gl.glBegin(GL2.GL_QUADS);
        // Mặt trước
        gl.glVertex3f(-w/2, -h/2, d/2);
        gl.glVertex3f(w/2, -h/2, d/2);
        gl.glVertex3f(w/2, h/2, d/2);
        gl.glVertex3f(-w/2, h/2, d/2);
        // Mặt sau
        gl.glVertex3f(-w/2, -h/2, -d/2);
        gl.glVertex3f(w/2, -h/2, -d/2);
        gl.glVertex3f(w/2, h/2, -d/2);
        gl.glVertex3f(-w/2, h/2, -d/2);
        // Mặt trên
        gl.glVertex3f(-w/2, h/2, d/2);
        gl.glVertex3f(w/2, h/2, d/2);
        gl.glVertex3f(w/2, h/2, -d/2);
        gl.glVertex3f(-w/2, h/2, -d/2);
        // Mặt dưới
        gl.glVertex3f(-w/2, -h/2, d/2);
        gl.glVertex3f(w/2, -h/2, d/2);
        gl.glVertex3f(w/2, -h/2, -d/2);
        gl.glVertex3f(-w/2, -h/2, -d/2);
        // Mặt phải
        gl.glVertex3f(w/2, -h/2, d/2);
        gl.glVertex3f(w/2, h/2, d/2);
        gl.glVertex3f(w/2, h/2, -d/2);
        gl.glVertex3f(w/2, -h/2, -d/2);
        // Mặt trái
        gl.glVertex3f(-w/2, -h/2, d/2);
        gl.glVertex3f(-w/2, h/2, d/2);
        gl.glVertex3f(-w/2, h/2, -d/2);
        gl.glVertex3f(-w/2, -h/2, -d/2);
        gl.glEnd();
    }

    // Vẽ viền hộp chữ nhật
    private void drawBoxWireframe(GL2 gl) {
        float w = 1.0f, h = 0.6f, d = 0.4f;
        float[][] v = {
            {-w/2, -h/2, -d/2}, {w/2, -h/2, -d/2}, {w/2, h/2, -d/2}, {-w/2, h/2, -d/2},
            {-w/2, -h/2, d/2}, {w/2, -h/2, d/2}, {w/2, h/2, d/2}, {-w/2, h/2, d/2}
        };
        int[][] edges = {
            {0,1},{1,2},{2,3},{3,0},
            {4,5},{5,6},{6,7},{7,4},
            {0,4},{1,5},{2,6},{3,7}
        };
        gl.glBegin(GL2.GL_LINES);
        for (int[] e : edges) {
            gl.glVertex3fv(v[e[0]], 0);
            gl.glVertex3fv(v[e[1]], 0);
        }
        gl.glEnd();
    }
}

package org.rin;

import com.jogamp.opengl.*;
import com.jogamp.opengl.awt.GLCanvas;
import com.jogamp.opengl.util.gl2.GLUT;

// Lớp này xử lý việc vẽ các hình 2D/3D bằng OpenGL
public class ShapeRenderer implements GLEventListener {
    private String currentShape = "2D:Vuông";
    private float colorR = 0.2f;
    private float colorG = 0.4f;
    private float colorB = 0.8f;
    private boolean showBorder = true;
    public float rotateX = 0; // Góc xoay trục X cho hình 3D
    public float rotateY = 0; // Góc xoay trục Y cho hình 3D

    private Shape2DRenderer shape2D = new Shape2DRenderer();
    private Shape3DRenderer shape3D = new Shape3DRenderer();

    // Tạo GLCanvas và gắn listener
    public GLCanvas createCanvas() {
        GLProfile profile = GLProfile.get(GLProfile.GL2);
        GLCapabilities caps = new GLCapabilities(profile);
        GLCanvas canvas = new GLCanvas(caps);
        canvas.addGLEventListener(this);
        return canvas;
    }

    // Đổi hình đang vẽ
    public void setCurrentShape(String shape) {
        this.currentShape = shape;
    }

    // Đổi màu vẽ
    public void setColor(float r, float g, float b) {
        this.colorR = r;
        this.colorG = g;
        this.colorB = b;
    }

    // Bật/tắt viền cho hình
    public void setShowBorder(boolean show) {
        this.showBorder = show;
    }

    // Trả về tên hình hiện tại
    public String getCurrentShape() {
        return currentShape;
    }

    @Override
    public void init(GLAutoDrawable drawable) {
        GL2 gl = drawable.getGL().getGL2();
        gl.glClearColor(0.95f, 0.95f, 0.95f, 1.0f);
        gl.glEnable(GL2.GL_DEPTH_TEST);
    }

    @Override
    public void display(GLAutoDrawable drawable) {
        GL2 gl = drawable.getGL().getGL2();
        GLUT glut = new GLUT();
        gl.glClear(GL.GL_COLOR_BUFFER_BIT | GL.GL_DEPTH_BUFFER_BIT);
        gl.glLoadIdentity();
        // Tách loại hình và tên hình
        String[] parts = currentShape.split(":");
        String type = parts[0];
        String shape = parts[1];
        if ("2D".equals(type)) {
            shape2D.drawFilled(gl, shape, colorR, colorG, colorB);
            // KHÔNG vẽ viền cho hình 2D
        } else {
            gl.glTranslatef(0, 0, -5);
            gl.glRotatef(rotateX, 1, 0, 0);
            gl.glRotatef(rotateY, 0, 1, 0);
            shape3D.drawFilled(gl, glut, shape, colorR, colorG, colorB);
            if (showBorder) shape3D.drawBorder(gl, glut, shape);
        }
    }

    @Override
    public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {
        GL2 gl = drawable.getGL().getGL2();
        gl.glViewport(0, 0, width, height);
        gl.glMatrixMode(GL2.GL_PROJECTION);
        gl.glLoadIdentity();
        float aspect = (float) width / height;
        gl.glOrtho(-aspect, aspect, -1, 1, -10, 10);
        gl.glMatrixMode(GL2.GL_MODELVIEW);
    }

    @Override
    public void dispose(GLAutoDrawable drawable) {
        // Không cần xử lý gì khi dispose
    }
}

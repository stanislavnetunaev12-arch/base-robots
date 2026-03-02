// WindowGeometryConfig.java

package ru.nstu.iae.robots.window;

/**
 * Configuration class for window geometry settings.
 */
public class WindowGeometryConfig {

    private int width;
    private int height;

    public WindowGeometryConfig(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
}
package com.densetsu.game.util;

import com.densetsu.game.entity.Entity;

public class AABB {

    private Vector2f pos;
    private float xOffset = 0;
    private float yOffset = 0;
    private float w;
    private float h;
    private float r;
    private int size;
    private Entity e;

    public AABB(Vector2f pos, int w, int h) {
        this.pos = pos;
        this.w = w;
        this.h = h;

        size = Math.max(w, h);
    }

    public AABB(Vector2f pos, int r) {
        this.pos = pos;
        this.r = r;

        size = r;
    }

    public Vector2f getPos() {
        return pos;
    }

    public float getRadius() {
        return r;
    }

    public float getWidth() {
        return w;
    }

    public float getHeight() {
        return h;
    }

    public void setBox(Vector2f pos, int w, int h) {
        this.pos = pos;
        this.w = w;
        this.h = h;

        size = Math.max(w, h);
    }

    public void setCircle(Vector2f pos, int r, Entity e) {
        this.pos = pos;
        this.r = r;
        this.e = e;

        size = r;
    }

    public void setWidth(float f) {
        this.w = f;
    }

    public void setHeight(float f) {
        this.h = f;
    }

    public void setXOffset(float f) {
        xOffset = f;
    }

    public void setYOffset(float f) {
        yOffset = f;
    }

    public boolean collides(AABB bBox) {
        float ax = ((pos.getWorldVector().x + (xOffset)) + (w / 2));
        float ay = ((pos.getWorldVector().y + (yOffset)) + (h / 2));
        float bx = ((bBox.pos.getWorldVector().x + (bBox.xOffset)) + (w / 2));
        float by = ((bBox.pos.getWorldVector().y + (bBox.yOffset)) + (h / 2));

        if (Math.abs(ax - bx) < (this.w / 2) + (bBox.w / 2)) {
            if (Math.abs(ay - by) < (this.h / 2) + (bBox.h / 2)) {
                return true;
            }
        }

        return false;
    }

    public boolean colCircleBox(AABB aBox) {
        float cx = (float) (pos.getWorldVector().x + r / Math.sqrt(2) - e.getSize() / Math.sqrt(2));
        float cy = (float) (pos.getWorldVector().y + r / Math.sqrt(2) - e.getSize() / Math.sqrt(2));

        float xDelta = cx - Math.max(aBox.pos.getWorldVector().x + (aBox.getWidth() / 2),
                Math.min(cx, aBox.pos.getWorldVector().x));
        float yDelta = cy - Math.max(aBox.pos.getWorldVector().y + (aBox.getWidth() / 2),
                Math.min(cy, aBox.pos.getWorldVector().y));

        return (xDelta * xDelta + yDelta * yDelta) < ((this.r / Math.sqrt(2)) * (this.r / Math.sqrt(2)));
    }
}

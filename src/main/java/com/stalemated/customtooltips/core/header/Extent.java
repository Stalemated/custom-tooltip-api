package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import org.joml.Vector3f;

final class Extent {
    private final Vector3f min = new Vector3f(Float.POSITIVE_INFINITY);
    private final Vector3f max = new Vector3f(Float.NEGATIVE_INFINITY);

    void add(Vector3f corner) {
        this.min.min(corner);
        this.max.max(corner);
    }

    boolean isEmpty() {
        return this.min.x > this.max.x;
    }

    Vector3f center() {
        return new Vector3f(this.min).add(this.max).div(2);
    }

    Vector3f size() {
        return new Vector3f(this.max).sub(this.min);
    }
}
//?}

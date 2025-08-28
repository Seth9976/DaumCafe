package com.kakao.digitalitem.image.lib;

public final class x {
    public int[] a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    public x() {
        super();
    }

    public y build() {
        return new y(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public x setBlend(int v) {
        this.i = v;
        return this;
    }

    public x setDispose(int v) {
        this.h = v;
        return this;
    }

    public x setDuration(int v) {
        this.g = v;
        return this;
    }

    public x setFrame(int[] arr_v) {
        this.a = arr_v;
        return this;
    }

    public x setFrameIndex(int v) {
        this.b = v;
        return this;
    }

    public x setHeight(int v) {
        this.f = v;
        return this;
    }

    public x setWidth(int v) {
        this.e = v;
        return this;
    }

    public x setX(int v) {
        this.c = v;
        return this;
    }

    public x setY(int v) {
        this.d = v;
        return this;
    }
}


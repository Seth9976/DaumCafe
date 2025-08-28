package com.kakao.digitalitem.image.lib;

import android.annotation.SuppressLint;

public final class y {
    public final int[] a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public static z imageFrameLruCache;

    static {
        y.imageFrameLruCache = new z(0xB1C71);
    }

    public y(int[] arr_v, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        super();
        this.a = arr_v;
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = v3;
        this.f = v4;
        this.g = v5;
        this.h = v6;
        this.i = v7;
    }

    public int getBlend() {
        return this.i;
    }

    public int getDispose() {
        return this.h;
    }

    public int getDuration() {
        return this.g;
    }

    public int[] getFrame() {
        return this.a;
    }

    public int getFrameIndex() {
        return this.b;
    }

    public int getHeight() {
        return this.f;
    }

    public int getWidth() {
        return this.e;
    }

    public int getX() {
        return this.c;
    }

    public int getY() {
        return this.d;
    }

    public static void resetImageFrameCache() {
        y.imageFrameLruCache.evictAll();
        y.imageFrameLruCache = new z(0xB1C71);
    }

    @Override
    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return this.a == null ? "{x: " + this.c + ", y: " + this.d + ", width: " + this.e + ", height: " + this.f + ", \nframeIndex: " + this.b + ", duration: " + this.g + ", dispose: " + this.h + ", frame: " + 0 + "}\n" : "{x: " + this.c + ", y: " + this.d + ", width: " + this.e + ", height: " + this.f + ", \nframeIndex: " + this.b + ", duration: " + this.g + ", dispose: " + this.h + ", frame: " + this.a.length + "}\n";
    }
}


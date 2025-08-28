package com.google.android.material.elevation;

import O4.d;
import android.content.Context;
import d5.b;
import g5.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class SurfaceColors extends Enum {
    private static final SurfaceColors[] $VALUES;
    public static final enum SurfaceColors SURFACE_0;
    public static final enum SurfaceColors SURFACE_1;
    public static final enum SurfaceColors SURFACE_2;
    public static final enum SurfaceColors SURFACE_3;
    public static final enum SurfaceColors SURFACE_4;
    public static final enum SurfaceColors SURFACE_5;
    private final int elevationResId;

    static {
        SurfaceColors.SURFACE_0 = new SurfaceColors("SURFACE_0", 0, d.m3_sys_elevation_level0);
        SurfaceColors.SURFACE_1 = new SurfaceColors("SURFACE_1", 1, d.m3_sys_elevation_level1);
        SurfaceColors.SURFACE_2 = new SurfaceColors("SURFACE_2", 2, d.m3_sys_elevation_level2);
        SurfaceColors.SURFACE_3 = new SurfaceColors("SURFACE_3", 3, d.m3_sys_elevation_level3);
        SurfaceColors.SURFACE_4 = new SurfaceColors("SURFACE_4", 4, d.m3_sys_elevation_level4);
        SurfaceColors.SURFACE_5 = new SurfaceColors("SURFACE_5", 5, d.m3_sys_elevation_level5);
        SurfaceColors.$VALUES = new SurfaceColors[]{SurfaceColors.SURFACE_0, SurfaceColors.SURFACE_1, SurfaceColors.SURFACE_2, SurfaceColors.SURFACE_3, SurfaceColors.SURFACE_4, SurfaceColors.SURFACE_5};
    }

    private SurfaceColors(String s, int v, int v1) {
        super(s, v);
        this.elevationResId = v1;
    }

    public int getColor(Context context0) {
        return SurfaceColors.getColorForElevation(context0, context0.getResources().getDimension(this.elevationResId));
    }

    public static int getColorForElevation(Context context0, float f) {
        return new a(context0).compositeOverlay(b.getColor(context0, O4.b.colorSurface, 0), f);
    }

    public static SurfaceColors valueOf(String s) {
        return (SurfaceColors)Enum.valueOf(SurfaceColors.class, s);
    }

    public static SurfaceColors[] values() {
        return (SurfaceColors[])SurfaceColors.$VALUES.clone();
    }
}


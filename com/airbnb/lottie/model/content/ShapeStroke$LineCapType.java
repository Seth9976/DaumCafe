package com.airbnb.lottie.model.content;

import android.graphics.Paint.Cap;
import s2.r;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ShapeStroke.LineCapType extends Enum {
    private static final ShapeStroke.LineCapType[] $VALUES;
    public static final enum ShapeStroke.LineCapType BUTT;
    public static final enum ShapeStroke.LineCapType ROUND;
    public static final enum ShapeStroke.LineCapType UNKNOWN;

    private static ShapeStroke.LineCapType[] $values() [...] // Inlined contents

    static {
        ShapeStroke.LineCapType.BUTT = new ShapeStroke.LineCapType("BUTT", 0);
        ShapeStroke.LineCapType.ROUND = new ShapeStroke.LineCapType("ROUND", 1);
        ShapeStroke.LineCapType.UNKNOWN = new ShapeStroke.LineCapType("UNKNOWN", 2);
        ShapeStroke.LineCapType.$VALUES = new ShapeStroke.LineCapType[]{ShapeStroke.LineCapType.BUTT, ShapeStroke.LineCapType.ROUND, ShapeStroke.LineCapType.UNKNOWN};
    }

    private ShapeStroke.LineCapType(String s, int v) {
        super(s, v);
    }

    public Paint.Cap toPaintCap() {
        switch(r.a[this.ordinal()]) {
            case 1: {
                return Paint.Cap.BUTT;
            }
            case 2: {
                return Paint.Cap.ROUND;
            }
            default: {
                return Paint.Cap.SQUARE;
            }
        }
    }

    public static ShapeStroke.LineCapType valueOf(String s) {
        return (ShapeStroke.LineCapType)Enum.valueOf(ShapeStroke.LineCapType.class, s);
    }

    public static ShapeStroke.LineCapType[] values() {
        return (ShapeStroke.LineCapType[])ShapeStroke.LineCapType.$VALUES.clone();
    }
}


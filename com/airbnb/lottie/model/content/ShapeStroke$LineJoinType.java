package com.airbnb.lottie.model.content;

import android.graphics.Paint.Join;
import s2.r;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ShapeStroke.LineJoinType extends Enum {
    private static final ShapeStroke.LineJoinType[] $VALUES;
    public static final enum ShapeStroke.LineJoinType BEVEL;
    public static final enum ShapeStroke.LineJoinType MITER;
    public static final enum ShapeStroke.LineJoinType ROUND;

    private static ShapeStroke.LineJoinType[] $values() [...] // Inlined contents

    static {
        ShapeStroke.LineJoinType.MITER = new ShapeStroke.LineJoinType("MITER", 0);
        ShapeStroke.LineJoinType.ROUND = new ShapeStroke.LineJoinType("ROUND", 1);
        ShapeStroke.LineJoinType.BEVEL = new ShapeStroke.LineJoinType("BEVEL", 2);
        ShapeStroke.LineJoinType.$VALUES = new ShapeStroke.LineJoinType[]{ShapeStroke.LineJoinType.MITER, ShapeStroke.LineJoinType.ROUND, ShapeStroke.LineJoinType.BEVEL};
    }

    private ShapeStroke.LineJoinType(String s, int v) {
        super(s, v);
    }

    public Paint.Join toPaintJoin() {
        switch(r.b[this.ordinal()]) {
            case 1: {
                return Paint.Join.BEVEL;
            }
            case 2: {
                return Paint.Join.MITER;
            }
            case 3: {
                return Paint.Join.ROUND;
            }
            default: {
                return null;
            }
        }
    }

    public static ShapeStroke.LineJoinType valueOf(String s) {
        return (ShapeStroke.LineJoinType)Enum.valueOf(ShapeStroke.LineJoinType.class, s);
    }

    public static ShapeStroke.LineJoinType[] values() {
        return (ShapeStroke.LineJoinType[])ShapeStroke.LineJoinType.$VALUES.clone();
    }
}


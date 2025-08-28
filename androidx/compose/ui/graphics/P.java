package androidx.compose.ui.graphics;

import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;

public abstract class p {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;
    public static final int[] $EnumSwitchMapping$2;

    static {
        int[] arr_v = new int[Paint.Style.values().length];
        try {
            arr_v[Paint.Style.STROKE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        p.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[Paint.Cap.values().length];
        try {
            arr_v1[Paint.Cap.BUTT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[Paint.Cap.ROUND.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[Paint.Cap.SQUARE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        p.$EnumSwitchMapping$1 = arr_v1;
        int[] arr_v2 = new int[Paint.Join.values().length];
        try {
            arr_v2[Paint.Join.MITER.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[Paint.Join.BEVEL.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[Paint.Join.ROUND.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        p.$EnumSwitchMapping$2 = arr_v2;
    }
}


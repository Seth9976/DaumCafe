package s2;

import com.airbnb.lottie.model.content.LBlendMode;

public abstract class g {
    public static final int[] a;

    static {
        int[] arr_v = new int[LBlendMode.values().length];
        g.a = arr_v;
        try {
            arr_v[LBlendMode.NORMAL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.MULTIPLY.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.SCREEN.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.OVERLAY.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.DARKEN.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.LIGHTEN.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.ADD.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.COLOR_DODGE.ordinal()] = 8;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.COLOR_BURN.ordinal()] = 9;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.HARD_LIGHT.ordinal()] = 10;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.SOFT_LIGHT.ordinal()] = 11;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.DIFFERENCE.ordinal()] = 12;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.EXCLUSION.ordinal()] = 13;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.HUE.ordinal()] = 14;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.SATURATION.ordinal()] = 15;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.COLOR.ordinal()] = 16;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.LUMINOSITY.ordinal()] = 17;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[LBlendMode.HARD_MIX.ordinal()] = 18;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}


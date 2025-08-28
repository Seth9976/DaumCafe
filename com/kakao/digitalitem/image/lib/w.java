package com.kakao.digitalitem.image.lib;

public abstract class w {
    public static final int[] a;

    static {
        int[] arr_v = new int[AnimatedItemImage.Type.values().length];
        w.a = arr_v;
        try {
            arr_v[AnimatedItemImage.Type.WEBP.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            w.a[AnimatedItemImage.Type.GIF.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}


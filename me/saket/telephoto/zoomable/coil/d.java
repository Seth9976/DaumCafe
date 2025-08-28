package me.saket.telephoto.zoomable.coil;

import coil.request.CachePolicy;

public abstract class d {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[CachePolicy.values().length];
        try {
            arr_v[CachePolicy.ENABLED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CachePolicy.READ_ONLY.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CachePolicy.WRITE_ONLY.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CachePolicy.DISABLED.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        d.$EnumSwitchMapping$0 = arr_v;
    }
}


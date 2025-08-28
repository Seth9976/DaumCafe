package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.EncodeStrategy;

public abstract class l {
    public static final int[] a;
    public static final int[] b;
    public static final int[] c;

    static {
        int[] arr_v = new int[EncodeStrategy.values().length];
        l.c = arr_v;
        try {
            arr_v[EncodeStrategy.SOURCE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        int[] arr_v1 = new int[DecodeJob.Stage.values().length];
        l.b = arr_v1;
        try {
            arr_v1[DecodeJob.Stage.RESOURCE_CACHE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[DecodeJob.Stage.DATA_CACHE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[DecodeJob.Stage.SOURCE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[DecodeJob.Stage.FINISHED.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.b[DecodeJob.Stage.INITIALIZE.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        int[] arr_v2 = new int[DecodeJob.RunReason.values().length];
        l.a = arr_v2;
        try {
            arr_v2[DecodeJob.RunReason.INITIALIZE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.a[DecodeJob.RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.a[DecodeJob.RunReason.DECODE_DATA.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}


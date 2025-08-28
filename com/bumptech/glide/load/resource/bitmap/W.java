package com.bumptech.glide.load.resource.bitmap;

import D2.q;

public abstract class w {
    public static final w AT_LEAST;
    public static final w AT_MOST;
    public static final w CENTER_INSIDE;
    public static final w CENTER_OUTSIDE;
    public static final w DEFAULT;
    public static final w FIT_CENTER;
    public static final w NONE;
    public static final q OPTION;
    public static final boolean a;

    static {
        w.AT_LEAST = new com.bumptech.glide.load.resource.bitmap.q();  // 初始化器: Lcom/bumptech/glide/load/resource/bitmap/w;-><init>()V
        w.AT_MOST = new r();  // 初始化器: Lcom/bumptech/glide/load/resource/bitmap/w;-><init>()V
        w.FIT_CENTER = new u();  // 初始化器: Lcom/bumptech/glide/load/resource/bitmap/w;-><init>()V
        w.CENTER_INSIDE = new s();  // 初始化器: Lcom/bumptech/glide/load/resource/bitmap/w;-><init>()V
        t t0 = new t();  // 初始化器: Lcom/bumptech/glide/load/resource/bitmap/w;-><init>()V
        w.CENTER_OUTSIDE = t0;
        w.NONE = new v();  // 初始化器: Lcom/bumptech/glide/load/resource/bitmap/w;-><init>()V
        w.DEFAULT = t0;
        w.OPTION = q.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", t0);
        w.a = true;
    }

    public w() {
        super();
    }

    public abstract DownsampleStrategy.SampleSizeRounding getSampleSizeRounding(int arg1, int arg2, int arg3, int arg4);

    public abstract float getScaleFactor(int arg1, int arg2, int arg3, int arg4);
}


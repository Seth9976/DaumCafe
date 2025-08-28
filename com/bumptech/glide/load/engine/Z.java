package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

public abstract class z {
    public static final z ALL;
    public static final z AUTOMATIC;
    public static final z DATA;
    public static final z NONE;
    public static final z RESOURCE;

    static {
        z.ALL = new u();  // 初始化器: Lcom/bumptech/glide/load/engine/z;-><init>()V
        z.NONE = new v();  // 初始化器: Lcom/bumptech/glide/load/engine/z;-><init>()V
        z.DATA = new w();  // 初始化器: Lcom/bumptech/glide/load/engine/z;-><init>()V
        z.RESOURCE = new x();  // 初始化器: Lcom/bumptech/glide/load/engine/z;-><init>()V
        z.AUTOMATIC = new y();  // 初始化器: Lcom/bumptech/glide/load/engine/z;-><init>()V
    }

    public z() {
        super();
    }

    public abstract boolean decodeCachedData();

    public abstract boolean decodeCachedResource();

    public abstract boolean isDataCacheable(DataSource arg1);

    public abstract boolean isResourceCacheable(boolean arg1, DataSource arg2, EncodeStrategy arg3);
}


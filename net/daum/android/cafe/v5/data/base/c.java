package net.daum.android.cafe.v5.data.base;

import java.util.concurrent.ConcurrentHashMap;

public abstract class c {
    public static final ConcurrentHashMap a;

    static {
        c.a = new ConcurrentHashMap();
    }

    public static final ConcurrentHashMap access$getDataStoreJobs$p() {
        return c.a;
    }
}


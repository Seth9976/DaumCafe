package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import j4.a;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public final class FullSegmentEncryptionKeyCache {
    public final LinkedHashMap a;

    public FullSegmentEncryptionKeyCache(int v) {
        super();
        this.a = new LinkedHashMap(v + 1, 1.0f, false, v) {
            final int val$maxSize;

            {
                FullSegmentEncryptionKeyCache.this = fullSegmentEncryptionKeyCache0;
                this.val$maxSize = v1;
                super(v, f, z);
            }

            @Override
            public boolean removeEldestEntry(Map.Entry map$Entry0) {
                return this.size() > this.val$maxSize;
            }
        };
    }

    public boolean containsUri(Uri uri0) {
        Object object0 = a.checkNotNull(uri0);
        return this.a.containsKey(object0);
    }

    public byte[] get(Uri uri0) {
        return uri0 == null ? null : ((byte[])this.a.get(uri0));
    }

    public byte[] put(Uri uri0, byte[] arr_b) {
        Object object0 = a.checkNotNull(uri0);
        Object object1 = a.checkNotNull(arr_b);
        return (byte[])this.a.put(object0, object1);
    }

    public byte[] remove(Uri uri0) {
        Object object0 = a.checkNotNull(uri0);
        return (byte[])this.a.remove(object0);
    }
}


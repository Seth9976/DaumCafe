package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

public final class u extends z {
    @Override  // com.bumptech.glide.load.engine.z
    public boolean decodeCachedData() {
        return true;
    }

    @Override  // com.bumptech.glide.load.engine.z
    public boolean decodeCachedResource() {
        return true;
    }

    @Override  // com.bumptech.glide.load.engine.z
    public boolean isDataCacheable(DataSource dataSource0) {
        return dataSource0 == DataSource.REMOTE;
    }

    @Override  // com.bumptech.glide.load.engine.z
    public boolean isResourceCacheable(boolean z, DataSource dataSource0, EncodeStrategy encodeStrategy0) {
        return dataSource0 != DataSource.RESOURCE_DISK_CACHE && dataSource0 != DataSource.MEMORY_CACHE;
    }
}


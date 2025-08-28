package com.google.common.cache;

import com.google.common.base.j0;

public final class r implements q {
    public final LocalCache.Strength a;

    public r(LocalCache.Strength localCache$Strength0) {
        super();
        this.a = localCache$Strength0;
    }

    @Override  // com.google.common.cache.q
    public void parse(s s0, String s1, String s2) {
        boolean z = false;
        j0.checkArgument(s2 == null, "key %s does not take values", s1);
        LocalCache.Strength localCache$Strength0 = s0.f;
        if(localCache$Strength0 == null) {
            z = true;
        }
        j0.checkArgument(z, "%s was already set to %s", s1, localCache$Strength0);
        s0.f = this.a;
    }
}


package com.google.common.cache;

import com.google.common.base.j0;

public final class m implements q {
    public final LocalCache.Strength a;

    public m(LocalCache.Strength localCache$Strength0) {
        super();
        this.a = localCache$Strength0;
    }

    @Override  // com.google.common.cache.q
    public void parse(s s0, String s1, String s2) {
        boolean z = false;
        j0.checkArgument(s2 == null, "key %s does not take values", s1);
        LocalCache.Strength localCache$Strength0 = s0.e;
        if(localCache$Strength0 == null) {
            z = true;
        }
        j0.checkArgument(z, "%s was already set to %s", s1, localCache$Strength0);
        s0.e = this.a;
    }
}


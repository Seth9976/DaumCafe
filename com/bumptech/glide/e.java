package com.bumptech.glide;

import com.bumptech.glide.request.i;

public final class e implements b {
    public final i a;

    public e(i i0) {
        super();
        this.a = i0;
    }

    @Override  // com.bumptech.glide.b
    public i build() {
        return this.a == null ? new i() : this.a;
    }
}


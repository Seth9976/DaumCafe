package com.squareup.moshi;

import java.util.Collection;
import java.util.LinkedHashSet;

public final class t extends u {
    @Override  // com.squareup.moshi.u
    public final Collection b() {
        return new LinkedHashSet();
    }

    @Override  // com.squareup.moshi.u
    public Object fromJson(H h0) {
        return super.fromJson(h0);
    }

    @Override  // com.squareup.moshi.u
    public void toJson(Q q0, Object object0) {
        super.toJson(q0, ((Collection)object0));
    }
}


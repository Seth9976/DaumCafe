package com.squareup.moshi;

public final class r0 extends C {
    public Long fromJson(H h0) {
        return h0.nextLong();
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        return this.fromJson(h0);
    }

    public void toJson(Q q0, Long long0) {
        q0.value(((long)long0));
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        this.toJson(q0, ((Long)object0));
    }

    @Override
    public String toString() {
        return "JsonAdapter(Long)";
    }
}


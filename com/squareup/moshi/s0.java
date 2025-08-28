package com.squareup.moshi;

public final class s0 extends C {
    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        return this.fromJson(h0);
    }

    public Short fromJson(H h0) {
        return (short)v0.a(h0, "a short", 0xFFFF8000, 0x7FFF);
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        this.toJson(q0, ((Short)object0));
    }

    public void toJson(Q q0, Short short0) {
        q0.value(((long)short0.intValue()));
    }

    @Override
    public String toString() {
        return "JsonAdapter(Short)";
    }
}


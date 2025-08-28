package com.squareup.moshi;

public final class m0 extends C {
    public Byte fromJson(H h0) {
        return (byte)v0.a(h0, "a byte", 0xFFFFFF80, 0xFF);
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        return this.fromJson(h0);
    }

    public void toJson(Q q0, Byte byte0) {
        q0.value(((long)(byte0.intValue() & 0xFF)));
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        this.toJson(q0, ((Byte)object0));
    }

    @Override
    public String toString() {
        return "JsonAdapter(Byte)";
    }
}


package com.squareup.moshi;

public final class i0 extends C {
    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        return this.fromJson(h0);
    }

    public String fromJson(H h0) {
        return h0.nextString();
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        this.toJson(q0, ((String)object0));
    }

    public void toJson(Q q0, String s) {
        q0.value(s);
    }

    @Override
    public String toString() {
        return "JsonAdapter(String)";
    }
}


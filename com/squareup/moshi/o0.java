package com.squareup.moshi;

public final class o0 extends C {
    public Double fromJson(H h0) {
        return h0.nextDouble();
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        return this.fromJson(h0);
    }

    public void toJson(Q q0, Double double0) {
        q0.value(((double)double0));
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        this.toJson(q0, ((Double)object0));
    }

    @Override
    public String toString() {
        return "JsonAdapter(Double)";
    }
}


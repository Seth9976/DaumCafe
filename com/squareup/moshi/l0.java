package com.squareup.moshi;

public final class l0 extends C {
    public Boolean fromJson(H h0) {
        return Boolean.valueOf(h0.nextBoolean());
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        return this.fromJson(h0);
    }

    public void toJson(Q q0, Boolean boolean0) {
        q0.value(boolean0.booleanValue());
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        this.toJson(q0, ((Boolean)object0));
    }

    @Override
    public String toString() {
        return "JsonAdapter(Boolean)";
    }
}


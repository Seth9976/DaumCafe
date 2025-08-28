package com.squareup.moshi;

public final class q0 extends C {
    public Integer fromJson(H h0) {
        return h0.nextInt();
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        return this.fromJson(h0);
    }

    public void toJson(Q q0, Integer integer0) {
        q0.value(((long)(((int)integer0))));
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        this.toJson(q0, ((Integer)object0));
    }

    @Override
    public String toString() {
        return "JsonAdapter(Integer)";
    }
}


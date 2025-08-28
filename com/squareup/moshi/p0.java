package com.squareup.moshi;

public final class p0 extends C {
    public Float fromJson(H h0) {
        float f = (float)h0.nextDouble();
        if(!h0.isLenient() && Float.isInfinite(f)) {
            throw new JsonDataException("JSON forbids NaN and infinities: " + f + " at path " + h0.getPath());
        }
        return f;
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        return this.fromJson(h0);
    }

    public void toJson(Q q0, Float float0) {
        float0.getClass();
        q0.value(float0);
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        this.toJson(q0, ((Float)object0));
    }

    @Override
    public String toString() {
        return "JsonAdapter(Float)";
    }
}


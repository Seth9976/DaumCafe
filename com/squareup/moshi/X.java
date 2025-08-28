package com.squareup.moshi;

public final class x extends C {
    public final C a;

    public x(C c0) {
        this.a = c0;
        super();
    }

    @Override  // com.squareup.moshi.C
    public final boolean a() {
        return this.a.a();
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        return this.a.fromJson(h0);
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        boolean z = q0.getSerializeNulls();
        q0.setSerializeNulls(true);
        try {
            this.a.toJson(q0, object0);
        }
        catch(Throwable throwable0) {
            q0.setSerializeNulls(z);
            throw throwable0;
        }
        q0.setSerializeNulls(z);
    }

    @Override
    public String toString() {
        return this.a + ".serializeNulls()";
    }
}


package com.squareup.moshi;

public final class y extends C {
    public final C a;

    public y(C c0) {
        this.a = c0;
        super();
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        Object object0;
        boolean z = h0.isLenient();
        h0.setLenient(true);
        try {
            object0 = this.a.fromJson(h0);
        }
        catch(Throwable throwable0) {
            h0.setLenient(z);
            throw throwable0;
        }
        h0.setLenient(z);
        return object0;
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        boolean z = q0.isLenient();
        q0.setLenient(true);
        try {
            this.a.toJson(q0, object0);
        }
        catch(Throwable throwable0) {
            q0.setLenient(z);
            throw throwable0;
        }
        q0.setLenient(z);
    }

    @Override
    public String toString() {
        return this.a + ".lenient()";
    }
}


package com.squareup.moshi;

public final class z extends C {
    public final C a;

    public z(C c0) {
        this.a = c0;
        super();
    }

    @Override  // com.squareup.moshi.C
    public final boolean a() {
        return this.a.a();
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        Object object0;
        boolean z = h0.failOnUnknown();
        h0.setFailOnUnknown(true);
        try {
            object0 = this.a.fromJson(h0);
        }
        catch(Throwable throwable0) {
            h0.setFailOnUnknown(z);
            throw throwable0;
        }
        h0.setFailOnUnknown(z);
        return object0;
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        this.a.toJson(q0, object0);
    }

    @Override
    public String toString() {
        return this.a + ".failOnUnknown()";
    }
}


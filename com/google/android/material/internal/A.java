package com.google.android.material.internal;

public final class a implements t {
    public final c a;

    public a(c c0) {
        super();
        this.a = c0;
    }

    public void onCheckedChanged(u u0, boolean z) {
        c c0 = this.a;
        if(z) {
            if(c0.a(u0)) {
                c0.b();
            }
        }
        else if(c0.c(u0, c0.e)) {
            c0.b();
        }
    }

    @Override  // com.google.android.material.internal.t
    public void onCheckedChanged(Object object0, boolean z) {
        this.onCheckedChanged(((u)object0), z);
    }
}


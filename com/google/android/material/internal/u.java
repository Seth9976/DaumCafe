package com.google.android.material.internal;

import android.view.View;
import androidx.core.view.G0;

public final class U {
    public int bottom;
    public int end;
    public int start;
    public int top;

    public U(int v, int v1, int v2, int v3) {
        super();
        this.start = v;
        this.top = v1;
        this.end = v2;
        this.bottom = v3;
    }

    public U(U u0) {
        super();
        this.start = u0.start;
        this.top = u0.top;
        this.end = u0.end;
        this.bottom = u0.bottom;
    }

    public void applyToView(View view0) {
        G0.setPaddingRelative(view0, this.start, this.top, this.end, this.bottom);
    }
}


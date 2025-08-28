package com.google.android.exoplayer2.trackselection;

import j4.Y;
import r3.Z;

public final class y {
    public final Object info;
    public final int length;
    public final Z[] rendererConfigurations;
    public final t selections;

    public y(Z[] arr_z, s[] arr_s, Object object0) {
        super();
        this.rendererConfigurations = arr_z;
        this.selections = new t(arr_s);
        this.info = object0;
        this.length = arr_z.length;
    }

    public boolean isEquivalent(y y0) {
        if(y0 != null && y0.selections.length == this.selections.length) {
            for(int v = 0; v < this.selections.length; ++v) {
                if(!this.isEquivalent(y0, v)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    // 去混淆评级： 低(30)
    public boolean isEquivalent(y y0, int v) {
        return y0 == null ? false : Y.areEqual(this.rendererConfigurations[v], y0.rendererConfigurations[v]) && Y.areEqual(this.selections.get(v), y0.selections.get(v));
    }

    public boolean isRendererEnabled(int v) {
        return this.rendererConfigurations[v] != null;
    }
}


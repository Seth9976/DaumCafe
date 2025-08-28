package t4;

import com.google.android.gms.common.Feature;
import u4.s;
import y4.d;

public final class y {
    public u a;
    public boolean b;
    public Feature[] c;
    public int d;

    public z build() {
        s.checkArgument(this.a != null, "execute parameter required");
        return new S0(this, this.c, this.b, this.d);
    }

    @Deprecated
    public y execute(d d0) {
        this.a = new R0(d0);
        return this;
    }

    public y run(u u0) {
        this.a = u0;
        return this;
    }

    public y setAutoResolveMissingFeatures(boolean z) {
        this.b = z;
        return this;
    }

    public y setFeatures(Feature[] arr_feature) {
        this.c = arr_feature;
        return this;
    }

    public y setMethodKey(int v) {
        this.d = v;
        return this;
    }
}


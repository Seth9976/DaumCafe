package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.g;

public final class o0 implements g {
    public final r0 a;

    public o0(r0 r00) {
        super();
        this.a = r00;
    }

    @Override  // androidx.savedstate.g
    public final Bundle saveState() {
        return r0.a(this.a);
    }
}


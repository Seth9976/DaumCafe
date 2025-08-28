package p7;

import androidx.lifecycle.D0;
import i7.a;
import k7.b;
import net.daum.android.cafe.n;
import o7.k;

public final class e extends D0 {
    public final b e;
    public final p f;

    public e(b b0, p p0) {
        super();
        this.e = b0;
        this.f = p0;
    }

    @Override  // androidx.lifecycle.D0
    public final void onCleared() {
        super.onCleared();
        ((k)((n)(((f)a.get(this.e, f.class)))).getActivityRetainedLifecycle()).dispatchOnCleared();
    }
}


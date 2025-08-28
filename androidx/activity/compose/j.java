package androidx.activity.compose;

import androidx.activity.result.f;
import androidx.compose.runtime.a2;
import j.b;
import s0.r;

public final class j extends f {
    public static final int $stable = 8;
    public final a a;
    public final a2 b;

    public j(a a0, a2 a20) {
        super();
        this.a = a0;
        this.b = a20;
    }

    @Override  // androidx.activity.result.f
    public b getContract() {
        return (b)this.b.getValue();
    }

    @Override  // androidx.activity.result.f
    public void launch(Object object0, r r0) {
        this.a.launch(object0, r0);
    }

    @Override  // androidx.activity.result.f
    @kotlin.f
    public void unregister() {
        throw new UnsupportedOperationException("Registration is automatically handled by rememberLauncherForActivityResult");
    }
}


package w4;

import com.google.android.gms.common.api.Status;
import t4.f;

public final class e extends b {
    public final f a;

    public e(f f0) {
        super();
        this.a = f0;
    }

    @Override  // w4.b
    public final void zab(int v) {
        Status status0 = new Status(v);
        ((t4.e)this.a).setResult(status0);
    }
}


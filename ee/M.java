package ee;

import be.a;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class m extends a {
    public final z e;
    public final Ref.ObjectRef f;

    public m(String s, boolean z, z z1, Ref.ObjectRef ref$ObjectRef0) {
        this.e = z1;
        this.f = ref$ObjectRef0;
        super(s, z);
    }

    @Override  // be.a
    public long runOnce() {
        this.e.getListener$okhttp().onSettings(this.e, ((U)this.f.element));
        return -1L;
    }
}


package androidx.databinding;

import java.lang.ref.ReferenceQueue;

public final class G implements f {
    @Override  // androidx.databinding.f
    public Z create(W w0, int v, ReferenceQueue referenceQueue0) {
        return new V(w0, v, referenceQueue0).getListener();
    }
}


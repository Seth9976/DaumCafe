package androidx.compose.material3;

import androidx.activity.d;
import androidx.compose.material3.internal.L;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlinx.coroutines.flow.i;

public final class v1 implements i {
    public final t0 b;
    public final boolean c;
    public final Ref.FloatRef d;
    public final Ref.FloatRef e;
    public final Ref.FloatRef f;

    public v1(t0 t00, boolean z, Ref.FloatRef ref$FloatRef0, Ref.FloatRef ref$FloatRef1, Ref.FloatRef ref$FloatRef2) {
        super();
        this.b = t00;
        this.c = z;
        this.d = ref$FloatRef0;
        this.e = ref$FloatRef1;
        this.f = ref$FloatRef2;
    }

    public final Object emit(d d0, kotlin.coroutines.d d1) {
        float f = L.INSTANCE.transform$material3_release(d0.getProgress());
        this.b.update(f, d0.getSwipeEdge() == 0, this.c, this.d.element, this.e.element, this.f.element);
        return kotlin.L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, kotlin.coroutines.d d0) {
        return this.emit(((d)object0), d0);
    }
}


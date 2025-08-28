package kotlinx.serialization.internal;

import I8.a;
import J8.f;
import J8.h;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.t;

public final class x extends y0 {
    public static final x INSTANCE;

    static {
        x.INSTANCE = new x(a.serializer(t.INSTANCE));  // 初始化器: Lkotlinx/serialization/internal/y0;-><init>(Lkotlinx/serialization/b;)V
    }

    @Override  // kotlinx.serialization.internal.a
    public int collectionSize(Object object0) {
        A.checkNotNullParameter(((double[])object0), "<this>");
        return ((double[])object0).length;
    }

    @Override  // kotlinx.serialization.internal.y0
    public Object empty() {
        return new double[0];
    }

    @Override  // kotlinx.serialization.internal.s
    public void readElement(f f0, int v, Object object0, boolean z) {
        A.checkNotNullParameter(f0, "decoder");
        A.checkNotNullParameter(((w)object0), "builder");
        ((w)object0).append$kotlinx_serialization_core(f0.decodeDoubleElement(this.getDescriptor(), v));
    }

    public void readElement(f f0, int v, w0 w00, boolean z) {
        A.checkNotNullParameter(f0, "decoder");
        A.checkNotNullParameter(((w)w00), "builder");
        ((w)w00).append$kotlinx_serialization_core(f0.decodeDoubleElement(this.getDescriptor(), v));
    }

    @Override  // kotlinx.serialization.internal.a
    public Object toBuilder(Object object0) {
        A.checkNotNullParameter(((double[])object0), "<this>");
        return new w(((double[])object0));
    }

    @Override  // kotlinx.serialization.internal.y0
    public void writeContent(h h0, Object object0, int v) {
        A.checkNotNullParameter(h0, "encoder");
        A.checkNotNullParameter(((double[])object0), "content");
        for(int v1 = 0; v1 < v; ++v1) {
            h0.encodeDoubleElement(this.getDescriptor(), v1, ((double[])object0)[v1]);
        }
    }
}


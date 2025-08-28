package kotlinx.serialization.internal;

import I8.a;
import J8.f;
import J8.h;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.D;

public final class c0 extends y0 {
    public static final c0 INSTANCE;

    static {
        c0.INSTANCE = new c0(a.serializer(D.INSTANCE));  // 初始化器: Lkotlinx/serialization/internal/y0;-><init>(Lkotlinx/serialization/b;)V
    }

    @Override  // kotlinx.serialization.internal.a
    public int collectionSize(Object object0) {
        A.checkNotNullParameter(((long[])object0), "<this>");
        return ((long[])object0).length;
    }

    @Override  // kotlinx.serialization.internal.y0
    public Object empty() {
        return new long[0];
    }

    @Override  // kotlinx.serialization.internal.s
    public void readElement(f f0, int v, Object object0, boolean z) {
        A.checkNotNullParameter(f0, "decoder");
        A.checkNotNullParameter(((b0)object0), "builder");
        ((b0)object0).append$kotlinx_serialization_core(f0.decodeLongElement(this.getDescriptor(), v));
    }

    public void readElement(f f0, int v, w0 w00, boolean z) {
        A.checkNotNullParameter(f0, "decoder");
        A.checkNotNullParameter(((b0)w00), "builder");
        ((b0)w00).append$kotlinx_serialization_core(f0.decodeLongElement(this.getDescriptor(), v));
    }

    @Override  // kotlinx.serialization.internal.a
    public Object toBuilder(Object object0) {
        A.checkNotNullParameter(((long[])object0), "<this>");
        return new b0(((long[])object0));
    }

    @Override  // kotlinx.serialization.internal.y0
    public void writeContent(h h0, Object object0, int v) {
        A.checkNotNullParameter(h0, "encoder");
        A.checkNotNullParameter(((long[])object0), "content");
        for(int v1 = 0; v1 < v; ++v1) {
            h0.encodeLongElement(this.getDescriptor(), v1, ((long[])object0)[v1]);
        }
    }
}


package kotlinx.serialization.internal;

import I8.a;
import J8.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.l;

public final class h extends y0 {
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h(a.serializer(l.INSTANCE));  // 初始化器: Lkotlinx/serialization/internal/y0;-><init>(Lkotlinx/serialization/b;)V
    }

    @Override  // kotlinx.serialization.internal.a
    public int collectionSize(Object object0) {
        A.checkNotNullParameter(((boolean[])object0), "<this>");
        return ((boolean[])object0).length;
    }

    @Override  // kotlinx.serialization.internal.y0
    public Object empty() {
        return new boolean[0];
    }

    @Override  // kotlinx.serialization.internal.s
    public void readElement(f f0, int v, Object object0, boolean z) {
        A.checkNotNullParameter(f0, "decoder");
        A.checkNotNullParameter(((g)object0), "builder");
        ((g)object0).append$kotlinx_serialization_core(f0.decodeBooleanElement(this.getDescriptor(), v));
    }

    public void readElement(f f0, int v, w0 w00, boolean z) {
        A.checkNotNullParameter(f0, "decoder");
        A.checkNotNullParameter(((g)w00), "builder");
        ((g)w00).append$kotlinx_serialization_core(f0.decodeBooleanElement(this.getDescriptor(), v));
    }

    @Override  // kotlinx.serialization.internal.a
    public Object toBuilder(Object object0) {
        A.checkNotNullParameter(((boolean[])object0), "<this>");
        return new g(((boolean[])object0));
    }

    @Override  // kotlinx.serialization.internal.y0
    public void writeContent(J8.h h0, Object object0, int v) {
        A.checkNotNullParameter(h0, "encoder");
        A.checkNotNullParameter(((boolean[])object0), "content");
        for(int v1 = 0; v1 < v; ++v1) {
            h0.encodeBooleanElement(this.getDescriptor(), v1, ((boolean[])object0)[v1]);
        }
    }
}


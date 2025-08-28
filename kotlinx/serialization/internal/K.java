package kotlinx.serialization.internal;

import I8.a;
import J8.f;
import J8.h;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.m;

public final class k extends y0 {
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k(a.serializer(m.INSTANCE));  // 初始化器: Lkotlinx/serialization/internal/y0;-><init>(Lkotlinx/serialization/b;)V
    }

    @Override  // kotlinx.serialization.internal.a
    public int collectionSize(Object object0) {
        A.checkNotNullParameter(((byte[])object0), "<this>");
        return ((byte[])object0).length;
    }

    @Override  // kotlinx.serialization.internal.y0
    public Object empty() {
        return new byte[0];
    }

    @Override  // kotlinx.serialization.internal.s
    public void readElement(f f0, int v, Object object0, boolean z) {
        A.checkNotNullParameter(f0, "decoder");
        A.checkNotNullParameter(((j)object0), "builder");
        ((j)object0).append$kotlinx_serialization_core(f0.decodeByteElement(this.getDescriptor(), v));
    }

    public void readElement(f f0, int v, w0 w00, boolean z) {
        A.checkNotNullParameter(f0, "decoder");
        A.checkNotNullParameter(((j)w00), "builder");
        ((j)w00).append$kotlinx_serialization_core(f0.decodeByteElement(this.getDescriptor(), v));
    }

    @Override  // kotlinx.serialization.internal.a
    public Object toBuilder(Object object0) {
        A.checkNotNullParameter(((byte[])object0), "<this>");
        return new j(((byte[])object0));
    }

    @Override  // kotlinx.serialization.internal.y0
    public void writeContent(h h0, Object object0, int v) {
        A.checkNotNullParameter(h0, "encoder");
        A.checkNotNullParameter(((byte[])object0), "content");
        for(int v1 = 0; v1 < v; ++v1) {
            h0.encodeByteElement(this.getDescriptor(), v1, ((byte[])object0)[v1]);
        }
    }
}


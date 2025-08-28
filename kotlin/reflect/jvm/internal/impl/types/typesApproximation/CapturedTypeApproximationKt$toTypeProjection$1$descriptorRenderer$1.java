package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.renderer.a;
import kotlin.reflect.jvm.internal.impl.renderer.o;

final class CapturedTypeApproximationKt.toTypeProjection.1.descriptorRenderer.1 extends Lambda implements l {
    public static final CapturedTypeApproximationKt.toTypeProjection.1.descriptorRenderer.1 INSTANCE;

    static {
        CapturedTypeApproximationKt.toTypeProjection.1.descriptorRenderer.1.INSTANCE = new CapturedTypeApproximationKt.toTypeProjection.1.descriptorRenderer.1();
    }

    public CapturedTypeApproximationKt.toTypeProjection.1.descriptorRenderer.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((o)object0));
        return L.INSTANCE;
    }

    public final void invoke(o o0) {
        A.checkNotNullParameter(o0, "$this$withOptions");
        o0.setClassifierNamePolicy(a.INSTANCE);
    }
}


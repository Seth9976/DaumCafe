package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.L;

final class SignatureEnhancement.enhanceSignature.valueParameterEnhancements.1.1 extends Lambda implements l {
    final z0 $p;

    public SignatureEnhancement.enhanceSignature.valueParameterEnhancements.1.1(z0 z00) {
        this.$p = z00;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((c)object0));
    }

    public final L invoke(c c0) {
        A.checkNotNullParameter(c0, "it");
        L l0 = ((j0)(((z0)c0.getValueParameters().get(((i0)this.$p).getIndex())))).getType();
        A.checkNotNullExpressionValue(l0, "it.valueParameters[p.index].type");
        return l0;
    }
}


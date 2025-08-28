package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.types.L;

final class SignatureEnhancement.enhanceSignature.returnTypeEnhancement.1 extends Lambda implements l {
    public static final SignatureEnhancement.enhanceSignature.returnTypeEnhancement.1 INSTANCE;

    static {
        SignatureEnhancement.enhanceSignature.returnTypeEnhancement.1.INSTANCE = new SignatureEnhancement.enhanceSignature.returnTypeEnhancement.1();
    }

    public SignatureEnhancement.enhanceSignature.returnTypeEnhancement.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((c)object0));
    }

    public final L invoke(c c0) {
        A.checkNotNullParameter(c0, "it");
        L l0 = c0.getReturnType();
        A.checkNotNull(l0);
        return l0;
    }
}


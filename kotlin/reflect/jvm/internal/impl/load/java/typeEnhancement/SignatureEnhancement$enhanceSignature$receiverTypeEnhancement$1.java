package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.g;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.types.L;

final class SignatureEnhancement.enhanceSignature.receiverTypeEnhancement.1 extends Lambda implements l {
    public static final SignatureEnhancement.enhanceSignature.receiverTypeEnhancement.1 INSTANCE;

    static {
        SignatureEnhancement.enhanceSignature.receiverTypeEnhancement.1.INSTANCE = new SignatureEnhancement.enhanceSignature.receiverTypeEnhancement.1();
    }

    public SignatureEnhancement.enhanceSignature.receiverTypeEnhancement.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((c)object0));
    }

    public final L invoke(c c0) {
        A.checkNotNullParameter(c0, "it");
        k0 k00 = c0.getExtensionReceiverParameter();
        A.checkNotNull(k00);
        L l0 = ((g)k00).getType();
        A.checkNotNullExpressionValue(l0, "it.extensionReceiverParameter!!.type");
        return l0;
    }
}


package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.U0;

final class SignatureEnhancement.containsFunctionN.1 extends Lambda implements l {
    public static final SignatureEnhancement.containsFunctionN.1 INSTANCE;

    static {
        SignatureEnhancement.containsFunctionN.1.INSTANCE = new SignatureEnhancement.containsFunctionN.1();
    }

    public SignatureEnhancement.containsFunctionN.1() {
        super(1);
    }

    public final Boolean invoke(U0 u00) {
        h h0 = u00.getConstructor().getDeclarationDescriptor();
        if(h0 == null) {
            return false;
        }
        return !A.areEqual(h0.getName(), f.INSTANCE.getFUNCTION_N_FQ_NAME().shortName()) || !A.areEqual(DescriptorUtilsKt.fqNameOrNull(h0), f.INSTANCE.getFUNCTION_N_FQ_NAME()) ? false : true;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((U0)object0));
    }
}


package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;

final class PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.2.1 extends Lambda implements l {
    final SignatureBuildingComponents $this_signatures;

    public PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.2.1(SignatureBuildingComponents signatureBuildingComponents0) {
        this.$this_signatures = signatureBuildingComponents0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((m)object0));
        return L.INSTANCE;
    }

    public final void invoke(m m0) {
        A.checkNotNullParameter(m0, "$this$function");
        m0.returns(this.$this_signatures.javaUtil("Spliterator"), new h[]{k.access$getNOT_PLATFORM$p(), k.access$getNOT_PLATFORM$p()});
    }
}


package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

final class PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.13.1 extends Lambda implements l {
    final String $JLObject;

    public PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.13.1(String s) {
        this.$JLObject = s;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((m)object0));
        return L.INSTANCE;
    }

    public final void invoke(m m0) {
        A.checkNotNullParameter(m0, "$this$function");
        m0.parameter(this.$JLObject, new h[]{k.access$getNOT_PLATFORM$p()});
        m0.parameter(this.$JLObject, new h[]{k.access$getNOT_PLATFORM$p()});
        m0.returns(this.$JLObject, new h[]{k.access$getNOT_PLATFORM$p()});
    }
}


package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

final class PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.6.2 extends Lambda implements l {
    final String $JLObject;
    final String $JUOptional;

    public PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE.1.1.6.2(String s, String s1) {
        this.$JLObject = s;
        this.$JUOptional = s1;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((m)object0));
        return L.INSTANCE;
    }

    public final void invoke(m m0) {
        A.checkNotNullParameter(m0, "$this$function");
        m0.parameter(this.$JLObject, new h[]{k.access$getNOT_NULLABLE$p()});
        m0.returns(this.$JUOptional, new h[]{k.access$getNOT_PLATFORM$p(), k.access$getNOT_NULLABLE$p()});
    }
}


package androidx.compose.ui.text;

import U7.p;
import androidx.compose.runtime.saveable.l;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.u1;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.style.G;
import androidx.compose.ui.text.style.b;
import androidx.compose.ui.text.style.z;
import f0.g;
import g0.E;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/ui/text/S;", "it", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/ui/text/S;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.SpanStyleSaver.1 extends Lambda implements p {
    public static final SaversKt.SpanStyleSaver.1 INSTANCE;

    static {
        SaversKt.SpanStyleSaver.1.INSTANCE = new SaversKt.SpanStyleSaver.1();
    }

    public SaversKt.SpanStyleSaver.1() {
        super(2);
    }

    public final Object invoke(l l0, S s0) {
        return h0.arrayListOf(new Object[]{Q.save(b0.box-impl(s0.getColor-0d7_KjU()), Q.getSaver(b0.Companion), l0), Q.save(E.box-impl(s0.getFontSize-XSAIIZE()), Q.getSaver(E.Companion), l0), Q.save(s0.getFontWeight(), Q.getSaver(T.Companion), l0), Q.save(s0.getFontStyle-4Lr2A7w()), Q.save(s0.getFontSynthesis-ZQGJjVo()), -1, Q.save(s0.getFontFeatureSettings()), Q.save(E.box-impl(s0.getLetterSpacing-XSAIIZE()), Q.getSaver(E.Companion), l0), Q.save(s0.getBaselineShift-5SSeXJ0(), Q.getSaver(b.Companion), l0), Q.save(s0.getTextGeometricTransform(), Q.getSaver(G.Companion), l0), Q.save(s0.getLocaleList(), Q.getSaver(g.Companion), l0), Q.save(b0.box-impl(s0.getBackground-0d7_KjU()), Q.getSaver(b0.Companion), l0), Q.save(s0.getTextDecoration(), Q.getSaver(z.Companion), l0), Q.save(s0.getShadow(), Q.getSaver(u1.Companion), l0)});
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((S)object1));
    }
}


package androidx.compose.ui.text;

import U7.p;
import androidx.compose.runtime.saveable.l;
import androidx.compose.ui.text.style.B;
import androidx.compose.ui.text.style.J;
import androidx.compose.ui.text.style.x;
import g0.E;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/ui/text/C;", "it", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/ui/text/C;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.ParagraphStyleSaver.1 extends Lambda implements p {
    public static final SaversKt.ParagraphStyleSaver.1 INSTANCE;

    static {
        SaversKt.ParagraphStyleSaver.1.INSTANCE = new SaversKt.ParagraphStyleSaver.1();
    }

    public SaversKt.ParagraphStyleSaver.1() {
        super(2);
    }

    public final Object invoke(l l0, C c0) {
        return h0.arrayListOf(new Object[]{Q.save(x.box-impl(c0.getTextAlign-e0LSkKk())), Q.save(B.box-impl(c0.getTextDirection-s_7X-co())), Q.save(E.box-impl(c0.getLineHeight-XSAIIZE()), Q.getSaver(E.Companion), l0), Q.save(c0.getTextIndent(), Q.getSaver(J.Companion), l0)});
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((C)object1));
    }
}


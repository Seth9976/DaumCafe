package androidx.compose.ui.text;

import U7.p;
import androidx.compose.runtime.saveable.l;
import g0.E;
import g0.H;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Lg0/E;", "it", "", "invoke-mpE4wyQ", "(Landroidx/compose/runtime/saveable/l;J)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.TextUnitSaver.1 extends Lambda implements p {
    public static final SaversKt.TextUnitSaver.1 INSTANCE;

    static {
        SaversKt.TextUnitSaver.1.INSTANCE = new SaversKt.TextUnitSaver.1();
    }

    public SaversKt.TextUnitSaver.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke-mpE4wyQ(((l)object0), ((E)object1).unbox-impl());
    }

    public final Object invoke-mpE4wyQ(l l0, long v) {
        return E.equals-impl0(v, E.Companion.getUnspecified-XSAIIZE()) ? false : h0.arrayListOf(new Object[]{E.getValue-impl(v), Q.save(H.box-impl(E.getType-UIouoOA(v)))});
    }
}


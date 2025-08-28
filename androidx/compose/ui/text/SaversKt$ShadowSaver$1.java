package androidx.compose.ui.text;

import O.i;
import U7.p;
import androidx.compose.runtime.saveable.l;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.u1;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/ui/graphics/u1;", "it", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/ui/graphics/u1;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.ShadowSaver.1 extends Lambda implements p {
    public static final SaversKt.ShadowSaver.1 INSTANCE;

    static {
        SaversKt.ShadowSaver.1.INSTANCE = new SaversKt.ShadowSaver.1();
    }

    public SaversKt.ShadowSaver.1() {
        super(2);
    }

    public final Object invoke(l l0, u1 u10) {
        return h0.arrayListOf(new Object[]{Q.save(b0.box-impl(u10.getColor-0d7_KjU()), Q.getSaver(b0.Companion), l0), Q.save(i.box-impl(u10.getOffset-F1C5BW0()), Q.getSaver(i.Companion), l0), Q.save(u10.getBlurRadius())});
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((u1)object1));
    }
}


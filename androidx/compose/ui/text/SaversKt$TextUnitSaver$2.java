package androidx.compose.ui.text;

import U7.l;
import g0.E;
import g0.F;
import g0.H;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lg0/E;", "invoke-XNhUCwk", "(Ljava/lang/Object;)Lg0/E;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.TextUnitSaver.2 extends Lambda implements l {
    public static final SaversKt.TextUnitSaver.2 INSTANCE;

    static {
        SaversKt.TextUnitSaver.2.INSTANCE = new SaversKt.TextUnitSaver.2();
    }

    public SaversKt.TextUnitSaver.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke-XNhUCwk(object0);
    }

    public final E invoke-XNhUCwk(Object object0) {
        if(A.areEqual(object0, Boolean.FALSE)) {
            return E.box-impl(E.Companion.getUnspecified-XSAIIZE());
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        Object object1 = ((List)object0).get(0);
        H h0 = null;
        Float float0 = object1 == null ? null : ((Float)object1);
        A.checkNotNull(float0);
        float f = float0.floatValue();
        Object object2 = ((List)object0).get(1);
        if(object2 != null) {
            h0 = (H)object2;
        }
        A.checkNotNull(h0);
        return E.box-impl(F.TextUnit-anM5pPY(f, h0.unbox-impl()));
    }
}


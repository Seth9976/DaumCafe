package androidx.compose.ui.text;

import O.i;
import O.j;
import U7.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "LO/i;", "invoke-x-9fifI", "(Ljava/lang/Object;)LO/i;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.OffsetSaver.2 extends Lambda implements l {
    public static final SaversKt.OffsetSaver.2 INSTANCE;

    static {
        SaversKt.OffsetSaver.2.INSTANCE = new SaversKt.OffsetSaver.2();
    }

    public SaversKt.OffsetSaver.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke-x-9fifI(object0);
    }

    public final i invoke-x-9fifI(Object object0) {
        if(A.areEqual(object0, Boolean.FALSE)) {
            return i.box-impl(i.Companion.getUnspecified-F1C5BW0());
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        Object object1 = ((List)object0).get(0);
        Float float0 = null;
        Float float1 = object1 == null ? null : ((Float)object1);
        A.checkNotNull(float1);
        float f = float1.floatValue();
        Object object2 = ((List)object0).get(1);
        if(object2 != null) {
            float0 = (Float)object2;
        }
        A.checkNotNull(float0);
        return i.box-impl(j.Offset(f, float0.floatValue()));
    }
}


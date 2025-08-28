package androidx.compose.ui.text;

import O.i;
import U7.p;
import androidx.compose.runtime.saveable.l;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "LO/i;", "it", "", "invoke-Uv8p0NA", "(Landroidx/compose/runtime/saveable/l;J)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.OffsetSaver.1 extends Lambda implements p {
    public static final SaversKt.OffsetSaver.1 INSTANCE;

    static {
        SaversKt.OffsetSaver.1.INSTANCE = new SaversKt.OffsetSaver.1();
    }

    public SaversKt.OffsetSaver.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke-Uv8p0NA(((l)object0), ((i)object1).unbox-impl());
    }

    public final Object invoke-Uv8p0NA(l l0, long v) {
        return i.equals-impl0(v, i.Companion.getUnspecified-F1C5BW0()) ? false : h0.arrayListOf(new Float[]{i.getX-impl(v), i.getY-impl(v)});
    }
}


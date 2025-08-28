package androidx.compose.ui.text;

import U7.l;
import androidx.compose.runtime.saveable.i;
import f0.e;
import f0.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lf0/g;", "invoke", "(Ljava/lang/Object;)Lf0/g;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.LocaleListSaver.2 extends Lambda implements l {
    public static final SaversKt.LocaleListSaver.2 INSTANCE;

    static {
        SaversKt.LocaleListSaver.2.INSTANCE = new SaversKt.LocaleListSaver.2();
    }

    public SaversKt.LocaleListSaver.2() {
        super(1);
    }

    public final g invoke(Object object0) {
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        ArrayList arrayList0 = new ArrayList(((List)object0).size());
        int v = ((List)object0).size();
        for(int v1 = 0; v1 < v; ++v1) {
            Object object1 = ((List)object0).get(v1);
            i i0 = Q.getSaver(e.Companion);
            e e0 = A.areEqual(object1, Boolean.FALSE) && !(i0 instanceof v) || object1 == null ? null : ((e)i0.restore(object1));
            A.checkNotNull(e0);
            arrayList0.add(e0);
        }
        return new g(arrayList0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}


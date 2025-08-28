package androidx.compose.ui.text;

import U7.p;
import androidx.compose.runtime.saveable.l;
import f0.e;
import f0.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Lf0/g;", "it", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Lf0/g;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.LocaleListSaver.1 extends Lambda implements p {
    public static final SaversKt.LocaleListSaver.1 INSTANCE;

    static {
        SaversKt.LocaleListSaver.1.INSTANCE = new SaversKt.LocaleListSaver.1();
    }

    public SaversKt.LocaleListSaver.1() {
        super(2);
    }

    public final Object invoke(l l0, g g0) {
        List list0 = g0.getLocaleList();
        Object object0 = new ArrayList(list0.size());
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((Collection)object0).add(Q.save(((e)list0.get(v1)), Q.getSaver(e.Companion), l0));
        }
        return object0;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((g)object1));
    }
}


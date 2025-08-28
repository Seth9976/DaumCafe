package androidx.compose.runtime.saveable;

import U7.l;
import U7.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public abstract class ListSaverKt {
    public static final i listSaver(p p0, l l0) {
        androidx.compose.runtime.saveable.ListSaverKt.listSaver.1 listSaverKt$listSaver$10 = new p(p0) {
            final p $save;

            {
                this.$save = p0;
                super(2);
            }

            public final Object invoke(androidx.compose.runtime.saveable.l l0, Object object0) {
                List list0 = (List)this.$save.invoke(l0, object0);
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    Object object1 = list0.get(v1);
                    if(object1 != null && !((SaveableHolder)l0).canBeSaved(object1)) {
                        throw new IllegalArgumentException("item can\'t be saved");
                    }
                }
                return !list0.isEmpty() ? new ArrayList(list0) : null;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((androidx.compose.runtime.saveable.l)object0), object1);
            }
        };
        A.checkNotNull(l0, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, Original of androidx.compose.runtime.saveable.ListSaverKt.listSaver?>");
        return k.Saver(listSaverKt$listSaver$10, ((l)M.beforeCheckcastToFunctionOfArity(l0, 1)));
    }
}


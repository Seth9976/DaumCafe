package androidx.compose.foundation.lazy.layout;

import U7.l;
import U7.p;
import androidx.compose.runtime.saveable.e;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.saveable.k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class LazySaveableStateHolder.Companion {
    public LazySaveableStateHolder.Companion(s s0) {
        super();
    }

    public final i saver(e e0) {
        androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.Companion.saver.2 lazySaveableStateHolder$Companion$saver$20 = new l() {
            final e $parentRegistry;

            {
                this.$parentRegistry = e0;
                super(1);
            }

            public final LazySaveableStateHolder invoke(Map map0) {
                return new LazySaveableStateHolder(this.$parentRegistry, map0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Map)object0));
            }
        };
        return k.Saver(androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.Companion.saver.1.INSTANCE, lazySaveableStateHolder$Companion$saver$20);

        @Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\t\u001A\u0018\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/foundation/lazy/layout/LazySaveableStateHolder;", "it", "", "", "", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/foundation/lazy/layout/LazySaveableStateHolder;)Ljava/util/Map;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.Companion.saver.1 extends Lambda implements p {
            public static final androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.Companion.saver.1 INSTANCE;

            static {
                androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.Companion.saver.1.INSTANCE = new androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.Companion.saver.1();
            }

            public androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.Companion.saver.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((androidx.compose.runtime.saveable.l)object0), ((LazySaveableStateHolder)object1));
            }

            public final Map invoke(androidx.compose.runtime.saveable.l l0, LazySaveableStateHolder lazySaveableStateHolder0) {
                Map map0 = lazySaveableStateHolder0.performSave();
                return map0.isEmpty() ? null : map0;
            }
        }

    }
}


package androidx.compose.material3;

import U7.l;
import U7.p;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.saveable.k;
import g0.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class SwipeToDismissBoxState.Companion {
    public SwipeToDismissBoxState.Companion(s s0) {
        super();
    }

    public final i Saver(l l0, l l1, e e0) {
        androidx.compose.material3.SwipeToDismissBoxState.Companion.Saver.2 swipeToDismissBoxState$Companion$Saver$20 = new l(l0, l1) {
            final l $confirmValueChange;
            final e $density;
            final l $positionalThreshold;

            {
                this.$density = e0;
                this.$confirmValueChange = l0;
                this.$positionalThreshold = l1;
                super(1);
            }

            public final SwipeToDismissBoxState invoke(SwipeToDismissBoxValue swipeToDismissBoxValue0) {
                return new SwipeToDismissBoxState(swipeToDismissBoxValue0, this.$density, this.$confirmValueChange, this.$positionalThreshold);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((SwipeToDismissBoxValue)object0));
            }
        };
        return k.Saver(androidx.compose.material3.SwipeToDismissBoxState.Companion.Saver.1.INSTANCE, swipeToDismissBoxState$Companion$Saver$20);

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/material3/SwipeToDismissBoxState;", "it", "Landroidx/compose/material3/SwipeToDismissBoxValue;", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/material3/SwipeToDismissBoxState;)Landroidx/compose/material3/SwipeToDismissBoxValue;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.SwipeToDismissBoxState.Companion.Saver.1 extends Lambda implements p {
            public static final androidx.compose.material3.SwipeToDismissBoxState.Companion.Saver.1 INSTANCE;

            static {
                androidx.compose.material3.SwipeToDismissBoxState.Companion.Saver.1.INSTANCE = new androidx.compose.material3.SwipeToDismissBoxState.Companion.Saver.1();
            }

            public androidx.compose.material3.SwipeToDismissBoxState.Companion.Saver.1() {
                super(2);
            }

            public final SwipeToDismissBoxValue invoke(androidx.compose.runtime.saveable.l l0, SwipeToDismissBoxState swipeToDismissBoxState0) {
                return swipeToDismissBoxState0.getCurrentValue();
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((androidx.compose.runtime.saveable.l)object0), ((SwipeToDismissBoxState)object1));
            }
        }

    }
}


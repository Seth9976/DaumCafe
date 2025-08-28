package androidx.compose.material3;

import U7.p;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.saveable.k;
import androidx.compose.runtime.saveable.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class TimePickerStateImpl.Companion {
    public TimePickerStateImpl.Companion(s s0) {
        super();
    }

    public final i Saver() {
        return k.Saver(androidx.compose.material3.TimePickerStateImpl.Companion.Saver.1.INSTANCE, androidx.compose.material3.TimePickerStateImpl.Companion.Saver.2.INSTANCE);

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/material3/M2;", "it", "", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/material3/M2;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.TimePickerStateImpl.Companion.Saver.1 extends Lambda implements p {
            public static final androidx.compose.material3.TimePickerStateImpl.Companion.Saver.1 INSTANCE;

            static {
                androidx.compose.material3.TimePickerStateImpl.Companion.Saver.1.INSTANCE = new androidx.compose.material3.TimePickerStateImpl.Companion.Saver.1();
            }

            public androidx.compose.material3.TimePickerStateImpl.Companion.Saver.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((l)object0), ((M2)object1));
            }

            public final List invoke(l l0, M2 m20) {
                return h0.listOf(new Object[]{m20.getHour(), m20.getMinute(), Boolean.valueOf(m20.is24hour())});
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u00032\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "value", "Landroidx/compose/material3/M2;", "invoke", "(Ljava/util/List;)Landroidx/compose/material3/M2;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.TimePickerStateImpl.Companion.Saver.2 extends Lambda implements U7.l {
            public static final androidx.compose.material3.TimePickerStateImpl.Companion.Saver.2 INSTANCE;

            static {
                androidx.compose.material3.TimePickerStateImpl.Companion.Saver.2.INSTANCE = new androidx.compose.material3.TimePickerStateImpl.Companion.Saver.2();
            }

            public androidx.compose.material3.TimePickerStateImpl.Companion.Saver.2() {
                super(1);
            }

            public final M2 invoke(List list0) {
                Object object0 = list0.get(0);
                A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
                Object object1 = list0.get(1);
                A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Int");
                Object object2 = list0.get(2);
                A.checkNotNull(object2, "null cannot be cast to non-null type kotlin.Boolean");
                return new M2(((int)(((Integer)object0))), ((int)(((Integer)object1))), ((Boolean)object2).booleanValue());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((List)object0));
            }
        }

    }
}


package androidx.compose.material3;

import U7.l;
import U7.p;
import Z7.q;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.i;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class DateRangePickerStateImpl.Companion {
    public DateRangePickerStateImpl.Companion(s s0) {
        super();
    }

    public final i Saver(Z1 z10, Locale locale0) {
        androidx.compose.material3.DateRangePickerStateImpl.Companion.Saver.2 dateRangePickerStateImpl$Companion$Saver$20 = new l(locale0) {
            final Locale $locale;
            final Z1 $selectableDates;

            {
                this.$selectableDates = z10;
                this.$locale = locale0;
                super(1);
            }

            public final j0 invoke(List list0) {
                Object object0 = list0.get(0);
                Object object1 = list0.get(1);
                Object object2 = list0.get(2);
                Object object3 = list0.get(3);
                A.checkNotNull(object3, "null cannot be cast to non-null type kotlin.Int");
                Object object4 = list0.get(4);
                A.checkNotNull(object4, "null cannot be cast to non-null type kotlin.Int");
                q q0 = new q(((int)(((Integer)object3))), ((int)(((Integer)object4))));
                Object object5 = list0.get(5);
                A.checkNotNull(object5, "null cannot be cast to non-null type kotlin.Int");
                return new j0(((Long)object0), ((Long)object1), ((Long)object2), q0, q0.constructor-impl(((int)(((Integer)object5)))), this.$selectableDates, this.$locale, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((List)object0));
            }
        };
        return ListSaverKt.listSaver(androidx.compose.material3.DateRangePickerStateImpl.Companion.Saver.1.INSTANCE, dateRangePickerStateImpl$Companion$Saver$20);

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/material3/j0;", "it", "", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/material3/j0;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.DateRangePickerStateImpl.Companion.Saver.1 extends Lambda implements p {
            public static final androidx.compose.material3.DateRangePickerStateImpl.Companion.Saver.1 INSTANCE;

            static {
                androidx.compose.material3.DateRangePickerStateImpl.Companion.Saver.1.INSTANCE = new androidx.compose.material3.DateRangePickerStateImpl.Companion.Saver.1();
            }

            public androidx.compose.material3.DateRangePickerStateImpl.Companion.Saver.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((androidx.compose.runtime.saveable.l)object0), ((j0)object1));
            }

            public final List invoke(androidx.compose.runtime.saveable.l l0, j0 j00) {
                return h0.listOf(new Object[]{j00.getSelectedStartDateMillis(), j00.getSelectedEndDateMillis(), j00.getDisplayedMonthMillis(), j00.getYearRange().getFirst(), j00.getYearRange().getLast(), j00.getDisplayMode-jFl-4v0()});
            }
        }

    }
}


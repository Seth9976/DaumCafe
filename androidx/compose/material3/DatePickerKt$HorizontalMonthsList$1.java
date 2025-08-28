package androidx.compose.material3;

import U7.a;
import U7.l;
import U7.p;
import U7.r;
import Z7.q;
import androidx.compose.foundation.gestures.E;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.internal.m;
import androidx.compose.material3.internal.n;
import androidx.compose.material3.internal.s;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DatePickerKt.HorizontalMonthsList.1 extends Lambda implements p {
    final n $calendarModel;
    final DatePickerColors $colors;
    final d0 $dateFormatter;
    final s $firstMonth;
    final LazyListState $lazyListState;
    final l $onDateSelectionChange;
    final Z1 $selectableDates;
    final Long $selectedDateMillis;
    final m $today;
    final q $yearRange;

    public DatePickerKt.HorizontalMonthsList.1(LazyListState lazyListState0, q q0, n n0, s s0, l l0, m m0, Long long0, d0 d00, Z1 z10, DatePickerColors datePickerColors0) {
        this.$lazyListState = lazyListState0;
        this.$yearRange = q0;
        this.$calendarModel = n0;
        this.$firstMonth = s0;
        this.$onDateSelectionChange = l0;
        this.$today = m0;
        this.$selectedDateMillis = long0;
        this.$dateFormatter = d00;
        this.$selectableDates = z10;
        this.$colors = datePickerColors0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
            return;
        }
        w w0 = androidx.compose.ui.semantics.q.semantics$default(w.Companion, false, androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.INSTANCE, 1, null);
        LazyListState lazyListState0 = this.$lazyListState;
        E e0 = DatePickerDefaults.INSTANCE.rememberSnapFlingBehavior$material3_release(lazyListState0, null, o0, 0x180, 2);
        boolean z = ((androidx.compose.runtime.s)o0).changedInstance(this.$yearRange);
        boolean z1 = ((androidx.compose.runtime.s)o0).changedInstance(this.$calendarModel);
        boolean z2 = ((androidx.compose.runtime.s)o0).changed(this.$firstMonth);
        boolean z3 = ((androidx.compose.runtime.s)o0).changed(this.$onDateSelectionChange);
        boolean z4 = ((androidx.compose.runtime.s)o0).changed(this.$today);
        boolean z5 = ((androidx.compose.runtime.s)o0).changed(this.$selectedDateMillis);
        boolean z6 = ((androidx.compose.runtime.s)o0).changedInstance(this.$dateFormatter);
        boolean z7 = ((androidx.compose.runtime.s)o0).changed(this.$selectableDates);
        boolean z8 = ((androidx.compose.runtime.s)o0).changed(this.$colors);
        q q0 = this.$yearRange;
        n n0 = this.$calendarModel;
        s s0 = this.$firstMonth;
        l l0 = this.$onDateSelectionChange;
        m m0 = this.$today;
        Long long0 = this.$selectedDateMillis;
        d0 d00 = this.$dateFormatter;
        Z1 z10 = this.$selectableDates;
        DatePickerColors datePickerColors0 = this.$colors;
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((z | z1 | z2 | z3 | z4 | z5 | z6 | z7 | z8) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new l(n0, s0, l0, m0, long0, d00, z10, datePickerColors0) {
                final n $calendarModel;
                final DatePickerColors $colors;
                final d0 $dateFormatter;
                final s $firstMonth;
                final l $onDateSelectionChange;
                final Z1 $selectableDates;
                final Long $selectedDateMillis;
                final m $today;
                final q $yearRange;

                {
                    this.$yearRange = q0;
                    this.$calendarModel = n0;
                    this.$firstMonth = s0;
                    this.$onDateSelectionChange = l0;
                    this.$today = m0;
                    this.$selectedDateMillis = long0;
                    this.$dateFormatter = d00;
                    this.$selectableDates = z10;
                    this.$colors = datePickerColors0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((LazyListScope)object0));
                    return L.INSTANCE;
                }

                public final void invoke(LazyListScope lazyListScope0) {
                    LazyListScope.items$default(lazyListScope0, DatePickerKt.numberOfMonthsInRange(this.$yearRange), null, null, b.composableLambdaInstance(1137566309, true, new r(this.$firstMonth, this.$onDateSelectionChange, this.$today, this.$selectedDateMillis, this.$dateFormatter, this.$selectableDates, this.$colors) {
                        final n $calendarModel;
                        final DatePickerColors $colors;
                        final d0 $dateFormatter;
                        final s $firstMonth;
                        final l $onDateSelectionChange;
                        final Z1 $selectableDates;
                        final Long $selectedDateMillis;
                        final m $today;

                        {
                            this.$calendarModel = n0;
                            this.$firstMonth = s0;
                            this.$onDateSelectionChange = l0;
                            this.$today = m0;
                            this.$selectedDateMillis = long0;
                            this.$dateFormatter = d00;
                            this.$selectableDates = z10;
                            this.$colors = datePickerColors0;
                            super(4);
                        }

                        @Override  // U7.r
                        public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                            this.invoke(((androidx.compose.foundation.lazy.b)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.lazy.b b0, int v, o o0, int v1) {
                            int v2 = (v1 & 6) == 0 ? v1 | (((androidx.compose.runtime.s)o0).changed(b0) ? 4 : 2) : v1;
                            if((v1 & 0x30) == 0) {
                                v2 |= (((androidx.compose.runtime.s)o0).changed(v) ? 0x20 : 16);
                            }
                            if((v2 & 0x93) == 0x92 && ((androidx.compose.runtime.s)o0).getSkipping()) {
                                ((androidx.compose.runtime.s)o0).skipToGroupEnd();
                                return;
                            }
                            s s0 = this.$calendarModel.plusMonths(this.$firstMonth, v);
                            w w0 = androidx.compose.foundation.lazy.b.fillParentMaxWidth$default(b0, w.Companion, 0.0f, 1, null);
                            l l0 = this.$onDateSelectionChange;
                            m m0 = this.$today;
                            Long long0 = this.$selectedDateMillis;
                            d0 d00 = this.$dateFormatter;
                            Z1 z10 = this.$selectableDates;
                            DatePickerColors datePickerColors0 = this.$colors;
                            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                            int v3 = k.getCurrentCompositeKeyHash(o0, 0);
                            F f0 = ((androidx.compose.runtime.s)o0).getCurrentCompositionLocalMap();
                            w w1 = androidx.compose.ui.n.materializeModifier(((androidx.compose.runtime.s)o0), w0);
                            f f1 = androidx.compose.ui.node.g.Companion;
                            a a0 = f1.getConstructor();
                            if(((androidx.compose.runtime.s)o0).getApplier() == null) {
                                k.invalidApplier();
                            }
                            ((androidx.compose.runtime.s)o0).startReusableNode();
                            if(((androidx.compose.runtime.s)o0).getInserting()) {
                                ((androidx.compose.runtime.s)o0).createNode(a0);
                            }
                            else {
                                ((androidx.compose.runtime.s)o0).useNode();
                            }
                            o o1 = Updater.constructor-impl(((androidx.compose.runtime.s)o0));
                            p p0 = z.e(f1, o1, n00, o1, f0);
                            if(((androidx.compose.runtime.s)o1).getInserting() || !A.areEqual(((androidx.compose.runtime.s)o1).rememberedValue(), v3)) {
                                z.w(v3, ((androidx.compose.runtime.s)o1), v3, p0);
                            }
                            Updater.set-impl(((androidx.compose.runtime.s)o1), w1, f1.getSetModifier());
                            DatePickerKt.Month(s0, l0, m0.getUtcTimeMillis(), long0, null, null, d00, z10, datePickerColors0, ((androidx.compose.runtime.s)o0), 0x36000);
                            ((androidx.compose.runtime.s)o0).endNode();
                        }
                    }), 6, null);
                }
            };
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        LazyDslKt.LazyRow(w0, lazyListState0, null, false, null, null, e0, false, ((l)object0), ((androidx.compose.runtime.s)o0), 0, 0xBC);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1 extends Lambda implements l {
            public static final androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1 INSTANCE;

            static {
                androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.INSTANCE = new androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1();
            }

            public androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setHorizontalScrollAxisRange(w0, new androidx.compose.ui.semantics.m(androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.1.INSTANCE, androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.2.INSTANCE, false, 4, null));

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
                final class androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.1 extends Lambda implements a {
                    public static final androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.1 INSTANCE;

                    static {
                        androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.1.INSTANCE = new androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.1();
                    }

                    public androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.1() {
                        super(0);
                    }

                    public final Float invoke() {
                        return 0.0f;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                }


                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
                final class androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.2 extends Lambda implements a {
                    public static final androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.2 INSTANCE;

                    static {
                        androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.2.INSTANCE = new androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.2();
                    }

                    public androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.2() {
                        super(0);
                    }

                    public final Float invoke() {
                        return 0.0f;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                }

            }
        }

    }
}


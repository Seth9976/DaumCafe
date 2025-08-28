package androidx.compose.material3;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import U7.r;
import Z7.q;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.internal.P;
import androidx.compose.material3.internal.m;
import androidx.compose.material3.internal.n;
import androidx.compose.material3.internal.s;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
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
import java.util.List;
import java.util.Locale;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DateRangePickerKt.VerticalMonthsList.1 extends Lambda implements p {
    final n $calendarModel;
    final DatePickerColors $colors;
    final d0 $dateFormatter;
    final s $firstMonth;
    final LazyListState $lazyListState;
    final p $onDatesSelectionChange;
    final Z1 $selectableDates;
    final Long $selectedEndDateMillis;
    final Long $selectedStartDateMillis;
    final m $today;
    final q $yearRange;

    public DateRangePickerKt.VerticalMonthsList.1(Long long0, Long long1, p p0, LazyListState lazyListState0, q q0, n n0, s s0, d0 d00, DatePickerColors datePickerColors0, m m0, Z1 z10) {
        this.$selectedStartDateMillis = long0;
        this.$selectedEndDateMillis = long1;
        this.$onDatesSelectionChange = p0;
        this.$lazyListState = lazyListState0;
        this.$yearRange = q0;
        this.$calendarModel = n0;
        this.$firstMonth = s0;
        this.$dateFormatter = d00;
        this.$colors = datePickerColors0;
        this.$today = m0;
        this.$selectableDates = z10;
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
        androidx.compose.runtime.s s0 = (androidx.compose.runtime.s)o0;
        Object object0 = s0.rememberedValue();
        androidx.compose.runtime.n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s0), s0);
        }
        V v1 = ((I)object0).getCoroutineScope();
        String s1 = P.getString-2EP1pXo(G1.m3c_date_range_picker_scroll_to_previous_month, s0, 0);
        String s2 = P.getString-2EP1pXo(G1.m3c_date_range_picker_scroll_to_next_month, s0, 0);
        boolean z = s0.changed(this.$selectedStartDateMillis);
        boolean z1 = s0.changed(this.$selectedEndDateMillis);
        boolean z2 = s0.changed(this.$onDatesSelectionChange);
        Long long0 = this.$selectedStartDateMillis;
        Long long1 = this.$selectedEndDateMillis;
        p p0 = this.$onDatesSelectionChange;
        Object object1 = s0.rememberedValue();
        if((z | z1 | z2) != 0 || object1 == n0.getEmpty()) {
            object1 = new l(long1, p0) {
                final p $onDatesSelectionChange;
                final Long $selectedEndDateMillis;
                final Long $selectedStartDateMillis;

                {
                    this.$selectedStartDateMillis = long0;
                    this.$selectedEndDateMillis = long1;
                    this.$onDatesSelectionChange = p0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Number)object0).longValue());
                    return L.INSTANCE;
                }

                public final void invoke(long v) {
                    DateRangePickerKt.access$updateDateSelection(v, this.$selectedStartDateMillis, this.$selectedEndDateMillis, this.$onDatesSelectionChange);
                }
            };
            s0.updateRememberedValue(object1);
        }
        List list0 = DateRangePickerKt.access$customScrollActions(this.$lazyListState, v1, s1, s2);
        w w0 = androidx.compose.ui.semantics.q.semantics$default(w.Companion, false, androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.INSTANCE, 1, null);
        boolean z3 = s0.changedInstance(this.$yearRange);
        boolean z4 = s0.changedInstance(this.$calendarModel);
        boolean z5 = s0.changed(this.$firstMonth);
        boolean z6 = s0.changedInstance(this.$dateFormatter);
        boolean z7 = s0.changedInstance(list0);
        boolean z8 = s0.changed(this.$colors);
        boolean z9 = s0.changed(this.$selectedStartDateMillis);
        boolean z10 = s0.changed(this.$selectedEndDateMillis);
        boolean z11 = s0.changed(((l)object1));
        boolean z12 = s0.changed(this.$today);
        boolean z13 = s0.changed(this.$selectableDates);
        q q0 = this.$yearRange;
        n n1 = this.$calendarModel;
        s s3 = this.$firstMonth;
        Long long2 = this.$selectedStartDateMillis;
        Long long3 = this.$selectedEndDateMillis;
        m m0 = this.$today;
        d0 d00 = this.$dateFormatter;
        Z1 z10_1 = this.$selectableDates;
        LazyListState lazyListState0 = this.$lazyListState;
        DatePickerColors datePickerColors0 = this.$colors;
        Object object2 = s0.rememberedValue();
        if((z3 | z4 | z5 | z6 | z7 | z8 | z9 | z10 | z11 | z12 | z13) != 0 || object2 == n0.getEmpty()) {
            object2 = new l(n1, s3, long2, long3, ((l)object1), m0, d00, z10_1, datePickerColors0, list0) {
                final n $calendarModel;
                final DatePickerColors $colors;
                final List $customAccessibilityAction;
                final d0 $dateFormatter;
                final s $firstMonth;
                final l $onDateSelectionChange;
                final Z1 $selectableDates;
                final Long $selectedEndDateMillis;
                final Long $selectedStartDateMillis;
                final m $today;
                final q $yearRange;

                {
                    this.$yearRange = q0;
                    this.$calendarModel = n0;
                    this.$firstMonth = s0;
                    this.$selectedStartDateMillis = long0;
                    this.$selectedEndDateMillis = long1;
                    this.$onDateSelectionChange = l0;
                    this.$today = m0;
                    this.$dateFormatter = d00;
                    this.$selectableDates = z10;
                    this.$colors = datePickerColors0;
                    this.$customAccessibilityAction = list0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((LazyListScope)object0));
                    return L.INSTANCE;
                }

                public final void invoke(LazyListScope lazyListScope0) {
                    LazyListScope.items$default(lazyListScope0, DatePickerKt.numberOfMonthsInRange(this.$yearRange), null, null, b.composableLambdaInstance(0xABBFAE3B, true, new r(this.$firstMonth, this.$selectedStartDateMillis, this.$selectedEndDateMillis, this.$onDateSelectionChange, this.$today, this.$dateFormatter, this.$selectableDates, this.$colors, this.$customAccessibilityAction) {
                        final n $calendarModel;
                        final DatePickerColors $colors;
                        final List $customAccessibilityAction;
                        final d0 $dateFormatter;
                        final s $firstMonth;
                        final l $onDateSelectionChange;
                        final Z1 $selectableDates;
                        final Long $selectedEndDateMillis;
                        final Long $selectedStartDateMillis;
                        final m $today;

                        {
                            this.$calendarModel = n0;
                            this.$firstMonth = s0;
                            this.$selectedStartDateMillis = long0;
                            this.$selectedEndDateMillis = long1;
                            this.$onDateSelectionChange = l0;
                            this.$today = m0;
                            this.$dateFormatter = d00;
                            this.$selectableDates = z10;
                            this.$colors = datePickerColors0;
                            this.$customAccessibilityAction = list0;
                            super(4);
                        }

                        @Override  // U7.r
                        public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                            this.invoke(((androidx.compose.foundation.lazy.b)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.lazy.b b0, int v, o o0, int v1) {
                            b2 b20;
                            l l1;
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
                            Long long0 = this.$selectedStartDateMillis;
                            Long long1 = this.$selectedEndDateMillis;
                            l l0 = this.$onDateSelectionChange;
                            m m0 = this.$today;
                            d0 d00 = this.$dateFormatter;
                            DatePickerColors datePickerColors0 = this.$colors;
                            List list0 = this.$customAccessibilityAction;
                            n n0 = this.$calendarModel;
                            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), o0, 0);
                            int v3 = k.getCurrentCompositeKeyHash(o0, 0);
                            androidx.compose.runtime.F f0 = ((androidx.compose.runtime.s)o0).getCurrentCompositionLocalMap();
                            w w1 = androidx.compose.ui.n.materializeModifier(((androidx.compose.runtime.s)o0), w0);
                            f f1 = androidx.compose.ui.node.g.Companion;
                            Z1 z10 = this.$selectableDates;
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
                            if(((androidx.compose.runtime.s)o1).getInserting()) {
                                l1 = l0;
                                z.w(v3, ((androidx.compose.runtime.s)o1), v3, p0);
                            }
                            else {
                                l1 = l0;
                                if(!A.areEqual(((androidx.compose.runtime.s)o1).rememberedValue(), v3)) {
                                    z.w(v3, ((androidx.compose.runtime.s)o1), v3, p0);
                                }
                            }
                            Updater.set-impl(((androidx.compose.runtime.s)o1), w1, f1.getSetModifier());
                            TextKt.ProvideTextStyle(a3.getValue(G.g.INSTANCE.getRangeSelectionMonthSubheadFont(), ((androidx.compose.runtime.s)o0), 6), b.rememberComposableLambda(0x60AF4934, true, new p(s0, list0, datePickerColors0) {
                                final DatePickerColors $colors;
                                final List $customAccessibilityAction;
                                final d0 $dateFormatter;
                                final s $month;

                                {
                                    this.$dateFormatter = d00;
                                    this.$month = s0;
                                    this.$customAccessibilityAction = list0;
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
                                    Locale locale0 = androidx.compose.material3.r.defaultLocale(o0, 0);
                                    String s = ((e0)this.$dateFormatter).formatMonthYear(this.$month.getStartUtcTimeMillis(), locale0);
                                    if(s == null) {
                                        s = "-";
                                    }
                                    w w0 = PaddingKt.padding(w.Companion, DateRangePickerKt.getCalendarMonthSubheadPadding());
                                    boolean z = ((androidx.compose.runtime.s)o0).changedInstance(this.$customAccessibilityAction);
                                    List list0 = this.$customAccessibilityAction;
                                    Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
                                    if(z || object0 == o.Companion.getEmpty()) {
                                        object0 = new l() {
                                            final List $customAccessibilityAction;

                                            {
                                                this.$customAccessibilityAction = list0;
                                                super(1);
                                            }

                                            @Override  // U7.l
                                            public Object invoke(Object object0) {
                                                this.invoke(((androidx.compose.ui.semantics.w)object0));
                                                return L.INSTANCE;
                                            }

                                            public final void invoke(androidx.compose.ui.semantics.w w0) {
                                                SemanticsPropertiesKt.setCustomActions(w0, this.$customAccessibilityAction);
                                            }
                                        };
                                        ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
                                    }
                                    TextKt.Text--4IGK_g(s, androidx.compose.ui.semantics.q.semantics$default(w0, false, ((l)object0), 1, null), this.$colors.getSubheadContentColor-0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((androidx.compose.runtime.s)o0), 0, 0, 0x1FFF8);
                                }
                            }, ((androidx.compose.runtime.s)o0), 54), ((androidx.compose.runtime.s)o0), 0x30);
                            ((androidx.compose.runtime.s)o0).startReplaceGroup(0x7EAE08CD);
                            if(long0 == null || long1 == null) {
                                b20 = null;
                            }
                            else {
                                boolean z = ((androidx.compose.runtime.s)o0).changed(long0);
                                boolean z1 = ((androidx.compose.runtime.s)o0).changed(long1);
                                Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
                                if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                                    m m1 = n0.getCanonicalDate(((long)long0));
                                    m m2 = n0.getCanonicalDate(((long)long1));
                                    object0 = b2.Companion.calculateRangeInfo(s0, m1, m2);
                                    ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
                                }
                                b20 = (b2)object0;
                            }
                            ((androidx.compose.runtime.s)o0).endReplaceGroup();
                            DatePickerKt.Month(s0, l1, m0.getUtcTimeMillis(), long0, long1, b20, d00, z10, datePickerColors0, ((androidx.compose.runtime.s)o0), 0);
                            ((androidx.compose.runtime.s)o0).endNode();
                        }
                    }), 6, null);
                }
            };
            s0.updateRememberedValue(object2);
        }
        LazyDslKt.LazyColumn(w0, lazyListState0, null, false, null, null, null, false, ((l)object2), s0, 0, 0xFC);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1 extends Lambda implements l {
            public static final androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1 INSTANCE;

            static {
                androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.INSTANCE = new androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1();
            }

            public androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setVerticalScrollAxisRange(w0, new androidx.compose.ui.semantics.m(androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.1.INSTANCE, androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.2.INSTANCE, false, 4, null));

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
                final class androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.1 extends Lambda implements a {
                    public static final androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.1 INSTANCE;

                    static {
                        androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.1.INSTANCE = new androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.1();
                    }

                    public androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.1() {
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
                final class androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.2 extends Lambda implements a {
                    public static final androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.2 INSTANCE;

                    static {
                        androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.2.INSTANCE = new androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.2();
                    }

                    public androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.2() {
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


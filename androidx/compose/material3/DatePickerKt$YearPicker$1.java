package androidx.compose.material3;

import B.e;
import G.g;
import U7.a;
import U7.l;
import U7.p;
import U7.r;
import Z7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.lazy.grid.c;
import androidx.compose.foundation.lazy.grid.u;
import androidx.compose.foundation.lazy.grid.v;
import androidx.compose.material3.internal.P;
import androidx.compose.material3.internal.m;
import androidx.compose.material3.internal.n;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DatePickerKt.YearPicker.1 extends Lambda implements p {
    final n $calendarModel;
    final DatePickerColors $colors;
    final long $displayedMonthMillis;
    final w $modifier;
    final l $onYearSelected;
    final Z1 $selectableDates;
    final q $yearRange;

    public DatePickerKt.YearPicker.1(n n0, long v, q q0, DatePickerColors datePickerColors0, w w0, l l0, Z1 z10) {
        this.$calendarModel = n0;
        this.$displayedMonthMillis = v;
        this.$yearRange = q0;
        this.$colors = datePickerColors0;
        this.$modifier = w0;
        this.$onYearSelected = l0;
        this.$selectableDates = z10;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 3) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        m m0 = this.$calendarModel.getToday();
        int v1 = this.$calendarModel.getMonth(m0).getYear();
        int v2 = this.$calendarModel.getMonth(this.$displayedMonthMillis).getYear();
        LazyGridState lazyGridState0 = LazyGridStateKt.rememberLazyGridState(Math.max(0, v2 - this.$yearRange.getFirst() - 3), 0, o0, 0, 2);
        long v3 = this.$colors.getContainerColor-0d7_KjU();
        Object object0 = ((s)o0).rememberedValue();
        androidx.compose.runtime.n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o0)), ((s)o0));
        }
        V v4 = ((I)object0).getCoroutineScope();
        String s = P.getString-2EP1pXo(G1.m3c_date_picker_scroll_to_earlier_years, ((s)o0), 0);
        String s1 = P.getString-2EP1pXo(G1.m3c_date_picker_scroll_to_later_years, ((s)o0), 0);
        c c0 = new c(3);
        w w0 = androidx.compose.ui.semantics.q.semantics$default(BackgroundKt.background-bw27NRU$default(this.$modifier, v3, null, 2, null), false, androidx.compose.material3.DatePickerKt.YearPicker.1.1.INSTANCE, 1, null);
        t t0 = Arrangement.INSTANCE.getSpaceEvenly();
        t t1 = Arrangement.INSTANCE.spacedBy-0680j_4(DatePickerKt.access$getYearsVerticalPadding$p());
        boolean z = ((s)o0).changedInstance(this.$yearRange);
        boolean z1 = ((s)o0).changed(lazyGridState0);
        boolean z2 = ((s)o0).changedInstance(v4);
        boolean z3 = ((s)o0).changed(s);
        boolean z4 = ((s)o0).changed(s1);
        boolean z5 = ((s)o0).changed(v2);
        boolean z6 = ((s)o0).changed(v1);
        boolean z7 = ((s)o0).changed(this.$onYearSelected);
        boolean z8 = ((s)o0).changed(this.$selectableDates);
        boolean z9 = ((s)o0).changed(this.$colors);
        q q0 = this.$yearRange;
        l l0 = this.$onYearSelected;
        Z1 z10 = this.$selectableDates;
        DatePickerColors datePickerColors0 = this.$colors;
        Object object1 = ((s)o0).rememberedValue();
        if((z | z1 | z2 | z3 | z4 | z5 | z6 | z7 | z8 | z9) != 0 || object1 == n0.getEmpty()) {
            androidx.compose.material3.DatePickerKt.YearPicker.1.2.1 datePickerKt$YearPicker$1$2$10 = new l(lazyGridState0, v4, s, s1, v2, v1, l0, z10, datePickerColors0) {
                final DatePickerColors $colors;
                final V $coroutineScope;
                final int $currentYear;
                final int $displayedYear;
                final LazyGridState $lazyGridState;
                final l $onYearSelected;
                final String $scrollToEarlierYearsLabel;
                final String $scrollToLaterYearsLabel;
                final Z1 $selectableDates;
                final q $yearRange;

                {
                    this.$yearRange = q0;
                    this.$lazyGridState = lazyGridState0;
                    this.$coroutineScope = v0;
                    this.$scrollToEarlierYearsLabel = s;
                    this.$scrollToLaterYearsLabel = s1;
                    this.$displayedYear = v1;
                    this.$currentYear = v2;
                    this.$onYearSelected = l0;
                    this.$selectableDates = z10;
                    this.$colors = datePickerColors0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((LazyGridScope)object0));
                    return L.INSTANCE;
                }

                public final void invoke(LazyGridScope lazyGridScope0) {
                    LazyGridScope.items$default(lazyGridScope0, s0.count(this.$yearRange), null, null, null, b.composableLambdaInstance(0x3E06A802, true, new r(this.$lazyGridState, this.$coroutineScope, this.$scrollToEarlierYearsLabel, this.$scrollToLaterYearsLabel, this.$displayedYear, this.$currentYear, this.$onYearSelected, this.$selectableDates, this.$colors) {
                        final DatePickerColors $colors;
                        final V $coroutineScope;
                        final int $currentYear;
                        final int $displayedYear;
                        final LazyGridState $lazyGridState;
                        final l $onYearSelected;
                        final String $scrollToEarlierYearsLabel;
                        final String $scrollToLaterYearsLabel;
                        final Z1 $selectableDates;
                        final q $yearRange;

                        {
                            this.$yearRange = q0;
                            this.$lazyGridState = lazyGridState0;
                            this.$coroutineScope = v0;
                            this.$scrollToEarlierYearsLabel = s;
                            this.$scrollToLaterYearsLabel = s1;
                            this.$displayedYear = v1;
                            this.$currentYear = v2;
                            this.$onYearSelected = l0;
                            this.$selectableDates = z10;
                            this.$colors = datePickerColors0;
                            super(4);
                        }

                        @Override  // U7.r
                        public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                            this.invoke(((androidx.compose.foundation.lazy.grid.o)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.lazy.grid.o o0, int v, o o1, int v1) {
                            int v2 = (v1 & 0x30) == 0 ? v1 | (((s)o1).changed(v) ? 0x20 : 16) : v1;
                            if((v2 & 0x91) == 0x90 && ((s)o1).getSkipping()) {
                                ((s)o1).skipToGroupEnd();
                                return;
                            }
                            int v3 = this.$yearRange.getFirst() + v;
                            String s = androidx.compose.material3.s.toLocalString$default(v3, 0, 0, false, 7, null);
                            w w0 = SizeKt.requiredSize-VpY3zN4(w.Companion, g.INSTANCE.getSelectionYearContainerWidth-D9Ej5fM(), g.INSTANCE.getSelectionYearContainerHeight-D9Ej5fM());
                            boolean z = ((s)o1).changed(this.$lazyGridState);
                            boolean z1 = ((s)o1).changedInstance(this.$coroutineScope);
                            boolean z2 = ((s)o1).changed(this.$scrollToEarlierYearsLabel);
                            boolean z3 = ((s)o1).changed(this.$scrollToLaterYearsLabel);
                            LazyGridState lazyGridState0 = this.$lazyGridState;
                            V v4 = this.$coroutineScope;
                            String s1 = this.$scrollToEarlierYearsLabel;
                            String s2 = this.$scrollToLaterYearsLabel;
                            Object object0 = ((s)o1).rememberedValue();
                            if(((v2 & 0x70) == 0x20 | z | z1 | z2 | z3) != 0 || object0 == o.Companion.getEmpty()) {
                                object0 = new l(v, v4, s1, s2) {
                                    final V $coroutineScope;
                                    final int $it;
                                    final LazyGridState $lazyGridState;
                                    final String $scrollToEarlierYearsLabel;
                                    final String $scrollToLaterYearsLabel;

                                    {
                                        this.$lazyGridState = lazyGridState0;
                                        this.$it = v;
                                        this.$coroutineScope = v1;
                                        this.$scrollToEarlierYearsLabel = s;
                                        this.$scrollToLaterYearsLabel = s1;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                                        List list0;
                                        if(this.$lazyGridState.getFirstVisibleItemIndex() == this.$it) {
                                            list0 = DatePickerKt.access$customScrollActions(this.$lazyGridState, this.$coroutineScope, this.$scrollToEarlierYearsLabel, this.$scrollToLaterYearsLabel);
                                        }
                                        else {
                                            androidx.compose.foundation.lazy.grid.m m0 = (androidx.compose.foundation.lazy.grid.m)s0.lastOrNull(((u)this.$lazyGridState.getLayoutInfo()).getVisibleItemsInfo());
                                            list0 = m0 != null && ((v)m0).getIndex() == this.$it ? DatePickerKt.access$customScrollActions(this.$lazyGridState, this.$coroutineScope, this.$scrollToEarlierYearsLabel, this.$scrollToLaterYearsLabel) : h0.emptyList();
                                        }
                                        SemanticsPropertiesKt.setCustomActions(w0, list0);
                                    }
                                };
                                ((s)o1).updateRememberedValue(object0);
                            }
                            w w1 = androidx.compose.ui.semantics.q.semantics$default(w0, false, ((l)object0), 1, null);
                            boolean z4 = v3 == this.$displayedYear;
                            boolean z5 = v3 == this.$currentYear;
                            boolean z6 = ((s)o1).changed(this.$onYearSelected);
                            boolean z7 = ((s)o1).changed(v3);
                            l l0 = this.$onYearSelected;
                            Object object1 = ((s)o1).rememberedValue();
                            if((z6 | z7) != 0 || object1 == o.Companion.getEmpty()) {
                                object1 = new a(v3) {
                                    final l $onYearSelected;
                                    final int $selectedYear;

                                    {
                                        this.$onYearSelected = l0;
                                        this.$selectedYear = v;
                                        super(0);
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        this.invoke();
                                        return L.INSTANCE;
                                    }

                                    public final void invoke() {
                                        this.$onYearSelected.invoke(this.$selectedYear);
                                    }
                                };
                                ((s)o1).updateRememberedValue(object1);
                            }
                            boolean z8 = ((b0)this.$selectableDates).isSelectableYear(v3);
                            String s3 = j0.n(1, P.getString-2EP1pXo(G1.m3c_date_picker_navigate_to_year_description, ((s)o1), 0), "format(this, *args)", new Object[]{s});
                            androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(0x34952493, true, new p() {
                                final String $localizedYear;

                                {
                                    this.$localizedYear = s;
                                    super(2);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    this.invoke(((o)object0), ((Number)object1).intValue());
                                    return L.INSTANCE;
                                }

                                public final void invoke(o o0, int v) {
                                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                        ((s)o0).skipToGroupEnd();
                                        return;
                                    }
                                    w w0 = androidx.compose.ui.semantics.q.clearAndSetSemantics(w.Companion, androidx.compose.material3.DatePickerKt.YearPicker.1.2.1.1.3.1.INSTANCE);
                                    x x0 = x.box-impl(x.Companion.getCenter-e0LSkKk());
                                    TextKt.Text--4IGK_g(this.$localizedYear, w0, 0L, 0L, null, null, null, 0L, null, x0, 0L, 0, false, 0, 0, null, null, o0, 0, 0, 0x1FDFC);

                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                                    final class androidx.compose.material3.DatePickerKt.YearPicker.1.2.1.1.3.1 extends Lambda implements l {
                                        public static final androidx.compose.material3.DatePickerKt.YearPicker.1.2.1.1.3.1 INSTANCE;

                                        static {
                                            androidx.compose.material3.DatePickerKt.YearPicker.1.2.1.1.3.1.INSTANCE = new androidx.compose.material3.DatePickerKt.YearPicker.1.2.1.1.3.1();
                                        }

                                        public androidx.compose.material3.DatePickerKt.YearPicker.1.2.1.1.3.1() {
                                            super(1);
                                        }

                                        @Override  // U7.l
                                        public Object invoke(Object object0) {
                                            this.invoke(((androidx.compose.ui.semantics.w)object0));
                                            return L.INSTANCE;
                                        }

                                        public final void invoke(androidx.compose.ui.semantics.w w0) {
                                        }
                                    }

                                }
                            }, ((s)o1), 54);
                            DatePickerKt.access$Year(w1, z4, z5, ((a)object1), z8, s3, this.$colors, a0, ((s)o1), 0xC00000);
                        }
                    }), 14, null);
                }
            };
            ((s)o0).updateRememberedValue(datePickerKt$YearPicker$1$2$10);
            object1 = datePickerKt$YearPicker$1$2$10;
        }
        LazyGridDslKt.LazyVerticalGrid(c0, w0, lazyGridState0, null, false, t1, t0, null, false, ((l)object1), ((s)o0), 0x1B0000, 408);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.DatePickerKt.YearPicker.1.1 extends Lambda implements l {
            public static final androidx.compose.material3.DatePickerKt.YearPicker.1.1 INSTANCE;

            static {
                androidx.compose.material3.DatePickerKt.YearPicker.1.1.INSTANCE = new androidx.compose.material3.DatePickerKt.YearPicker.1.1();
            }

            public androidx.compose.material3.DatePickerKt.YearPicker.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setVerticalScrollAxisRange(w0, new androidx.compose.ui.semantics.m(androidx.compose.material3.DatePickerKt.YearPicker.1.1.1.INSTANCE, androidx.compose.material3.DatePickerKt.YearPicker.1.1.2.INSTANCE, false, 4, null));

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
                final class androidx.compose.material3.DatePickerKt.YearPicker.1.1.1 extends Lambda implements a {
                    public static final androidx.compose.material3.DatePickerKt.YearPicker.1.1.1 INSTANCE;

                    static {
                        androidx.compose.material3.DatePickerKt.YearPicker.1.1.1.INSTANCE = new androidx.compose.material3.DatePickerKt.YearPicker.1.1.1();
                    }

                    public androidx.compose.material3.DatePickerKt.YearPicker.1.1.1() {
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
                final class androidx.compose.material3.DatePickerKt.YearPicker.1.1.2 extends Lambda implements a {
                    public static final androidx.compose.material3.DatePickerKt.YearPicker.1.1.2 INSTANCE;

                    static {
                        androidx.compose.material3.DatePickerKt.YearPicker.1.1.2.INSTANCE = new androidx.compose.material3.DatePickerKt.YearPicker.1.1.2();
                    }

                    public androidx.compose.material3.DatePickerKt.YearPicker.1.1.2() {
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


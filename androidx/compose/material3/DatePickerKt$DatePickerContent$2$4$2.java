package androidx.compose.material3;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.internal.P;
import androidx.compose.material3.internal.n;
import androidx.compose.material3.internal.s;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u000B¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/animation/AnimatedVisibilityScope;", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/AnimatedVisibilityScope;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DatePickerKt.DatePickerContent.2.4.2 extends Lambda implements q {
    final n $calendarModel;
    final DatePickerColors $colors;
    final V $coroutineScope;
    final s $displayedMonth;
    final long $displayedMonthMillis;
    final LazyListState $monthsListState;
    final Z1 $selectableDates;
    final D0 $yearPickerVisible$delegate;
    final Z7.q $yearRange;

    public DatePickerKt.DatePickerContent.2.4.2(long v, D0 d00, V v1, LazyListState lazyListState0, Z7.q q0, s s0, Z1 z10, n n0, DatePickerColors datePickerColors0) {
        this.$displayedMonthMillis = v;
        this.$yearPickerVisible$delegate = d00;
        this.$coroutineScope = v1;
        this.$monthsListState = lazyListState0;
        this.$yearRange = q0;
        this.$displayedMonth = s0;
        this.$selectableDates = z10;
        this.$calendarModel = n0;
        this.$colors = datePickerColors0;
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((AnimatedVisibilityScope)object0), ((o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(AnimatedVisibilityScope animatedVisibilityScope0, o o0, int v) {
        DatePickerColors datePickerColors1;
        n n1;
        Z1 z11;
        String s = P.getString-2EP1pXo(G1.m3c_date_picker_year_picker_pane_title, o0, 0);
        t t0 = w.Companion;
        androidx.compose.runtime.s s1 = (androidx.compose.runtime.s)o0;
        boolean z = s1.changed(s);
        Object object0 = s1.rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new l() {
                final String $yearsPaneTitle;

                {
                    this.$yearsPaneTitle = s;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((androidx.compose.ui.semantics.w)object0));
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.semantics.w w0) {
                    SemanticsPropertiesKt.setPaneTitle(w0, this.$yearsPaneTitle);
                }
            };
            s1.updateRememberedValue(object0);
        }
        w w0 = androidx.compose.ui.semantics.q.semantics$default(t0, false, ((l)object0), 1, null);
        long v1 = this.$displayedMonthMillis;
        D0 d00 = this.$yearPickerVisible$delegate;
        V v2 = this.$coroutineScope;
        LazyListState lazyListState0 = this.$monthsListState;
        Z7.q q0 = this.$yearRange;
        s s2 = this.$displayedMonth;
        Z1 z10 = this.$selectableDates;
        n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), s1, 0);
        int v3 = k.getCurrentCompositeKeyHash(s1, 0);
        androidx.compose.runtime.F f0 = s1.getCurrentCompositionLocalMap();
        w w1 = androidx.compose.ui.n.materializeModifier(s1, w0);
        DatePickerColors datePickerColors0 = this.$colors;
        f f1 = androidx.compose.ui.node.g.Companion;
        n n0 = this.$calendarModel;
        a a0 = f1.getConstructor();
        if(s1.getApplier() == null) {
            k.invalidApplier();
        }
        s1.startReusableNode();
        if(s1.getInserting()) {
            s1.createNode(a0);
        }
        else {
            s1.useNode();
        }
        p p0 = z.e(f1, s1, n00, s1, f0);
        if(s1.getInserting()) {
            z11 = z10;
            z.w(v3, s1, v3, p0);
        }
        else {
            z11 = z10;
            if(!A.areEqual(s1.rememberedValue(), v3)) {
                z.w(v3, s1, v3, p0);
            }
        }
        Updater.set-impl(s1, w1, f1.getSetModifier());
        w w2 = PaddingKt.padding-VpY3zN4$default(SizeKt.requiredHeight-3ABfNKs(t0, j.constructor-impl(DatePickerKt.getRecommendedSizeForAccessibility() * 7.0f - r0.INSTANCE.getThickness-D9Ej5fM())), DatePickerKt.getDatePickerHorizontalPadding(), 0.0f, 2, null);
        boolean z1 = s1.changed(d00);
        boolean z2 = s1.changedInstance(v2);
        boolean z3 = s1.changed(lazyListState0);
        boolean z4 = s1.changedInstance(q0);
        boolean z5 = s1.changed(s2);
        Object object1 = s1.rememberedValue();
        if((z1 | z2 | z3 | z4 | z5) != 0 || object1 == o.Companion.getEmpty()) {
            datePickerColors1 = datePickerColors0;
            n1 = n0;
            object1 = new l(d00, lazyListState0, q0, s2) {
                final V $coroutineScope;
                final s $displayedMonth;
                final LazyListState $monthsListState;
                final D0 $yearPickerVisible$delegate;
                final Z7.q $yearRange;

                {
                    this.$coroutineScope = v0;
                    this.$yearPickerVisible$delegate = d00;
                    this.$monthsListState = lazyListState0;
                    this.$yearRange = q0;
                    this.$displayedMonth = s0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Number)object0).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(int v) {
                    boolean z = DatePickerKt.access$DatePickerContent$lambda$10(this.$yearPickerVisible$delegate);
                    DatePickerKt.access$DatePickerContent$lambda$11(this.$yearPickerVisible$delegate, !z);
                    androidx.compose.material3.DatePickerKt.DatePickerContent.2.4.2.2.1.1.1 datePickerKt$DatePickerContent$2$4$2$2$1$1$10 = new p(v, this.$yearRange, this.$displayedMonth, null) {
                        final s $displayedMonth;
                        final LazyListState $monthsListState;
                        final int $year;
                        final Z7.q $yearRange;
                        int label;

                        {
                            this.$monthsListState = lazyListState0;
                            this.$year = v;
                            this.$yearRange = q0;
                            this.$displayedMonth = s0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new androidx.compose.material3.DatePickerKt.DatePickerContent.2.4.2.2.1.1.1(this.$monthsListState, this.$year, this.$yearRange, this.$displayedMonth, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((androidx.compose.material3.DatePickerKt.DatePickerContent.2.4.2.2.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    this.label = 1;
                                    return LazyListState.scrollToItem$default(this.$monthsListState, this.$displayedMonth.getMonth() + (this.$year - this.$yearRange.getFirst()) * 12 - 1, 0, this, 2, null) == object1 ? object1 : L.INSTANCE;
                                }
                                case 1: {
                                    r.throwOnFailure(object0);
                                    return L.INSTANCE;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    };
                    kotlinx.coroutines.l.launch$default(this.$coroutineScope, null, null, datePickerKt$DatePickerContent$2$4$2$2$1$1$10, 3, null);
                }
            };
            s1.updateRememberedValue(object1);
        }
        else {
            n1 = n0;
            datePickerColors1 = datePickerColors0;
        }
        DatePickerKt.access$YearPicker(w2, v1, ((l)object1), z11, n1, q0, datePickerColors1, s1, 6);
        DividerKt.HorizontalDivider-9IZ8Weo(null, 0.0f, datePickerColors1.getDividerColor-0d7_KjU(), s1, 0, 3);
        s1.endNode();
    }
}


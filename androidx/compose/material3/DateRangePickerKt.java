package androidx.compose.material3;

import G.g;
import U7.l;
import U7.p;
import Z7.B;
import Z7.q;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.l0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.internal.m;
import androidx.compose.material3.internal.n;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.semantics.e;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.j;
import g0.u;
import java.util.List;
import java.util.Locale;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;

public abstract class DateRangePickerKt {
    public static final O0 a;
    public static final O0 b;
    public static final O0 c;
    public static final float d;

    static {
        DateRangePickerKt.a = PaddingKt.PaddingValues-a9UjIt4$default(24.0f, 20.0f, 0.0f, 8.0f, 4, null);
        DateRangePickerKt.b = PaddingKt.PaddingValues-a9UjIt4$default(64.0f, 0.0f, 12.0f, 0.0f, 10, null);
        DateRangePickerKt.c = PaddingKt.PaddingValues-a9UjIt4$default(64.0f, 0.0f, 12.0f, 12.0f, 2, null);
        DateRangePickerKt.d = 60.0f;
    }

    public static final void DateRangePicker(i0 i00, w w0, d0 d00, p p0, p p1, boolean z, DatePickerColors datePickerColors0, o o0, int v, int v1) {
        DatePickerColors datePickerColors1;
        boolean z2;
        p p3;
        p p2;
        d0 d01;
        boolean z3;
        p p5;
        p p4;
        int v3;
        d0 d02;
        boolean z1;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(650830774);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(i00) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            w1 = w0;
        }
        else if((v & 0x30) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v & 0x180) == 0) {
            v2 |= ((v1 & 4) != 0 || !((v & 0x200) == 0 ? ((s)o1).changed(d00) : ((s)o1).changedInstance(d00)) ? 0x80 : 0x100);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            z1 = z;
        }
        else if((0x30000 & v) == 0) {
            z1 = z;
            v2 |= (((s)o1).changed(z1) ? 0x20000 : 0x10000);
        }
        else {
            z1 = z;
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o1).changed(datePickerColors0) ? 0x80000 : 0x100000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 4) == 0) {
                    d02 = d00;
                }
                else {
                    Object object0 = ((s)o1).rememberedValue();
                    if(object0 == o.Companion.getEmpty()) {
                        object0 = DatePickerDefaults.dateFormatter$default(DatePickerDefaults.INSTANCE, null, null, null, 7, null);
                        ((s)o1).updateRememberedValue(object0);
                    }
                    d02 = (d0)object0;
                    v2 &= -897;
                }
                p4 = (v1 & 8) == 0 ? p0 : b.rememberComposableLambda(0xF655902A, true, new p(i00) {
                    final i0 $state;

                    {
                        this.$state = i00;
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
                        int v1 = ((j0)this.$state).getDisplayMode-jFl-4v0();
                        w w0 = PaddingKt.padding(w.Companion, DateRangePickerKt.access$getDateRangePickerTitlePadding$p());
                        DateRangePickerDefaults.INSTANCE.DateRangePickerTitle-hOD91z4(v1, w0, o0, 0x1B0, 0);
                    }
                }, ((s)o1), 54);
                p5 = (v1 & 16) == 0 ? p1 : b.rememberComposableLambda(0xF4F4DC54, true, new p(i00, d02) {
                    final d0 $dateFormatter;
                    final i0 $state;

                    {
                        this.$state = i00;
                        this.$dateFormatter = d00;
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
                        Long long0 = ((j0)this.$state).getSelectedStartDateMillis();
                        Long long1 = ((j0)this.$state).getSelectedEndDateMillis();
                        int v1 = ((j0)this.$state).getDisplayMode-jFl-4v0();
                        w w0 = PaddingKt.padding(w.Companion, DateRangePickerKt.access$getDateRangePickerHeadlinePadding$p());
                        DateRangePickerDefaults.INSTANCE.DateRangePickerHeadline-v84Udv0(long0, long1, v1, this.$dateFormatter, w0, o0, 0x36000, 0);
                    }
                }, ((s)o1), 54);
                if((v1 & 0x20) != 0) {
                    z1 = true;
                }
                if((v1 & 0x40) == 0) {
                    v3 = v2;
                    z3 = z1;
                    datePickerColors1 = datePickerColors0;
                }
                else {
                    datePickerColors1 = DatePickerDefaults.INSTANCE.colors(((s)o1), 6);
                    v3 = v2 & 0xFFC7FFFF;
                    z3 = z1;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                d02 = d00;
                v3 = v2;
                p4 = p0;
                p5 = p1;
                z3 = z1;
                datePickerColors1 = datePickerColors0;
            }
            ((s)o1).endDefaults();
            Locale locale0 = r.defaultLocale(((s)o1), 0);
            boolean z4 = ((s)o1).changed(locale0);
            Object object1 = ((s)o1).rememberedValue();
            if(z4 || object1 == o.Companion.getEmpty()) {
                object1 = androidx.compose.material3.internal.r.createCalendarModel(locale0);
                ((s)o1).updateRememberedValue(object1);
            }
            ((s)o1).startReplaceGroup(0xA94A501B);
            a a0 = z3 ? b.rememberComposableLambda(-1490010652, true, new p(i00) {
                final i0 $state;

                {
                    this.$state = i00;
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
                    w w0 = PaddingKt.padding(w.Companion, DatePickerKt.getDatePickerModeTogglePadding());
                    int v1 = ((j0)this.$state).getDisplayMode-jFl-4v0();
                    boolean z = ((s)o0).changed(this.$state);
                    i0 i00 = this.$state;
                    Object object0 = ((s)o0).rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new l() {
                            final i0 $state;

                            {
                                this.$state = i00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke-vCnGnXg(((q0)object0).unbox-impl());
                                return L.INSTANCE;
                            }

                            public final void invoke-vCnGnXg(int v) {
                                ((j0)this.$state).setDisplayMode-vCnGnXg(v);
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    DatePickerKt.DisplayModeToggleButton-tER2X8s(w0, v1, ((l)object0), ((s)o0), 6);
                }
            }, ((s)o1), 54) : null;
            ((s)o1).endReplaceGroup();
            DatePickerKt.DateEntryContainer-au3_HiA(w1, p4, p5, a0, datePickerColors1, a3.getValue(g.INSTANCE.getRangeSelectionHeaderHeadlineFont(), ((s)o1), 6), j.constructor-impl(g.INSTANCE.getRangeSelectionHeaderContainerHeight-D9Ej5fM() - DateRangePickerKt.d), b.rememberComposableLambda(0xFC921885, true, new p(i00, ((n)object1), d02, datePickerColors1) {
                final n $calendarModel;
                final DatePickerColors $colors;
                final d0 $dateFormatter;
                final i0 $state;

                {
                    this.$state = i00;
                    this.$calendarModel = n0;
                    this.$dateFormatter = d00;
                    this.$colors = datePickerColors0;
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
                    Long long0 = ((j0)this.$state).getSelectedStartDateMillis();
                    Long long1 = ((j0)this.$state).getSelectedEndDateMillis();
                    long v1 = ((f)this.$state).getDisplayedMonthMillis();
                    int v2 = ((j0)this.$state).getDisplayMode-jFl-4v0();
                    boolean z = ((s)o0).changed(this.$state);
                    i0 i00 = this.$state;
                    Object object0 = ((s)o0).rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new p() {
                            final i0 $state;

                            {
                                this.$state = i00;
                                super(2);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                this.invoke(((Long)object0), ((Long)object1));
                                return L.INSTANCE;
                            }

                            public final void invoke(Long long0, Long long1) {
                                try {
                                    ((j0)this.$state).setSelection(long0, long1);
                                }
                                catch(IllegalArgumentException unused_ex) {
                                }
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    boolean z1 = ((s)o0).changed(this.$state);
                    i0 i01 = this.$state;
                    Object object1 = ((s)o0).rememberedValue();
                    if(z1 || object1 == o.Companion.getEmpty()) {
                        object1 = new l() {
                            final i0 $state;

                            {
                                this.$state = i00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Number)object0).longValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(long v) {
                                ((f)this.$state).setDisplayedMonthMillis(v);
                            }
                        };
                        ((s)o0).updateRememberedValue(object1);
                    }
                    q q0 = ((f)this.$state).getYearRange();
                    Z1 z10 = ((f)this.$state).getSelectableDates();
                    DateRangePickerKt.access$SwitchableDateEntryContent-RN-2D1Q(long0, long1, v1, v2, ((p)object0), ((l)object1), this.$calendarModel, q0, this.$dateFormatter, z10, this.$colors, ((s)o0), 0, 0);
                }
            }, ((s)o1), 54), ((s)o1), v3 >> 3 & 14 | 0xD80000 | v3 >> 6 & 0x70 | v3 >> 6 & 0x380 | v3 >> 6 & 0xE000);
            d01 = d02;
            p3 = p5;
            z2 = z3;
            p2 = p4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            d01 = d00;
            p2 = p0;
            p3 = p1;
            z2 = z1;
            datePickerColors1 = datePickerColors0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(i00, w1, d01, p2, p3, z2, datePickerColors1, v, v1) {
                final int $$changed;
                final int $$default;
                final DatePickerColors $colors;
                final d0 $dateFormatter;
                final p $headline;
                final w $modifier;
                final boolean $showModeToggle;
                final i0 $state;
                final p $title;

                {
                    this.$state = i00;
                    this.$modifier = w0;
                    this.$dateFormatter = d00;
                    this.$title = p0;
                    this.$headline = p1;
                    this.$showModeToggle = z;
                    this.$colors = datePickerColors0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    DateRangePickerKt.DateRangePicker(this.$state, this.$modifier, this.$dateFormatter, this.$title, this.$headline, this.$showModeToggle, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final i0 DateRangePickerState-HVP43zI(Locale locale0, Long long0, Long long1, Long long2, q q0, int v, Z1 z10) {
        return new j0(long0, long1, long2, q0, v, z10, locale0, null);
    }

    public static i0 DateRangePickerState-HVP43zI$default(Locale locale0, Long long0, Long long1, Long long2, q q0, int v, Z1 z10, int v1, Object object0) {
        if((v1 & 2) != 0) {
            long0 = null;
        }
        if((v1 & 4) != 0) {
            long1 = null;
        }
        if((v1 & 8) != 0) {
            long2 = long0;
        }
        if((v1 & 16) != 0) {
            q0 = DatePickerDefaults.INSTANCE.getYearRange();
        }
        if((v1 & 0x20) != 0) {
            v = q0.Companion.getPicker-jFl-4v0();
        }
        if((v1 & 0x40) != 0) {
            z10 = DatePickerDefaults.INSTANCE.getAllDates();
        }
        return DateRangePickerKt.DateRangePickerState-HVP43zI(locale0, long0, long1, long2, q0, v, z10);
    }

    public static final void a(LazyListState lazyListState0, Long long0, Long long1, p p0, l l0, n n0, q q0, d0 d00, Z1 z10, DatePickerColors datePickerColors0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x4AF1DE09);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(lazyListState0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(long0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(long1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(n0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v1 |= (((0x1000000 & v) == 0 ? ((s)o1).changed(d00) : ((s)o1).changedInstance(d00)) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v1 |= (((s)o1).changed(z10) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v) == 0) {
            v1 |= (((s)o1).changed(datePickerColors0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v1) != 306783378 || !((s)o1).getSkipping()) {
            m m0 = n0.getToday();
            boolean z = ((s)o1).changed(q0);
            Object object0 = ((s)o1).rememberedValue();
            int v2 = 1;
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = n0.getMonth(q0.getFirst(), 1);
                ((s)o1).updateRememberedValue(object0);
            }
            TextKt.ProvideTextStyle(a3.getValue(g.INSTANCE.getDateLabelTextFont(), ((s)o1), 6), b.rememberComposableLambda(1090773432, true, new DateRangePickerKt.VerticalMonthsList.1(long0, long1, p0, lazyListState0, q0, n0, ((androidx.compose.material3.internal.s)object0), d00, datePickerColors0, m0, z10), ((s)o1), 54), ((s)o1), 0x30);
            if((v1 & 0xE000) != 0x4000) {
                v2 = 0;
            }
            boolean z1 = ((s)o1).changedInstance(n0);
            boolean z2 = ((s)o1).changedInstance(q0);
            Object object1 = ((s)o1).rememberedValue();
            if((((v1 & 14) == 4 ? 1 : 0) | v2 | z1 | z2) != 0 || object1 == o.Companion.getEmpty()) {
                DateRangePickerKt.VerticalMonthsList.2.1 dateRangePickerKt$VerticalMonthsList$2$10 = new DateRangePickerKt.VerticalMonthsList.2.1(lazyListState0, l0, n0, q0, null);
                ((s)o1).updateRememberedValue(dateRangePickerKt$VerticalMonthsList$2$10);
                object1 = dateRangePickerKt$VerticalMonthsList$2$10;
            }
            EffectsKt.LaunchedEffect(lazyListState0, ((p)object1), ((s)o1), v1 & 14);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new DateRangePickerKt.VerticalMonthsList.3(lazyListState0, long0, long1, p0, l0, n0, q0, d00, z10, datePickerColors0, v));
        }
    }

    public static final void access$DateRangePickerContent(Long long0, Long long1, long v, p p0, l l0, n n0, q q0, d0 d00, Z1 z10, DatePickerColors datePickerColors0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(-787063721);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(long0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(long1) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(n0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v2 |= (((0x1000000 & v1) == 0 ? ((s)o1).changed(d00) : ((s)o1).changedInstance(d00)) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v1) == 0) {
            v2 |= (((s)o1).changed(z10) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v1) == 0) {
            v2 |= (((s)o1).changed(datePickerColors0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o1).getSkipping()) {
            int v3 = B.coerceAtLeast(n0.getMonth(v).indexIn(q0), 0);
            LazyListState lazyListState0 = LazyListStateKt.rememberLazyListState(v3, 0, o1, 0, 2);
            Integer integer0 = v3;
            boolean z = ((s)o1).changed(lazyListState0);
            boolean z1 = ((s)o1).changed(v3);
            Object object0 = ((s)o1).rememberedValue();
            if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new DateRangePickerKt.DateRangePickerContent.1.1(lazyListState0, v3, null);
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.LaunchedEffect(integer0, ((p)object0), ((s)o1), 0);
            w w0 = PaddingKt.padding-VpY3zN4$default(w.Companion, DatePickerKt.getDatePickerHorizontalPadding(), 0.0f, 2, null);
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), androidx.compose.ui.g.Companion.getStart(), ((s)o1), 0);
            int v4 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = androidx.compose.ui.n.materializeModifier(((s)o1), w0);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p1 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v4)) {
                z.w(v4, ((s)o2), v4, p1);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            DatePickerKt.WeekDays(datePickerColors0, n0, ((s)o1), v2 >> 27 & 14 | v2 >> 12 & 0x70);
            DateRangePickerKt.a(lazyListState0, long0, long1, p0, l0, n0, q0, d00, z10, datePickerColors0, ((s)o1), v2 << 3 & 0x3F0 | v2 & 0x1C00 | 0xE000 & v2 | 0x70000 & v2 | 0x380000 & v2 | 0x1C00000 & v2 | 0xE000000 & v2 | 0x70000000 & v2);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new DateRangePickerKt.DateRangePickerContent.3(long0, long1, v, p0, l0, n0, q0, d00, z10, datePickerColors0, v1));
        }
    }

    public static final void access$SwitchableDateEntryContent-RN-2D1Q(Long long0, Long long1, long v, int v1, p p0, l l0, n n0, q q0, d0 d00, Z1 z10, DatePickerColors datePickerColors0, o o0, int v2, int v3) {
        int v6;
        o o1 = ((s)o0).startRestartGroup(0xE03E47A9);
        int v4 = 4;
        int v5 = (v2 & 6) == 0 ? (((s)o1).changed(long0) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v5 |= (((s)o1).changed(long1) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v5 |= (((s)o1).changed(v1) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v5 |= (((s)o1).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v5 |= (((s)o1).changedInstance(l0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v2) == 0) {
            v5 |= (((s)o1).changedInstance(n0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v2) == 0) {
            v5 |= (((s)o1).changedInstance(q0) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v2) == 0) {
            v5 |= (((0x8000000 & v2) == 0 ? ((s)o1).changed(d00) : ((s)o1).changedInstance(d00)) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v2) == 0) {
            v5 |= (((s)o1).changed(z10) ? 0x20000000 : 0x10000000);
        }
        if((v3 & 6) == 0) {
            if(!((s)o1).changed(datePickerColors0)) {
                v4 = 2;
            }
            v6 = v3 | v4;
        }
        else {
            v6 = v3;
        }
        if((306783379 & v5) != 306783378 || (v6 & 3) != 2 || !((s)o1).getSkipping()) {
            l0 l00 = androidx.compose.animation.core.f.spring$default(0.0f, 0.0f, null, 7, null);
            w w0 = androidx.compose.ui.semantics.q.semantics$default(w.Companion, false, DateRangePickerKt.SwitchableDateEntryContent.1.INSTANCE, 1, null);
            CrossfadeKt.Crossfade(q0.box-impl(v1), w0, l00, null, b.rememberComposableLambda(-1026642619, true, new DateRangePickerKt.SwitchableDateEntryContent.2(long0, long1, v, p0, l0, n0, q0, d00, z10, datePickerColors0), o1, 54), o1, v5 >> 9 & 14 | 0x6180, 8);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new DateRangePickerKt.SwitchableDateEntryContent.3(long0, long1, v, v1, p0, l0, n0, q0, d00, z10, datePickerColors0, v2, v3));
        }
    }

    public static final void access$VerticalMonthsList(LazyListState lazyListState0, Long long0, Long long1, p p0, l l0, n n0, q q0, d0 d00, Z1 z10, DatePickerColors datePickerColors0, o o0, int v) {
        DateRangePickerKt.a(lazyListState0, long0, long1, p0, l0, n0, q0, d00, z10, datePickerColors0, o0, v);
    }

    public static final List access$customScrollActions(LazyListState lazyListState0, V v0, String s, String s1) {
        DateRangePickerKt.customScrollActions.scrollUpAction.1 dateRangePickerKt$customScrollActions$scrollUpAction$10 = new DateRangePickerKt.customScrollActions.scrollUpAction.1(lazyListState0, v0);
        DateRangePickerKt.customScrollActions.scrollDownAction.1 dateRangePickerKt$customScrollActions$scrollDownAction$10 = new DateRangePickerKt.customScrollActions.scrollDownAction.1(lazyListState0, v0);
        return h0.listOf(new e[]{new e(s, dateRangePickerKt$customScrollActions$scrollUpAction$10), new e(s1, dateRangePickerKt$customScrollActions$scrollDownAction$10)});
    }

    public static final O0 access$getDateRangePickerHeadlinePadding$p() {
        return DateRangePickerKt.c;
    }

    public static final O0 access$getDateRangePickerTitlePadding$p() {
        return DateRangePickerKt.b;
    }

    public static final void access$updateDateSelection(long v, Long long0, Long long1, p p0) {
        if(long0 == null && long1 == null || long0 != null && long1 != null) {
            p0.invoke(v, null);
            return;
        }
        if(long0 != null && v >= ((long)long0)) {
            p0.invoke(long0, v);
            return;
        }
        p0.invoke(v, null);
    }

    public static final void drawRangeBackground-mxwnekA(androidx.compose.ui.graphics.drawscope.f f0, b2 b20, long v) {
        float f14;
        float f13;
        float f11;
        float f1 = ((Y)f0).toPx-0680j_4(DatePickerKt.getRecommendedSizeForAccessibility());
        float f2 = ((Y)f0).toPx-0680j_4(DatePickerKt.getRecommendedSizeForAccessibility());
        float f3 = ((Y)f0).toPx-0680j_4(g.INSTANCE.getDateStateLayerHeight-D9Ej5fM());
        float f4 = (f2 - f3) / 2.0f;
        float f5 = (O.r.getWidth-impl(((Y)f0).getSize-NH-jbRc()) - 7.0f * f1) / 7.0f;
        long v1 = b20.getGridStartCoordinates-nOcc-ac();
        int v2 = u.getY-impl(v1);
        long v3 = b20.getGridEndCoordinates-nOcc-ac();
        int v4 = u.getX-impl(v3);
        int v5 = u.getY-impl(v3);
        float f6 = f1 + f5;
        float f7 = ((float)u.getX-impl(v1)) * f6 + (b20.getFirstIsSelectionStart() ? f1 / 2.0f : 0.0f) + f5 / 2.0f;
        float f8 = ((float)v2) * f2 + f4;
        if(b20.getLastIsSelectionEnd()) {
            f1 /= 2.0f;
        }
        float f9 = ((float)v4) * f6 + f1 + f5 / 2.0f;
        boolean z = ((Y)f0).getLayoutDirection() == LayoutDirection.Rtl;
        if(z) {
            f7 = O.r.getWidth-impl(((Y)f0).getSize-NH-jbRc()) - f7;
            f9 = O.r.getWidth-impl(((Y)f0).getSize-NH-jbRc()) - f9;
        }
        float f10 = f9;
        long v6 = O.j.Offset(f7, f8);
        if(v2 == v5) {
            f11 = f10 - f7;
        }
        else {
            f11 = z ? -f7 : O.r.getWidth-impl(((Y)f0).getSize-NH-jbRc()) - f7;
        }
        float f12 = ((float)v5) * f2 + f4;
        DrawScope.drawRect-n-J9OG0$default(((Y)f0), v, v6, O.s.Size(f11, f3), 0.0f, null, null, 0, 120, null);
        if(v2 != v5) {
            for(int v7 = v5 - v2 - 1; v7 > 0; --v7) {
                DrawScope.drawRect-n-J9OG0$default(((Y)f0), v, O.j.Offset(0.0f, ((float)v7) * f2 + f8), O.s.Size(O.r.getWidth-impl(((Y)f0).getSize-NH-jbRc()), f3), 0.0f, null, null, 0, 120, null);
            }
            if(((Y)f0).getLayoutDirection() == LayoutDirection.Ltr) {
                f13 = f12;
                f14 = 0.0f;
            }
            else {
                f14 = O.r.getWidth-impl(((Y)f0).getSize-NH-jbRc());
                f13 = f12;
            }
            long v8 = O.j.Offset(f14, f13);
            if(z) {
                f10 -= O.r.getWidth-impl(((Y)f0).getSize-NH-jbRc());
            }
            DrawScope.drawRect-n-J9OG0$default(((Y)f0), v, v8, O.s.Size(f10, f3), 0.0f, null, null, 0, 120, null);
        }
    }

    public static final O0 getCalendarMonthSubheadPadding() {
        return DateRangePickerKt.a;
    }

    public static final i0 rememberDateRangePickerState-IlFM19s(Long long0, Long long1, Long long2, q q0, int v, Z1 z10, o o0, int v1, int v2) {
        Long long3 = null;
        Long long4 = (v2 & 1) == 0 ? long0 : null;
        if((v2 & 2) == 0) {
            long3 = long1;
        }
        Long long5 = (v2 & 4) == 0 ? long2 : long4;
        q q1 = (v2 & 8) == 0 ? q0 : DatePickerDefaults.INSTANCE.getYearRange();
        int v3 = (v2 & 16) == 0 ? v : q0.Companion.getPicker-jFl-4v0();
        Z1 z11 = (v2 & 0x20) == 0 ? z10 : DatePickerDefaults.INSTANCE.getAllDates();
        Locale locale0 = r.defaultLocale(o0, 0);
        i i0 = j0.Companion.Saver(z11, locale0);
        int v4 = ((v1 & 14 ^ 6) <= 4 || !((s)o0).changed(long4)) && (v1 & 6) != 4 ? 0 : 1;
        int v5 = ((v1 & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(long3)) && (v1 & 0x30) != 0x20 ? 0 : 1;
        int v6 = ((v1 & 0x380 ^ 0x180) <= 0x100 || !((s)o0).changed(long5)) && (v1 & 0x180) != 0x100 ? 0 : 1;
        boolean z = ((s)o0).changedInstance(q1);
        int v7 = ((0xE000 & v1 ^ 0x6000) <= 0x4000 || !((s)o0).changed(v3)) && (v1 & 0x6000) != 0x4000 ? 0 : 1;
        int v8 = ((0x70000 & v1 ^ 0x30000) <= 0x20000 || !((s)o0).changed(z11)) && (v1 & 0x30000) != 0x20000 ? 0 : 1;
        boolean z1 = ((s)o0).changedInstance(locale0);
        Object object0 = ((s)o0).rememberedValue();
        if((v5 | v4 | v6 | z | v7 | v8 | z1) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new U7.a(long4, long3, long5, q1, v3, z11, locale0) {
                final int $initialDisplayMode;
                final Long $initialDisplayedMonthMillis;
                final Long $initialSelectedEndDateMillis;
                final Long $initialSelectedStartDateMillis;
                final Locale $locale;
                final Z1 $selectableDates;
                final q $yearRange;

                {
                    this.$initialSelectedStartDateMillis = long0;
                    this.$initialSelectedEndDateMillis = long1;
                    this.$initialDisplayedMonthMillis = long2;
                    this.$yearRange = q0;
                    this.$initialDisplayMode = v;
                    this.$selectableDates = z10;
                    this.$locale = locale0;
                    super(0);
                }

                public final j0 invoke() {
                    return new j0(this.$initialSelectedStartDateMillis, this.$initialSelectedEndDateMillis, this.$initialDisplayedMonthMillis, this.$yearRange, this.$initialDisplayMode, this.$selectableDates, this.$locale, null);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        i0 i00 = (j0)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((U7.a)object0), ((s)o0), 0, 4);
        ((f)i00).setSelectableDates(z11);
        return i00;
    }
}


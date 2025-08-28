package androidx.compose.material3;

import B.e;
import G.g;
import U7.a;
import U7.l;
import U7.p;
import Z7.B;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.material3.internal.P;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.material3.internal.m;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

public abstract class DatePickerKt {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final O0 d;
    public static final O0 e;
    public static final O0 f;
    public static final float g;

    static {
        DatePickerKt.a = 48.0f;
        DatePickerKt.b = 56.0f;
        DatePickerKt.c = 12.0f;
        DatePickerKt.d = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 12.0f, 12.0f, 3, null);
        DatePickerKt.e = PaddingKt.PaddingValues-a9UjIt4$default(24.0f, 16.0f, 12.0f, 0.0f, 8, null);
        DatePickerKt.f = PaddingKt.PaddingValues-a9UjIt4$default(24.0f, 0.0f, 12.0f, 12.0f, 2, null);
        DatePickerKt.g = 16.0f;
    }

    public static final void DateEntryContainer-au3_HiA(w w0, p p0, p p1, p p2, DatePickerColors datePickerColors0, k0 k00, float f, p p3, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x59D86E5F);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(p1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(p2) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changed(datePickerColors0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changed(k00) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((s)o1).changed(f) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(p3) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v1) != 4793490 || !((s)o1).getSkipping()) {
            w w1 = BackgroundKt.background-bw27NRU$default(q.semantics$default(SizeKt.sizeIn-qDBjuR0$default(w0, g.INSTANCE.getContainerWidth-D9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), false, androidx.compose.material3.DatePickerKt.DateEntryContainer.1.INSTANCE, 1, null), datePickerColors0.getContainerColor-0d7_KjU(), null, 2, null);
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), androidx.compose.ui.g.Companion.getStart(), o1, 0);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f1 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            f f2 = androidx.compose.ui.node.g.Companion;
            a a0 = f2.getConstructor();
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
            p p4 = z.e(f2, o2, n00, o2, f1);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p4);
            }
            Updater.set-impl(((s)o2), w2, f2.getSetModifier());
            androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(-229007058, true, new p(p1, p2, p0, datePickerColors0, k00) {
                final DatePickerColors $colors;
                final p $headline;
                final k0 $headlineTextStyle;
                final p $modeToggleButton;
                final p $title;

                {
                    this.$headline = p0;
                    this.$modeToggleButton = p1;
                    this.$title = p2;
                    this.$colors = datePickerColors0;
                    this.$headlineTextStyle = k00;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    androidx.compose.foundation.layout.s s1;
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    t t0 = w.Companion;
                    w w0 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
                    p p0 = this.$headline;
                    p p1 = this.$modeToggleButton;
                    p p2 = this.$title;
                    DatePickerColors datePickerColors0 = this.$colors;
                    k0 k00 = this.$headlineTextStyle;
                    Arrangement arrangement0 = Arrangement.INSTANCE;
                    d d0 = androidx.compose.ui.g.Companion;
                    n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), o0, 0);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    s s0 = (s)o0;
                    androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(s0, w0);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    a a0 = f1.getConstructor();
                    if(s0.getApplier() == null) {
                        k.invalidApplier();
                    }
                    s0.startReusableNode();
                    if(s0.getInserting()) {
                        s0.createNode(a0);
                    }
                    else {
                        s0.useNode();
                    }
                    p p3 = z.e(f1, s0, n00, s0, f0);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
                        z.w(v1, s0, v1, p3);
                    }
                    Updater.set-impl(s0, w1, f1.getSetModifier());
                    if(p0 == null || p1 == null) {
                        s1 = p0 == null ? arrangement0.getEnd() : arrangement0.getStart();
                    }
                    else {
                        s1 = arrangement0.getSpaceBetween();
                    }
                    w w2 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
                    n0 n01 = W0.rowMeasurePolicy(s1, d0.getCenterVertically(), s0, 0x30);
                    int v2 = k.getCurrentCompositeKeyHash(s0, 0);
                    androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
                    w w3 = n.materializeModifier(s0, w2);
                    a a1 = f1.getConstructor();
                    if(s0.getApplier() == null) {
                        k.invalidApplier();
                    }
                    s0.startReusableNode();
                    if(s0.getInserting()) {
                        s0.createNode(a1);
                    }
                    else {
                        s0.useNode();
                    }
                    p p4 = z.e(f1, s0, n01, s0, f2);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                        z.w(v2, s0, v2, p4);
                    }
                    Updater.set-impl(s0, w3, f1.getSetModifier());
                    Y0 y00 = Y0.INSTANCE;
                    s0.startReplaceGroup(0xB344AD98);
                    if(p0 != null) {
                        TextKt.ProvideTextStyle(k00, b.rememberComposableLambda(0xC6A89108, true, new p(p0) {
                            final p $headline;
                            final X0 $this_Row;

                            {
                                this.$this_Row = x00;
                                this.$headline = p0;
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
                                w w0 = X0.weight$default(this.$this_Row, w.Companion, 1.0f, false, 2, null);
                                p p0 = this.$headline;
                                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), false);
                                int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                                androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
                                w w1 = n.materializeModifier(((s)o0), w0);
                                f f1 = androidx.compose.ui.node.g.Companion;
                                a a0 = f1.getConstructor();
                                if(((s)o0).getApplier() == null) {
                                    k.invalidApplier();
                                }
                                ((s)o0).startReusableNode();
                                if(((s)o0).getInserting()) {
                                    ((s)o0).createNode(a0);
                                }
                                else {
                                    ((s)o0).useNode();
                                }
                                o o1 = Updater.constructor-impl(((s)o0));
                                p p1 = z.e(f1, o1, n00, o1, f0);
                                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                                    z.w(v1, ((s)o1), v1, p1);
                                }
                                boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                            }
                        }, s0, 54), s0, 0x30);
                    }
                    s0.endReplaceGroup();
                    s0.startReplaceGroup(0xB344CD24);
                    if(p1 != null) {
                        p1.invoke(s0, 0);
                    }
                    s0.endReplaceGroup();
                    s0.endNode();
                    s0.startReplaceGroup(0x76EB6036);
                    if(p2 != null || p0 != null || p1 != null) {
                        DividerKt.HorizontalDivider-9IZ8Weo(null, 0.0f, datePickerColors0.getDividerColor-0d7_KjU(), s0, 0, 3);
                    }
                    boolean z = !z.B(s0);
                }
            }, ((s)o1), 54);
            DatePickerKt.DatePickerHeader-pc5RIQQ(w.Companion, p0, datePickerColors0.getTitleContentColor-0d7_KjU(), datePickerColors0.getHeadlineContentColor-0d7_KjU(), f, a1, ((s)o1), v1 & 0x70 | 0x30006 | 0xE000 & v1 >> 6);
            p3.invoke(((s)o1), ((int)(v1 >> 21 & 14)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, p0, p1, p2, datePickerColors0, k00, f, p3, v) {
                final int $$changed;
                final DatePickerColors $colors;
                final p $content;
                final float $headerMinHeight;
                final p $headline;
                final k0 $headlineTextStyle;
                final p $modeToggleButton;
                final w $modifier;
                final p $title;

                {
                    this.$modifier = w0;
                    this.$title = p0;
                    this.$headline = p1;
                    this.$modeToggleButton = p2;
                    this.$colors = datePickerColors0;
                    this.$headlineTextStyle = k00;
                    this.$headerMinHeight = f;
                    this.$content = p3;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    DatePickerKt.DateEntryContainer-au3_HiA(this.$modifier, this.$title, this.$headline, this.$modeToggleButton, this.$colors, this.$headlineTextStyle, this.$headerMinHeight, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.DatePickerKt.DateEntryContainer.1 extends Lambda implements l {
            public static final androidx.compose.material3.DatePickerKt.DateEntryContainer.1 INSTANCE;

            static {
                androidx.compose.material3.DatePickerKt.DateEntryContainer.1.INSTANCE = new androidx.compose.material3.DatePickerKt.DateEntryContainer.1();
            }

            public androidx.compose.material3.DatePickerKt.DateEntryContainer.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setContainer(w0, true);
            }
        }

    }

    public static final void DatePicker(g0 g00, w w0, d0 d00, p p0, p p1, boolean z, DatePickerColors datePickerColors0, o o0, int v, int v1) {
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
        o o1 = ((s)o0).startRestartGroup(809701813);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(g00) ? 4 : 2) | v : v;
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
                p4 = (v1 & 8) == 0 ? p0 : b.rememberComposableLambda(0xA64B8BC1, true, new p(g00) {
                    final g0 $state;

                    {
                        this.$state = g00;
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
                        int v1 = ((h0)this.$state).getDisplayMode-jFl-4v0();
                        w w0 = PaddingKt.padding(w.Companion, DatePickerKt.access$getDatePickerTitlePadding$p());
                        DatePickerDefaults.INSTANCE.DatePickerTitle-hOD91z4(v1, w0, o0, 0x1B0, 0);
                    }
                }, ((s)o1), 54);
                p5 = (v1 & 16) == 0 ? p1 : b.rememberComposableLambda(-1780043561, true, new p(g00, d02) {
                    final d0 $dateFormatter;
                    final g0 $state;

                    {
                        this.$state = g00;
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
                        Long long0 = ((h0)this.$state).getSelectedDateMillis();
                        int v1 = ((h0)this.$state).getDisplayMode-jFl-4v0();
                        w w0 = PaddingKt.padding(w.Companion, DatePickerKt.access$getDatePickerHeadlinePadding$p());
                        DatePickerDefaults.INSTANCE.DatePickerHeadline-3kbWawI(long0, v1, this.$dateFormatter, w0, o0, 0x6C00, 0);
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
            ((s)o1).startReplaceGroup(0xF3BF580);
            androidx.compose.runtime.internal.a a0 = z3 ? b.rememberComposableLambda(0x76266147, true, new p(g00) {
                final g0 $state;

                {
                    this.$state = g00;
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
                    int v1 = ((h0)this.$state).getDisplayMode-jFl-4v0();
                    boolean z = ((s)o0).changed(this.$state);
                    g0 g00 = this.$state;
                    Object object0 = ((s)o0).rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new l() {
                            final g0 $state;

                            {
                                this.$state = g00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke-vCnGnXg(((q0)object0).unbox-impl());
                                return L.INSTANCE;
                            }

                            public final void invoke-vCnGnXg(int v) {
                                ((h0)this.$state).setDisplayMode-vCnGnXg(v);
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    DatePickerKt.DisplayModeToggleButton-tER2X8s(w0, v1, ((l)object0), ((s)o0), 6);
                }
            }, ((s)o1), 54) : null;
            ((s)o1).endReplaceGroup();
            DatePickerKt.DateEntryContainer-au3_HiA(w1, p4, p5, a0, datePickerColors1, a3.getValue(g.INSTANCE.getHeaderHeadlineFont(), ((s)o1), 6), g.INSTANCE.getHeaderContainerHeight-D9Ej5fM(), b.rememberComposableLambda(-1840727866, true, new p(g00, ((androidx.compose.material3.internal.n)object1), d02, datePickerColors1) {
                final androidx.compose.material3.internal.n $calendarModel;
                final DatePickerColors $colors;
                final d0 $dateFormatter;
                final g0 $state;

                {
                    this.$state = g00;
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
                    Long long0 = ((h0)this.$state).getSelectedDateMillis();
                    long v1 = ((androidx.compose.material3.f)this.$state).getDisplayedMonthMillis();
                    int v2 = ((h0)this.$state).getDisplayMode-jFl-4v0();
                    boolean z = ((s)o0).changed(this.$state);
                    g0 g00 = this.$state;
                    Object object0 = ((s)o0).rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new l() {
                            final g0 $state;

                            {
                                this.$state = g00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Long)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(Long long0) {
                                ((h0)this.$state).setSelectedDateMillis(long0);
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    boolean z1 = ((s)o0).changed(this.$state);
                    g0 g01 = this.$state;
                    Object object1 = ((s)o0).rememberedValue();
                    if(z1 || object1 == o.Companion.getEmpty()) {
                        object1 = new l() {
                            final g0 $state;

                            {
                                this.$state = g00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Number)object0).longValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(long v) {
                                ((androidx.compose.material3.f)this.$state).setDisplayedMonthMillis(v);
                            }
                        };
                        ((s)o0).updateRememberedValue(object1);
                    }
                    Z7.q q0 = ((androidx.compose.material3.f)this.$state).getYearRange();
                    Z1 z10 = ((androidx.compose.material3.f)this.$state).getSelectableDates();
                    DatePickerKt.access$SwitchableDateEntryContent-d7iavvg(long0, v1, v2, ((l)object0), ((l)object1), this.$calendarModel, q0, this.$dateFormatter, z10, this.$colors, ((s)o0), 0);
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
            ((RecomposeScopeImpl)u10).updateScope(new p(g00, w1, d01, p2, p3, z2, datePickerColors1, v, v1) {
                final int $$changed;
                final int $$default;
                final DatePickerColors $colors;
                final d0 $dateFormatter;
                final p $headline;
                final w $modifier;
                final boolean $showModeToggle;
                final g0 $state;
                final p $title;

                {
                    this.$state = g00;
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
                    DatePickerKt.DatePicker(this.$state, this.$modifier, this.$dateFormatter, this.$title, this.$headline, this.$showModeToggle, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void DatePickerHeader-pc5RIQQ(w w0, p p0, long v, long v1, float f, p p1, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(-996037719);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            w w1 = p0 == null ? w.Companion : SizeKt.defaultMinSize-VpY3zN4$default(w.Companion, 0.0f, f, 1, null);
            w w2 = SizeKt.fillMaxWidth$default(w0, 0.0f, 1, null).then(w1);
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getSpaceBetween(), androidx.compose.ui.g.Companion.getStart(), o1, 6);
            int v4 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f1 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((s)o1), w2);
            f f2 = androidx.compose.ui.node.g.Companion;
            a a0 = f2.getConstructor();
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
            p p2 = z.e(f2, o2, n00, o2, f1);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v4)) {
                z.w(v4, ((s)o2), v4, p2);
            }
            e.B(f2, ((s)o2), w3, ((s)o1), 0x236CB056);
            if(p0 != null) {
                ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(v, a3.getValue(g.INSTANCE.getHeaderSupportingTextFont(), ((s)o1), 6), b.rememberComposableLambda(0x73691CE2, true, new p(p0) {
                    final p $title;

                    {
                        this.$title = p0;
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
                        p p0 = this.$title;
                        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getBottomStart(), false);
                        int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                        androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
                        w w0 = n.materializeModifier(((s)o0), w.Companion);
                        f f1 = androidx.compose.ui.node.g.Companion;
                        a a0 = f1.getConstructor();
                        if(((s)o0).getApplier() == null) {
                            k.invalidApplier();
                        }
                        ((s)o0).startReusableNode();
                        if(((s)o0).getInserting()) {
                            ((s)o0).createNode(a0);
                        }
                        else {
                            ((s)o0).useNode();
                        }
                        o o1 = Updater.constructor-impl(((s)o0));
                        p p1 = z.e(f1, o1, n00, o1, f0);
                        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                            z.w(v1, ((s)o1), v1, p1);
                        }
                        boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w0, 0));
                    }
                }, ((s)o1), 54), ((s)o1), v3 >> 6 & 14 | 0x180);
            }
            ((s)o1).endReplaceGroup();
            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(v1)), p1, ((s)o1), a1.$stable | v3 >> 12 & 0x70);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, p0, v, v1, f, p1, v2) {
                final int $$changed;
                final p $content;
                final long $headlineContentColor;
                final float $minHeight;
                final w $modifier;
                final p $title;
                final long $titleContentColor;

                {
                    this.$modifier = w0;
                    this.$title = p0;
                    this.$titleContentColor = v;
                    this.$headlineContentColor = v1;
                    this.$minHeight = f;
                    this.$content = p1;
                    this.$$changed = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    DatePickerKt.DatePickerHeader-pc5RIQQ(this.$modifier, this.$title, this.$titleContentColor, this.$headlineContentColor, this.$minHeight, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final g0 DatePickerState-sHin3Bw(Locale locale0, Long long0, Long long1, Z7.q q0, int v, Z1 z10) {
        return new h0(long0, long1, q0, v, z10, locale0, null);
    }

    public static g0 DatePickerState-sHin3Bw$default(Locale locale0, Long long0, Long long1, Z7.q q0, int v, Z1 z10, int v1, Object object0) {
        if((v1 & 2) != 0) {
            long0 = null;
        }
        if((v1 & 8) != 0) {
            q0 = DatePickerDefaults.INSTANCE.getYearRange();
        }
        if((v1 & 16) != 0) {
            v = q0.Companion.getPicker-jFl-4v0();
        }
        if((v1 & 0x20) != 0) {
            z10 = DatePickerDefaults.INSTANCE.getAllDates();
        }
        return DatePickerKt.DatePickerState-sHin3Bw(locale0, long0, ((v1 & 4) == 0 ? long1 : long0), q0, v, z10);
    }

    public static final void DisplayModeToggleButton-tER2X8s(w w0, int v, l l0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0x53146763);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        boolean z = false;
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if(q0.equals-impl0(v, q0.Companion.getPicker-jFl-4v0())) {
                ((s)o1).startReplaceGroup(0xE77D4A44);
                if((v2 & 0x380) == 0x100) {
                    z = true;
                }
                Object object0 = ((s)o1).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new a(l0) {
                        final l $onDisplayModeChange;

                        {
                            this.$onDisplayModeChange = l0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            q0 q00 = q0.box-impl(q0.Companion.getInput-jFl-4v0());
                            this.$onDisplayModeChange.invoke(q00);
                        }
                    };
                    ((s)o1).updateRememberedValue(object0);
                }
                IconButtonKt.IconButton(((a)object0), w0, false, null, null, M.INSTANCE.getLambda-1$material3_release(), ((s)o1), v2 << 3 & 0x70 | 0x30000, 28);
            }
            else {
                ((s)o1).startReplaceGroup(-410937381);
                if((v2 & 0x380) == 0x100) {
                    z = true;
                }
                Object object1 = ((s)o1).rememberedValue();
                if(z || object1 == o.Companion.getEmpty()) {
                    object1 = new a(l0) {
                        final l $onDisplayModeChange;

                        {
                            this.$onDisplayModeChange = l0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            q0 q00 = q0.box-impl(q0.Companion.getPicker-jFl-4v0());
                            this.$onDisplayModeChange.invoke(q00);
                        }
                    };
                    ((s)o1).updateRememberedValue(object1);
                }
                IconButtonKt.IconButton(((a)object1), w0, false, null, null, M.INSTANCE.getLambda-2$material3_release(), ((s)o1), v2 << 3 & 0x70 | 0x30000, 28);
            }
            ((s)o1).endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, v, l0, v1) {
                final int $$changed;
                final int $displayMode;
                final w $modifier;
                final l $onDisplayModeChange;

                {
                    this.$modifier = w0;
                    this.$displayMode = v;
                    this.$onDisplayModeChange = l0;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    DatePickerKt.DisplayModeToggleButton-tER2X8s(this.$modifier, this.$displayMode, this.$onDisplayModeChange, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void Month(androidx.compose.material3.internal.s s0, l l0, long v, Long long0, Long long1, b2 b20, d0 d00, Z1 z10, DatePickerColors datePickerColors0, o o0, int v1) {
        float f5;
        Locale locale1;
        int v13;
        s s2;
        int v12;
        int v11;
        boolean z4;
        Object object2;
        int v8;
        w w0;
        o o1 = ((s)o0).startRestartGroup(0x8DFBE7AB);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(s0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changed(long0) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v2 |= (((s)o1).changed(long1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v2 |= (((s)o1).changed(b20) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v2 |= (((0x200000 & v1) == 0 ? ((s)o1).changed(d00) : ((s)o1).changedInstance(d00)) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v2 |= (((s)o1).changed(z10) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v1) == 0) {
            v2 |= (((s)o1).changed(datePickerColors0) ? 0x4000000 : 0x2000000);
        }
        int v3 = v2;
        if((0x2492493 & v3) != 0x2492492 || !((s)o1).getSkipping()) {
            s s1 = (s)o1;
            s1.startReplaceGroup(0x6C90DE63);
            if(b20 == null) {
                w0 = w.Companion;
            }
            else {
                t t0 = w.Companion;
                Object object0 = s1.rememberedValue();
                if((((v3 & 0xE000000) == 0x4000000 ? 1 : 0) | ((v3 & 0x70000) == 0x20000 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                    object0 = new l(b20, datePickerColors0) {
                        final DatePickerColors $colors;
                        final b2 $rangeSelectionInfo;

                        {
                            this.$rangeSelectionInfo = b20;
                            this.$colors = datePickerColors0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((androidx.compose.ui.graphics.drawscope.f)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.graphics.drawscope.f f0) {
                            long v = this.$colors.getDayInSelectionRangeContainerColor-0d7_KjU();
                            DateRangePickerKt.drawRangeBackground-mxwnekA(f0, this.$rangeSelectionInfo, v);
                            ((Y)f0).drawContent();
                        }
                    };
                    s1.updateRememberedValue(object0);
                }
                w0 = i.drawWithContent(t0, ((l)object0));
            }
            s1.endReplaceGroup();
            Locale locale0 = r.defaultLocale(s1, 0);
            w w1 = SizeKt.requiredHeight-3ABfNKs(w.Companion, 6.0f * DatePickerKt.a).then(w0);
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getSpaceEvenly(), androidx.compose.ui.g.Companion.getStart(), s1, 6);
            int v4 = k.getCurrentCompositeKeyHash(s1, 0);
            androidx.compose.runtime.F f0 = s1.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s1, w1);
            float f1 = DatePickerKt.a;
            f f2 = androidx.compose.ui.node.g.Companion;
            a a0 = f2.getConstructor();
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
            p p0 = z.e(f2, s1, n00, s1, f0);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v4)) {
                z.w(v4, s1, v4, p0);
            }
            e.B(f2, s1, w2, s1, -647461340);
            int v6 = 0;
            for(int v5 = 0; v6 < 6; v5 = v9) {
                w w3 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
                n0 n01 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getSpaceEvenly(), androidx.compose.ui.g.Companion.getCenterVertically(), s1, 54);
                int v7 = k.getCurrentCompositeKeyHash(s1, 0);
                androidx.compose.runtime.F f3 = s1.getCurrentCompositionLocalMap();
                w w4 = n.materializeModifier(s1, w3);
                f f4 = androidx.compose.ui.node.g.Companion;
                a a1 = f4.getConstructor();
                if(s1.getApplier() == null) {
                    k.invalidApplier();
                }
                s1.startReusableNode();
                if(s1.getInserting()) {
                    s1.createNode(a1);
                }
                else {
                    s1.useNode();
                }
                p p1 = z.e(f4, s1, n01, s1, f3);
                if(s1.getInserting()) {
                    v8 = v6;
                    z.w(v7, s1, v7, p1);
                }
                else {
                    v8 = v6;
                    if(!A.areEqual(s1.rememberedValue(), v7)) {
                        z.w(v7, s1, v7, p1);
                    }
                }
                e.B(f4, s1, w4, s1, 0xFABB2F39);
                int v9 = v5;
                int v10 = 0;
                while(v10 < 7) {
                    if(v9 >= s0.getDaysFromStartOfWeekToFirstOfMonth() && v9 < s0.getNumberOfDays() + s0.getDaysFromStartOfWeekToFirstOfMonth()) {
                        s1.startReplaceGroup(0x5CB5139F);
                        int v14 = v9 - s0.getDaysFromStartOfWeekToFirstOfMonth();
                        v11 = v10;
                        v12 = v9;
                        long v15 = ((long)v14) * 86400000L + s0.getStartUtcTimeMillis();
                        boolean z = v15 == v;
                        boolean z1 = long0 != null && v15 == ((long)long0);
                        boolean z2 = long1 != null && v15 == ((long)long1);
                        s1.startReplaceGroup(-88360892);
                        if(b20 == null) {
                            z4 = false;
                        }
                        else {
                            boolean z3 = s1.changed(v15);
                            Object object1 = s1.rememberedValue();
                            if(((v3 & 0x70000) == 0x20000 | z3) != 0 || object1 == o.Companion.getEmpty()) {
                                object2 = S1.mutableStateOf$default(Boolean.valueOf(v15 >= (long0 == null ? 0x7FFFFFFFFFFFFFFFL : ((long)long0)) && v15 <= (long1 == null ? 0x8000000000000000L : ((long)long1))), null, 2, null);
                                s1.updateRememberedValue(object2);
                            }
                            else {
                                object2 = object1;
                            }
                            z4 = ((Boolean)((D0)object2).getValue()).booleanValue();
                        }
                        s1.endReplaceGroup();
                        StringBuilder stringBuilder0 = new StringBuilder();
                        s1.startReplaceGroup(-647730741);
                        if(b20 != null) {
                            if(z1) {
                                s1.startReplaceGroup(0xD964759C);
                                stringBuilder0.append(P.getString-2EP1pXo(G1.m3c_date_range_picker_start_headline, s1, 0));
                            }
                            else if(z2) {
                                s1.startReplaceGroup(0xD964853A);
                                stringBuilder0.append(P.getString-2EP1pXo(G1.m3c_date_range_picker_end_headline, s1, 0));
                            }
                            else if(z4) {
                                s1.startReplaceGroup(0xD9649499);
                                stringBuilder0.append(P.getString-2EP1pXo(G1.m3c_date_range_picker_day_in_range, s1, 0));
                            }
                            else {
                                s1.startReplaceGroup(0x532F0A46);
                            }
                            s1.endReplaceGroup();
                        }
                        s1.endReplaceGroup();
                        s1.startReplaceGroup(0xD9649F57);
                        if(z) {
                            if(stringBuilder0.length() > 0) {
                                stringBuilder0.append(", ");
                            }
                            stringBuilder0.append(P.getString-2EP1pXo(G1.m3c_date_picker_today_description, s1, 0));
                        }
                        s1.endReplaceGroup();
                        String s3 = stringBuilder0.length() == 0 ? null : stringBuilder0.toString();
                        String s4 = ((e0)d00).formatDate(v15, locale0, true);
                        if(s4 == null) {
                            s4 = "";
                        }
                        t t1 = w.Companion;
                        boolean z5 = s1.changed(v15);
                        Object object3 = s1.rememberedValue();
                        if(((v3 & 0x70) == 0x20 | z5) != 0 || object3 == o.Companion.getEmpty()) {
                            object3 = new a(l0, v15) {
                                final long $dateInMillis;
                                final l $onDateSelectionChange;

                                {
                                    this.$onDateSelectionChange = l0;
                                    this.$dateInMillis = v;
                                    super(0);
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    this.invoke();
                                    return L.INSTANCE;
                                }

                                public final void invoke() {
                                    this.$onDateSelectionChange.invoke(this.$dateInMillis);
                                }
                            };
                            s1.updateRememberedValue(object3);
                        }
                        boolean z6 = s1.changed(v15);
                        Object object4 = s1.rememberedValue();
                        if((z6 | (v3 & 0x1C00000) == 0x800000) != 0 || object4 == o.Companion.getEmpty()) {
                            object4 = Boolean.valueOf(((androidx.compose.material3.b0)z10).isSelectableYear(s0.getYear()) && ((androidx.compose.material3.b0)z10).isSelectableDate(v15));
                            s1.updateRememberedValue(object4);
                        }
                        boolean z7 = ((Boolean)object4).booleanValue();
                        if(s3 != null) {
                            s4 = s3 + ", " + s4;
                        }
                        s2 = s1;
                        v13 = v3;
                        f5 = f1;
                        locale1 = locale0;
                        DatePickerKt.a(t1, z1 || z2, ((a)object3), z1, z7, z, z4, s4, datePickerColors0, b.rememberComposableLambda(0x83160E21, true, new p(v14) {
                            final int $dayNumber;

                            {
                                this.$dayNumber = v;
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
                                TextKt.Text--4IGK_g(androidx.compose.material3.s.toLocalString$default(this.$dayNumber + 1, 0, 0, false, 7, null), q.clearAndSetSemantics(w.Companion, androidx.compose.material3.DatePickerKt.Month.1.1.3.1.INSTANCE), 0L, 0L, null, null, null, 0L, null, x.box-impl(x.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, null, null, o0, 0, 0, 0x1FDFC);

                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                                final class androidx.compose.material3.DatePickerKt.Month.1.1.3.1 extends Lambda implements l {
                                    public static final androidx.compose.material3.DatePickerKt.Month.1.1.3.1 INSTANCE;

                                    static {
                                        androidx.compose.material3.DatePickerKt.Month.1.1.3.1.INSTANCE = new androidx.compose.material3.DatePickerKt.Month.1.1.3.1();
                                    }

                                    public androidx.compose.material3.DatePickerKt.Month.1.1.3.1() {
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
                        }, s1, 54), s2, 0x30000006 | v3 & 0xE000000);
                    }
                    else {
                        v11 = v10;
                        v12 = v9;
                        s2 = s1;
                        v13 = v3;
                        locale1 = locale0;
                        f5 = f1;
                        s2.startReplaceGroup(0x5CAD3996);
                        i1.Spacer(SizeKt.requiredSize-VpY3zN4(w.Companion, f5, f5), s2, 6);
                    }
                    s2.endReplaceGroup();
                    v9 = v12 + 1;
                    v10 = v11 + 1;
                    f1 = f5;
                    s1 = s2;
                    locale0 = locale1;
                    v3 = v13;
                }
                s1.endReplaceGroup();
                s1.endNode();
                v6 = v8 + 1;
            }
            boolean z8 = !z.B(s1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s0, l0, v, long0, long1, b20, d00, z10, datePickerColors0, v1) {
                final int $$changed;
                final DatePickerColors $colors;
                final d0 $dateFormatter;
                final Long $endDateMillis;
                final androidx.compose.material3.internal.s $month;
                final l $onDateSelectionChange;
                final b2 $rangeSelectionInfo;
                final Z1 $selectableDates;
                final Long $startDateMillis;
                final long $todayMillis;

                {
                    this.$month = s0;
                    this.$onDateSelectionChange = l0;
                    this.$todayMillis = v;
                    this.$startDateMillis = long0;
                    this.$endDateMillis = long1;
                    this.$rangeSelectionInfo = b20;
                    this.$dateFormatter = d00;
                    this.$selectableDates = z10;
                    this.$colors = datePickerColors0;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    DatePickerKt.Month(this.$month, this.$onDateSelectionChange, this.$todayMillis, this.$startDateMillis, this.$endDateMillis, this.$rangeSelectionInfo, this.$dateFormatter, this.$selectableDates, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void WeekDays(DatePickerColors datePickerColors0, androidx.compose.material3.internal.n n0, o o0, int v) {
        s s1;
        o o1 = ((s)o0).startRestartGroup(0x91C365D1);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(datePickerColors0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(n0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            int v2 = n0.getFirstDayOfWeek();
            List list0 = n0.getWeekdayNames();
            ArrayList arrayList0 = new ArrayList();
            int v3 = list0.size();
            for(int v4 = v2 - 1; v4 < v3; ++v4) {
                arrayList0.add(list0.get(v4));
            }
            for(int v5 = 0; v5 < v2 - 1; ++v5) {
                arrayList0.add(list0.get(v5));
            }
            k0 k00 = a3.getValue(g.INSTANCE.getWeekdaysLabelTextFont(), o1, 6);
            float f = DatePickerKt.a;
            w w0 = SizeKt.fillMaxWidth$default(SizeKt.defaultMinSize-VpY3zN4$default(w.Companion, 0.0f, f, 1, null), 0.0f, 1, null);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getSpaceEvenly(), androidx.compose.ui.g.Companion.getCenterVertically(), o1, 54);
            int v6 = k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            androidx.compose.runtime.F f1 = s0.getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(s0, w0);
            f f2 = androidx.compose.ui.node.g.Companion;
            a a0 = f2.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f2, s0, n00, s0, f1);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p0);
            }
            e.B(f2, s0, w1, s0, 0x179D7D93);
            int v7 = arrayList0.size();
            int v8 = 0;
            while(v8 < v7) {
                Pair pair0 = (Pair)arrayList0.get(v8);
                t t0 = w.Companion;
                boolean z = s0.changed(pair0);
                Object object0 = s0.rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new l(pair0) {
                        final Pair $it;

                        {
                            this.$it = pair0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((androidx.compose.ui.semantics.w)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.semantics.w w0) {
                            SemanticsPropertiesKt.setContentDescription(w0, ((String)this.$it.getFirst()));
                        }
                    };
                    s0.updateRememberedValue(object0);
                }
                w w2 = SizeKt.size-VpY3zN4(q.clearAndSetSemantics(t0, ((l)object0)), f, f);
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getCenter(), false);
                int v9 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
                w w3 = n.materializeModifier(s0, w2);
                f f4 = androidx.compose.ui.node.g.Companion;
                a a1 = f4.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a1);
                }
                else {
                    s0.useNode();
                }
                p p1 = z.e(f4, s0, n01, s0, f3);
                if(s0.getInserting()) {
                    s1 = s0;
                    z.w(v9, s0, v9, p1);
                }
                else {
                    s1 = s0;
                    if(!A.areEqual(s0.rememberedValue(), v9)) {
                        z.w(v9, s0, v9, p1);
                    }
                }
                Updater.set-impl(s0, w3, f4.getSetModifier());
                TextKt.Text--4IGK_g(((String)pair0.getSecond()), SizeKt.wrapContentSize$default(t0, null, false, 3, null), datePickerColors0.getWeekdayContentColor-0d7_KjU(), 0L, null, null, null, 0L, null, x.box-impl(x.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, null, k00, s1, 0x30, 0, 0xFDF8);
                s1.endNode();
                ++v8;
                s0 = s1;
            }
            boolean z1 = !z.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(datePickerColors0, n0, v) {
                final int $$changed;
                final androidx.compose.material3.internal.n $calendarModel;
                final DatePickerColors $colors;

                {
                    this.$colors = datePickerColors0;
                    this.$calendarModel = n0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    DatePickerKt.WeekDays(this.$colors, this.$calendarModel, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void a(w w0, boolean z, a a0, boolean z1, boolean z2, boolean z3, boolean z4, String s, DatePickerColors datePickerColors0, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xAA7B06FB);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changed(z2) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changed(z3) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((s)o1).changed(z4) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v1 |= (((s)o1).changed(s) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v1 |= (((s)o1).changed(datePickerColors0) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v1) != 306783378 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            if((0x1C00000 & v1) == 0x800000 || object0 == o.Companion.getEmpty()) {
                object0 = new DatePickerKt.Day.1.1(s);
                ((s)o1).updateRememberedValue(object0);
            }
            SurfaceKt.Surface-d85dljk(z, a0, q.semantics(w0, true, ((l)object0)), z2, f2.getValue(g.INSTANCE.getDateContainerShape(), ((s)o1), 6), ((b0)datePickerColors0.dayContainerColor$material3_release(z, z2, z1, ((s)o1), v1 >> 15 & 0x1C00 | (v1 >> 3 & 14 | v1 >> 9 & 0x70 | v1 >> 3 & 0x380)).getValue()).unbox-impl(), ((b0)datePickerColors0.dayContentColor$material3_release(z3, z, z4, z2, ((s)o1), v1 >> 15 & 14 | v1 & 0x70 | v1 >> 12 & 0x380 | v1 >> 3 & 0x1C00 | v1 >> 12 & 0xE000).getValue()).unbox-impl(), 0.0f, 0.0f, (!z3 || z ? null : androidx.compose.foundation.s.BorderStroke-cXLIe8U(g.INSTANCE.getDateTodayContainerOutlineWidth-D9Ej5fM(), datePickerColors0.getTodayDateBorderColor-0d7_KjU())), null, b.rememberComposableLambda(-2031780827, true, new DatePickerKt.Day.2(p0), ((s)o1), 54), ((s)o1), v1 >> 3 & 7294, 0x30, 0x580);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new DatePickerKt.Day.3(w0, z, a0, z1, z2, z3, z4, s, datePickerColors0, p0, v));
        }
    }

    public static final void access$DatePickerContent(Long long0, long v, l l0, l l1, androidx.compose.material3.internal.n n0, Z7.q q0, d0 d00, Z1 z10, DatePickerColors datePickerColors0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(-434467002);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(long0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(n0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v2 |= (((0x200000 & v1) == 0 ? ((s)o1).changed(d00) : ((s)o1).changedInstance(d00)) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v2 |= (((s)o1).changed(z10) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v1) == 0) {
            v2 |= (((s)o1).changed(datePickerColors0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o1).getSkipping()) {
            androidx.compose.material3.internal.s s0 = n0.getMonth(v);
            int v3 = B.coerceAtLeast(s0.indexIn(q0), 0);
            LazyListState lazyListState0 = LazyListStateKt.rememberLazyListState(v3, 0, o1, 0, 2);
            Integer integer0 = v3;
            s s1 = (s)o1;
            boolean z = s1.changed(lazyListState0);
            boolean z1 = s1.changed(v3);
            Object object0 = s1.rememberedValue();
            if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new DatePickerKt.DatePickerContent.1.1(lazyListState0, v3, null);
                s1.updateRememberedValue(object0);
            }
            EffectsKt.LaunchedEffect(integer0, ((p)object0), s1, 0);
            Object object1 = s1.rememberedValue();
            androidx.compose.runtime.n n1 = o.Companion;
            if(object1 == n1.getEmpty()) {
                object1 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s1), s1);
            }
            V v4 = ((I)object1).getCoroutineScope();
            Object object2 = RememberSaveableKt.rememberSaveable(new Object[0], null, null, DatePickerKt.DatePickerContent.yearPickerVisible.2.INSTANCE, s1, 0xC00, 6);
            Locale locale0 = r.defaultLocale(s1, 0);
            t t0 = w.Companion;
            Arrangement arrangement0 = Arrangement.INSTANCE;
            d d0 = androidx.compose.ui.g.Companion;
            n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s1, 0);
            int v5 = k.getCurrentCompositeKeyHash(s1, 0);
            androidx.compose.runtime.F f0 = s1.getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(s1, t0);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v5)) {
                z.w(v5, s1, v5, p0);
            }
            Updater.set-impl(s1, w0, f1.getSetModifier());
            float f2 = DatePickerKt.c;
            w w1 = PaddingKt.padding-VpY3zN4$default(t0, f2, 0.0f, 2, null);
            boolean z2 = lazyListState0.getCanScrollForward();
            boolean z3 = lazyListState0.getCanScrollBackward();
            boolean z4 = ((Boolean)((D0)object2).getValue()).booleanValue();
            String s2 = ((e0)d00).formatMonthYear(v, locale0);
            if(s2 == null) {
                s2 = "-";
            }
            boolean z5 = s1.changedInstance(v4);
            boolean z6 = s1.changed(lazyListState0);
            Object object3 = s1.rememberedValue();
            if((z5 | z6) != 0 || object3 == n1.getEmpty()) {
                object3 = new DatePickerKt.DatePickerContent.2.1.1(v4, lazyListState0);
                s1.updateRememberedValue(object3);
            }
            boolean z7 = s1.changedInstance(v4);
            boolean z8 = s1.changed(lazyListState0);
            Object object4 = s1.rememberedValue();
            if((z7 | z8) != 0 || object4 == n1.getEmpty()) {
                object4 = new DatePickerKt.DatePickerContent.2.2.1(v4, lazyListState0);
                s1.updateRememberedValue(object4);
            }
            boolean z9 = s1.changed(((D0)object2));
            Object object5 = s1.rememberedValue();
            if(z9 || object5 == n1.getEmpty()) {
                object5 = new DatePickerKt.DatePickerContent.2.3.1(((D0)object2));
                s1.updateRememberedValue(object5);
            }
            DatePickerKt.c(w1, z2, z3, z4, s2, ((a)object3), ((a)object4), ((a)object5), datePickerColors0, s1, v2 & 0xE000000 | 6);
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v6 = k.getCurrentCompositeKeyHash(s1, 0);
            androidx.compose.runtime.F f3 = s1.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s1, t0);
            a a1 = f1.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a1);
            }
            else {
                s1.useNode();
            }
            p p1 = z.e(f1, s1, n01, s1, f3);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v6)) {
                z.w(v6, s1, v6, p1);
            }
            Updater.set-impl(s1, w2, f1.getSetModifier());
            w w3 = PaddingKt.padding-VpY3zN4$default(t0, f2, 0.0f, 2, null);
            n0 n02 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s1, 0);
            int v7 = k.getCurrentCompositeKeyHash(s1, 0);
            androidx.compose.runtime.F f4 = s1.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s1, w3);
            a a2 = f1.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a2);
            }
            else {
                s1.useNode();
            }
            p p2 = z.e(f1, s1, n02, s1, f4);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v7)) {
                z.w(v7, s1, v7, p2);
            }
            Updater.set-impl(s1, w4, f1.getSetModifier());
            DatePickerKt.WeekDays(datePickerColors0, n0, s1, v2 >> 24 & 14 | v2 >> 9 & 0x70);
            DatePickerKt.b(lazyListState0, long0, l0, l1, n0, q0, ((e0)d00), z10, datePickerColors0, s1, v2 & 0x1C00000 | (v2 << 3 & 0x70 | v2 & 0x380 | v2 & 0x1C00 | 0xE000 & v2 | 0x70000 & v2 | 0x380000 & v2) | v2 & 0xE000000);
            s1.endNode();
            AnimatedVisibilityKt.AnimatedVisibility(((Boolean)((D0)object2).getValue()).booleanValue(), androidx.compose.ui.draw.f.clipToBounds(t0), EnterExitTransitionKt.expandVertically$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.6f, 1, null)), EnterExitTransitionKt.shrinkVertically$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null)), null, b.rememberComposableLambda(1193716082, true, new DatePickerKt.DatePickerContent.2.4.2(v, ((D0)object2), v4, lazyListState0, q0, s0, z10, n0, datePickerColors0), s1, 54), s1, 0x30DB0, 16);
            boolean z10_1 = !j0.B(s1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new DatePickerKt.DatePickerContent.3(long0, v, l0, l1, n0, q0, d00, z10, datePickerColors0, v1));
        }
    }

    public static final boolean access$DatePickerContent$lambda$10(D0 d00) {
        return ((Boolean)d00.getValue()).booleanValue();
    }

    public static final void access$DatePickerContent$lambda$11(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }

    public static final void access$Day(w w0, boolean z, a a0, boolean z1, boolean z2, boolean z3, boolean z4, String s, DatePickerColors datePickerColors0, p p0, o o0, int v) {
        DatePickerKt.a(w0, z, a0, z1, z2, z3, z4, s, datePickerColors0, p0, o0, v);
    }

    public static final void access$HorizontalMonthsList(LazyListState lazyListState0, Long long0, l l0, l l1, androidx.compose.material3.internal.n n0, Z7.q q0, d0 d00, Z1 z10, DatePickerColors datePickerColors0, o o0, int v) {
        DatePickerKt.b(lazyListState0, long0, l0, l1, n0, q0, d00, z10, datePickerColors0, o0, v);
    }

    public static final void access$MonthsNavigation(w w0, boolean z, boolean z1, boolean z2, String s, a a0, a a1, a a2, DatePickerColors datePickerColors0, o o0, int v) {
        DatePickerKt.c(w0, z, z1, z2, s, a0, a1, a2, datePickerColors0, o0, v);
    }

    public static final void access$SwitchableDateEntryContent-d7iavvg(Long long0, long v, int v1, l l0, l l1, androidx.compose.material3.internal.n n0, Z7.q q0, d0 d00, Z1 z10, DatePickerColors datePickerColors0, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(0xCAA198EB);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(long0) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(l1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v3 |= (((s)o1).changedInstance(n0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v2) == 0) {
            v3 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v2) == 0) {
            v3 |= (((0x1000000 & v2) == 0 ? ((s)o1).changed(d00) : ((s)o1).changedInstance(d00)) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v2) == 0) {
            v3 |= (((s)o1).changed(z10) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v2) == 0) {
            v3 |= (((s)o1).changed(datePickerColors0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v3) != 306783378 || !((s)o1).getSkipping()) {
            int v4 = ((g0.e)((s)o1).consume(CompositionLocalsKt.getLocalDensity())).roundToPx-0680j_4(48.0f);
            q0 q00 = q0.box-impl(v1);
            w w0 = q.semantics$default(w.Companion, false, DatePickerKt.SwitchableDateEntryContent.1.INSTANCE, 1, null);
            boolean z = ((s)o1).changed(-v4);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new DatePickerKt.SwitchableDateEntryContent.2.1(-v4);
                ((s)o1).updateRememberedValue(object0);
            }
            AnimatedContentKt.AnimatedContent(q00, w0, ((l)object0), null, "DatePickerDisplayModeAnimation", null, b.rememberComposableLambda(0xE49854CB, true, new DatePickerKt.SwitchableDateEntryContent.3(long0, v, l0, l1, n0, q0, d00, z10, datePickerColors0), ((s)o1), 54), ((s)o1), v3 >> 6 & 14 | 0x186000, 40);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new DatePickerKt.SwitchableDateEntryContent.4(long0, v, v1, l0, l1, n0, q0, d00, z10, datePickerColors0, v2));
        }
    }

    public static final void access$Year(w w0, boolean z, boolean z1, a a0, boolean z2, String s, DatePickerColors datePickerColors0, p p0, o o0, int v) {
        Object object1;
        o o1 = ((s)o0).startRestartGroup(0xE37F0F0);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changed(z2) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changed(s) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((s)o1).changed(datePickerColors0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v1) != 4793490 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            if((((v1 & 0x380) == 0x100 ? 1 : 0) | ((v1 & 0x70) == 0x20 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object1 = !z1 || z ? null : androidx.compose.foundation.s.BorderStroke-cXLIe8U(g.INSTANCE.getDateTodayContainerOutlineWidth-D9Ej5fM(), datePickerColors0.getTodayDateBorderColor-0d7_KjU());
                ((s)o1).updateRememberedValue(object1);
            }
            else {
                object1 = object0;
            }
            Object object2 = ((s)o1).rememberedValue();
            if((0x70000 & v1) == 0x20000 || object2 == o.Companion.getEmpty()) {
                object2 = new DatePickerKt.Year.1.1(s);
                ((s)o1).updateRememberedValue(object2);
            }
            int v2 = v1 >> 3 & 14;
            SurfaceKt.Surface-d85dljk(z, a0, q.semantics(w0, true, ((l)object2)), z2, f2.getValue(g.INSTANCE.getSelectionYearStateLayerShape(), ((s)o1), 6), ((b0)datePickerColors0.yearContainerColor$material3_release(z, z2, ((s)o1), v2 | v1 >> 9 & 0x70 | v1 >> 12 & 0x380).getValue()).unbox-impl(), ((b0)datePickerColors0.yearContentColor$material3_release(z1, z, z2, ((s)o1), v1 >> 6 & 0x380 | (v1 >> 6 & 14 | v1 & 0x70) | v1 >> 9 & 0x1C00).getValue()).unbox-impl(), 0.0f, 0.0f, ((androidx.compose.foundation.r)object1), null, b.rememberComposableLambda(0xA23B0D06, true, new DatePickerKt.Year.2(p0), ((s)o1), 54), ((s)o1), v2 | v1 >> 6 & 0x70 | v1 >> 3 & 0x1C00, 0x30, 0x580);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new DatePickerKt.Year.3(w0, z, z1, a0, z2, s, datePickerColors0, p0, v));
        }
    }

    public static final void access$YearPicker(w w0, long v, l l0, Z1 z10, androidx.compose.material3.internal.n n0, Z7.q q0, DatePickerColors datePickerColors0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xB34B779C);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z10) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(n0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v2 |= (((s)o1).changed(datePickerColors0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            TextKt.ProvideTextStyle(a3.getValue(g.INSTANCE.getSelectionYearLabelTextFont(), o1, 6), b.rememberComposableLambda(1301915789, true, new DatePickerKt.YearPicker.1(n0, v, q0, datePickerColors0, w0, l0, z10), o1, 54), o1, 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new DatePickerKt.YearPicker.2(w0, v, l0, z10, n0, q0, datePickerColors0, v1));
        }
    }

    public static final void access$YearPickerMenuButton(a a0, boolean z, w w0, p p0, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(409654418);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 4) == 0 ? w0 : w.Companion;
            long v3 = ((b0)((s)o1).consume(Z.getLocalContentColor())).unbox-impl();
            ButtonKt.TextButton(a0, w2, false, B.k.getCircleShape(), androidx.compose.material3.o.INSTANCE.textButtonColors-ro_MJ88(0L, v3, 0L, 0L, ((s)o1), 0x6000, 13), null, null, null, null, b.rememberComposableLambda(0x71309FB5, true, new DatePickerKt.YearPickerMenuButton.1(p0, z), ((s)o1), 54), ((s)o1), v2 & 14 | 0x301B0000 | v2 >> 3 & 0x70, 388);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new DatePickerKt.YearPickerMenuButton.2(a0, z, w1, p0, v, v1));
        }
    }

    public static final List access$customScrollActions(LazyGridState lazyGridState0, V v0, String s, String s1) {
        DatePickerKt.customScrollActions.scrollUpAction.1 datePickerKt$customScrollActions$scrollUpAction$10 = new DatePickerKt.customScrollActions.scrollUpAction.1(lazyGridState0, v0);
        DatePickerKt.customScrollActions.scrollDownAction.1 datePickerKt$customScrollActions$scrollDownAction$10 = new DatePickerKt.customScrollActions.scrollDownAction.1(lazyGridState0, v0);
        return kotlin.collections.h0.listOf(new androidx.compose.ui.semantics.e[]{new androidx.compose.ui.semantics.e(s, datePickerKt$customScrollActions$scrollUpAction$10), new androidx.compose.ui.semantics.e(s1, datePickerKt$customScrollActions$scrollDownAction$10)});
    }

    public static final O0 access$getDatePickerHeadlinePadding$p() {
        return DatePickerKt.f;
    }

    public static final O0 access$getDatePickerTitlePadding$p() {
        return DatePickerKt.e;
    }

    public static final float access$getYearsVerticalPadding$p() {
        return DatePickerKt.g;
    }

    public static final void b(LazyListState lazyListState0, Long long0, l l0, l l1, androidx.compose.material3.internal.n n0, Z7.q q0, d0 d00, Z1 z10, DatePickerColors datePickerColors0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x891A68CB);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(lazyListState0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(long0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(l1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changedInstance(n0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((0x200000 & v) == 0 ? ((s)o1).changed(d00) : ((s)o1).changedInstance(d00)) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v1 |= (((s)o1).changed(z10) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v1 |= (((s)o1).changed(datePickerColors0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v1) != 0x2492492 || !((s)o1).getSkipping()) {
            m m0 = n0.getToday();
            boolean z = ((s)o1).changed(q0);
            Object object0 = ((s)o1).rememberedValue();
            int v2 = 1;
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = n0.getMonth(q0.getFirst(), 1);
                ((s)o1).updateRememberedValue(object0);
            }
            TextKt.ProvideTextStyle(a3.getValue(g.INSTANCE.getDateLabelTextFont(), ((s)o1), 6), b.rememberComposableLambda(1504086906, true, new DatePickerKt.HorizontalMonthsList.1(lazyListState0, q0, n0, ((androidx.compose.material3.internal.s)object0), l0, m0, long0, d00, z10, datePickerColors0), ((s)o1), 54), ((s)o1), 0x30);
            if((v1 & 0x1C00) != 0x800) {
                v2 = 0;
            }
            boolean z1 = ((s)o1).changedInstance(n0);
            boolean z2 = ((s)o1).changedInstance(q0);
            Object object1 = ((s)o1).rememberedValue();
            if((((v1 & 14) == 4 ? 1 : 0) | v2 | z1 | z2) != 0 || object1 == o.Companion.getEmpty()) {
                DatePickerKt.HorizontalMonthsList.2.1 datePickerKt$HorizontalMonthsList$2$10 = new DatePickerKt.HorizontalMonthsList.2.1(lazyListState0, l1, n0, q0, null);
                ((s)o1).updateRememberedValue(datePickerKt$HorizontalMonthsList$2$10);
                object1 = datePickerKt$HorizontalMonthsList$2$10;
            }
            EffectsKt.LaunchedEffect(lazyListState0, ((p)object1), ((s)o1), v1 & 14);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new DatePickerKt.HorizontalMonthsList.3(lazyListState0, long0, l0, l1, n0, q0, d00, z10, datePickerColors0, v));
        }
    }

    public static final void c(w w0, boolean z, boolean z1, boolean z2, String s, a a0, a a1, a a2, DatePickerColors datePickerColors0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xD1DEC6D6);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed(z2) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changed(s) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v1 |= (((s)o1).changedInstance(a2) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v1 |= (((s)o1).changed(datePickerColors0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v1) != 0x2492492 || !((s)o1).getSkipping()) {
            w w1 = SizeKt.requiredHeight-3ABfNKs(SizeKt.fillMaxWidth$default(w0, 0.0f, 1, null), DatePickerKt.b);
            androidx.compose.foundation.layout.s s1 = z2 ? Arrangement.INSTANCE.getStart() : Arrangement.INSTANCE.getSpaceBetween();
            n0 n00 = W0.rowMeasurePolicy(s1, androidx.compose.ui.g.Companion.getCenterVertically(), o1, 0x30);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a3 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a3);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(datePickerColors0.getNavigationContentColor-0d7_KjU())), b.rememberComposableLambda(-962805198, true, new DatePickerKt.MonthsNavigation.1.1(a2, z2, s, a1, z1, a0, z), ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new DatePickerKt.MonthsNavigation.2(w0, z, z1, z2, s, a0, a1, a2, datePickerColors0, v));
        }
    }

    public static final float getDatePickerHorizontalPadding() {
        return DatePickerKt.c;
    }

    public static final O0 getDatePickerModeTogglePadding() {
        return DatePickerKt.d;
    }

    public static final float getMonthYearHeight() {
        return DatePickerKt.b;
    }

    public static final float getRecommendedSizeForAccessibility() {
        return DatePickerKt.a;
    }

    public static final int numberOfMonthsInRange(Z7.q q0) {
        return (q0.getLast() - q0.getFirst() + 1) * 12;
    }

    public static final g0 rememberDatePickerState-EU0dCGE(Long long0, Long long1, Z7.q q0, int v, Z1 z10, o o0, int v1, int v2) {
        Long long2 = (v2 & 1) == 0 ? long0 : null;
        Long long3 = (v2 & 2) == 0 ? long1 : long2;
        Z7.q q1 = (v2 & 4) == 0 ? q0 : DatePickerDefaults.INSTANCE.getYearRange();
        int v3 = (v2 & 8) == 0 ? v : q0.Companion.getPicker-jFl-4v0();
        Z1 z11 = (v2 & 16) == 0 ? z10 : DatePickerDefaults.INSTANCE.getAllDates();
        int v4 = 0;
        Locale locale0 = r.defaultLocale(o0, 0);
        androidx.compose.runtime.saveable.i i0 = h0.Companion.Saver(z11, locale0);
        int v5 = ((v1 & 14 ^ 6) <= 4 || !((s)o0).changed(long2)) && (v1 & 6) != 4 ? 0 : 1;
        int v6 = ((v1 & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(long3)) && (v1 & 0x30) != 0x20 ? 0 : 1;
        boolean z = ((s)o0).changedInstance(q1);
        int v7 = ((v1 & 0x1C00 ^ 0xC00) <= 0x800 || !((s)o0).changed(v3)) && (v1 & 0xC00) != 0x800 ? 0 : 1;
        if((0xE000 & v1 ^ 0x6000) > 0x4000 && ((s)o0).changed(z11) || (v1 & 0x6000) == 0x4000) {
            v4 = 1;
        }
        boolean z1 = ((s)o0).changedInstance(locale0);
        Object object0 = ((s)o0).rememberedValue();
        if((v5 | v6 | z | v7 | v4 | z1) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new a(long2, long3, q1, v3, z11, locale0) {
                final int $initialDisplayMode;
                final Long $initialDisplayedMonthMillis;
                final Long $initialSelectedDateMillis;
                final Locale $locale;
                final Z1 $selectableDates;
                final Z7.q $yearRange;

                {
                    this.$initialSelectedDateMillis = long0;
                    this.$initialDisplayedMonthMillis = long1;
                    this.$yearRange = q0;
                    this.$initialDisplayMode = v;
                    this.$selectableDates = z10;
                    this.$locale = locale0;
                    super(0);
                }

                public final h0 invoke() {
                    return new h0(this.$initialSelectedDateMillis, this.$initialDisplayedMonthMillis, this.$yearRange, this.$initialDisplayMode, this.$selectableDates, this.$locale, null);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        g0 g00 = (h0)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((a)object0), ((s)o0), 0, 4);
        ((androidx.compose.material3.f)g00).setSelectableDates(z11);
        return g00;
    }

    public static final Object updateDisplayedMonth(LazyListState lazyListState0, l l0, androidx.compose.material3.internal.n n0, Z7.q q0, kotlin.coroutines.d d0) {
        Object object0 = N1.snapshotFlow(new a(lazyListState0) {
            final LazyListState $lazyListState;

            {
                this.$lazyListState = lazyListState0;
                super(0);
            }

            public final Integer invoke() {
                return this.$lazyListState.getFirstVisibleItemIndex();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }).collect(new f0(lazyListState0, l0, n0, q0), d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}


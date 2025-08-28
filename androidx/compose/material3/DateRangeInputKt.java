package androidx.compose.material3;

import U7.a;
import U7.l;
import U7.p;
import Z7.q;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.internal.P;
import androidx.compose.material3.internal.n;
import androidx.compose.material3.internal.t;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.Locale;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class DateRangeInputKt {
    public static final float a;

    static {
        DateRangeInputKt.a = 8.0f;
    }

    public static final void DateRangeInputContent(Long long0, Long long1, p p0, n n0, q q0, d0 d00, Z1 z10, DatePickerColors datePickerColors0, o o0, int v) {
        int v7;
        o o1 = ((s)o0).startRestartGroup(-607499086);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(long0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(long1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(n0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changedInstance(q0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((v & 0x40000) == 0 ? ((s)o1).changed(d00) : ((s)o1).changedInstance(d00)) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((s)o1).changed(z10) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v1 |= (((s)o1).changed(datePickerColors0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v1) != 4793490 || !((s)o1).getSkipping()) {
            Locale locale0 = r.defaultLocale(o1, 0);
            s s0 = (s)o1;
            boolean z = s0.changed(locale0);
            Object object0 = s0.rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = n0.getDateInputFormat(locale0);
                s0.updateRememberedValue(object0);
            }
            String s1 = P.getString-2EP1pXo(G1.m3c_date_input_invalid_for_pattern, s0, 0);
            String s2 = P.getString-2EP1pXo(G1.m3c_date_input_invalid_year_range, s0, 0);
            String s3 = P.getString-2EP1pXo(G1.m3c_date_input_invalid_not_allowed, s0, 0);
            String s4 = P.getString-2EP1pXo(G1.m3c_date_range_input_invalid_range_input, s0, 0);
            boolean z1 = s0.changed(((t)object0));
            boolean z2 = (v1 & 0x70000) == 0x20000 || (v1 & 0x40000) != 0 && s0.changed(d00);
            Object object1 = s0.rememberedValue();
            if((z1 | z2) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new a0(q0, z10, ((t)object0), d00, s1, s2, s3, s4, null, null, 0x300, null);
                s0.updateRememberedValue(object1);
            }
            ((a0)object1).setCurrentStartDateMillis$material3_release(long0);
            ((a0)object1).setCurrentEndDateMillis$material3_release(long1);
            androidx.compose.ui.t t0 = w.Companion;
            w w0 = PaddingKt.padding(t0, DateInputKt.getInputTextFieldPadding());
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(DateRangeInputKt.a), g.Companion.getTop(), s0, 6);
            int v2 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w1 = androidx.compose.ui.n.materializeModifier(s0, w0);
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
            p p1 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p1);
            }
            Updater.set-impl(s0, w1, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            String s5 = ((t)object0).getPatternWithDelimiters().toUpperCase(Locale.ROOT);
            A.checkNotNullExpressionValue(s5, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            String s6 = P.getString-2EP1pXo(G1.m3c_date_range_picker_start_headline, s0, 0);
            w w2 = X0.weight$default(y00, t0, 0.5f, false, 2, null);
            M0 m00 = N0.Companion;
            int v3 = m00.getStartDateInput-J2x2o4M();
            Object object2 = s0.rememberedValue();
            if((((v1 & 0x380) == 0x100 ? 1 : 0) | ((v1 & 0x70) == 0x20 ? 1 : 0)) != 0 || object2 == o.Companion.getEmpty()) {
                object2 = new l(p0, long1) {
                    final p $onDatesSelectionChange;
                    final Long $selectedEndDateMillis;

                    {
                        this.$onDatesSelectionChange = p0;
                        this.$selectedEndDateMillis = long0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Long)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Long long0) {
                        this.$onDatesSelectionChange.invoke(long0, this.$selectedEndDateMillis);
                    }
                };
                s0.updateRememberedValue(object2);
            }
            int v4 = v1 >> 21 & 14;
            int v5 = 0;
            DateInputKt.DateInputTextField-tQNruF0(w2, long0, ((l)object2), n0, b.rememberComposableLambda(801434508, true, new p(s6, s5) {
                final String $pattern;
                final String $startRangeText;

                {
                    this.$startRangeText = s;
                    this.$pattern = s1;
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
                    String s = this.$startRangeText;
                    androidx.compose.ui.t t0 = w.Companion;
                    boolean z = ((s)o0).changed(s);
                    boolean z1 = ((s)o0).changed(this.$pattern);
                    String s1 = this.$startRangeText;
                    String s2 = this.$pattern;
                    Object object0 = ((s)o0).rememberedValue();
                    if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                        object0 = new l(s2) {
                            final String $pattern;
                            final String $startRangeText;

                            {
                                this.$startRangeText = s;
                                this.$pattern = s1;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((androidx.compose.ui.semantics.w)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.semantics.w w0) {
                                SemanticsPropertiesKt.setContentDescription(w0, this.$startRangeText + ", " + this.$pattern);
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    TextKt.Text--4IGK_g(s, androidx.compose.ui.semantics.q.semantics$default(t0, false, ((l)object0), 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)o0), 0, 0, 0x1FFFC);
                }
            }, s0, 54), b.rememberComposableLambda(665407211, true, new p(s5) {
                final String $pattern;

                {
                    this.$pattern = s;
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
                    w w0 = androidx.compose.ui.semantics.q.clearAndSetSemantics(w.Companion, androidx.compose.material3.DateRangeInputKt.DateRangeInputContent.2.3.1.INSTANCE);
                    TextKt.Text--4IGK_g(this.$pattern, w0, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, o0, 0, 0, 0x1FFFC);

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.material3.DateRangeInputKt.DateRangeInputContent.2.3.1 extends Lambda implements l {
                        public static final androidx.compose.material3.DateRangeInputKt.DateRangeInputContent.2.3.1 INSTANCE;

                        static {
                            androidx.compose.material3.DateRangeInputKt.DateRangeInputContent.2.3.1.INSTANCE = new androidx.compose.material3.DateRangeInputKt.DateRangeInputContent.2.3.1();
                        }

                        public androidx.compose.material3.DateRangeInputKt.DateRangeInputContent.2.3.1() {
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
            }, s0, 54), v3, ((a0)object1), ((t)object0), locale0, datePickerColors0, s0, v1 << 3 & 0x70 | 0x1B6000 | v1 & 0x1C00, v4);
            String s7 = P.getString-2EP1pXo(G1.m3c_date_range_picker_end_headline, s0, 0);
            w w3 = X0.weight$default(y00, t0, 0.5f, false, 2, null);
            int v6 = m00.getEndDateInput-J2x2o4M();
            if((v1 & 14) == 4) {
                v5 = 1;
            }
            Object object3 = s0.rememberedValue();
            if((((v1 & 0x380) == 0x100 ? 1 : 0) | v5) != 0 || object3 == o.Companion.getEmpty()) {
                v7 = v1 & 0x70;
                object3 = new l(p0, long0) {
                    final p $onDatesSelectionChange;
                    final Long $selectedStartDateMillis;

                    {
                        this.$onDatesSelectionChange = p0;
                        this.$selectedStartDateMillis = long0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Long)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Long long0) {
                        this.$onDatesSelectionChange.invoke(this.$selectedStartDateMillis, long0);
                    }
                };
                s0.updateRememberedValue(object3);
            }
            else {
                v7 = v1 & 0x70;
            }
            DateInputKt.DateInputTextField-tQNruF0(w3, long1, ((l)object3), n0, b.rememberComposableLambda(0x36543135, true, new p(s7, s5) {
                final String $endRangeText;
                final String $pattern;

                {
                    this.$endRangeText = s;
                    this.$pattern = s1;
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
                    String s = this.$endRangeText;
                    androidx.compose.ui.t t0 = w.Companion;
                    boolean z = ((s)o0).changed(s);
                    boolean z1 = ((s)o0).changed(this.$pattern);
                    String s1 = this.$endRangeText;
                    String s2 = this.$pattern;
                    Object object0 = ((s)o0).rememberedValue();
                    if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                        object0 = new l(s2) {
                            final String $endRangeText;
                            final String $pattern;

                            {
                                this.$endRangeText = s;
                                this.$pattern = s1;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((androidx.compose.ui.semantics.w)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.semantics.w w0) {
                                SemanticsPropertiesKt.setContentDescription(w0, this.$endRangeText + ", " + this.$pattern);
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    TextKt.Text--4IGK_g(s, androidx.compose.ui.semantics.q.semantics$default(t0, false, ((l)object0), 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)o0), 0, 0, 0x1FFFC);
                }
            }, s0, 54), b.rememberComposableLambda(0xC6AD38D4, true, new p(s5) {
                final String $pattern;

                {
                    this.$pattern = s;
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
                    w w0 = androidx.compose.ui.semantics.q.clearAndSetSemantics(w.Companion, androidx.compose.material3.DateRangeInputKt.DateRangeInputContent.2.6.1.INSTANCE);
                    TextKt.Text--4IGK_g(this.$pattern, w0, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, o0, 0, 0, 0x1FFFC);

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.material3.DateRangeInputKt.DateRangeInputContent.2.6.1 extends Lambda implements l {
                        public static final androidx.compose.material3.DateRangeInputKt.DateRangeInputContent.2.6.1 INSTANCE;

                        static {
                            androidx.compose.material3.DateRangeInputKt.DateRangeInputContent.2.6.1.INSTANCE = new androidx.compose.material3.DateRangeInputKt.DateRangeInputContent.2.6.1();
                        }

                        public androidx.compose.material3.DateRangeInputKt.DateRangeInputContent.2.6.1() {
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
            }, s0, 54), v6, ((a0)object1), ((t)object0), locale0, datePickerColors0, s0, v7 | 0x1B6000 | v1 & 0x1C00, v4);
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(long0, long1, p0, n0, q0, d00, z10, datePickerColors0, v) {
                final int $$changed;
                final n $calendarModel;
                final DatePickerColors $colors;
                final d0 $dateFormatter;
                final p $onDatesSelectionChange;
                final Z1 $selectableDates;
                final Long $selectedEndDateMillis;
                final Long $selectedStartDateMillis;
                final q $yearRange;

                {
                    this.$selectedStartDateMillis = long0;
                    this.$selectedEndDateMillis = long1;
                    this.$onDatesSelectionChange = p0;
                    this.$calendarModel = n0;
                    this.$yearRange = q0;
                    this.$dateFormatter = d00;
                    this.$selectableDates = z10;
                    this.$colors = datePickerColors0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    DateRangeInputKt.DateRangeInputContent(this.$selectedStartDateMillis, this.$selectedEndDateMillis, this.$onDatesSelectionChange, this.$calendarModel, this.$yearRange, this.$dateFormatter, this.$selectableDates, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}


package androidx.compose.material3;

import U7.a;
import U7.l;
import U7.p;
import Z7.q;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.D;
import androidx.compose.material3.internal.P;
import androidx.compose.material3.internal.m;
import androidx.compose.material3.internal.n;
import androidx.compose.material3.internal.t;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.u1;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.text.i0;
import androidx.compose.ui.text.input.C;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.w;
import java.util.Locale;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.text.T;

public abstract class DateInputKt {
    public static final O0 a;
    public static final float b;

    static {
        DateInputKt.a = PaddingKt.PaddingValues-a9UjIt4$default(24.0f, 10.0f, 24.0f, 0.0f, 8, null);
        DateInputKt.b = 16.0f;
    }

    public static final void DateInputContent(Long long0, l l0, n n0, q q0, d0 d00, Z1 z10, DatePickerColors datePickerColors0, o o0, int v) {
        s s3;
        int v2;
        t t0;
        Locale locale1;
        o o1 = ((s)o0).startRestartGroup(643325609);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(long0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(n0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((v & 0x8000) == 0 ? ((s)o1).changed(d00) : ((s)o1).changedInstance(d00)) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changed(z10) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((s)o1).changed(datePickerColors0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v1) != 0x92492 || !((s)o1).getSkipping()) {
            Locale locale0 = r.defaultLocale(o1, 0);
            boolean z = ((s)o1).changed(locale0);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = n0.getDateInputFormat(locale0);
                ((s)o1).updateRememberedValue(object0);
            }
            String s = P.getString-2EP1pXo(G1.m3c_date_input_invalid_for_pattern, ((s)o1), 0);
            String s1 = P.getString-2EP1pXo(G1.m3c_date_input_invalid_year_range, ((s)o1), 0);
            String s2 = P.getString-2EP1pXo(G1.m3c_date_input_invalid_not_allowed, ((s)o1), 0);
            boolean z1 = ((s)o1).changed(((t)object0));
            boolean z2 = (v1 & 0xE000) == 0x4000 || (0x8000 & v1) != 0 && ((s)o1).changed(d00);
            Object object1 = ((s)o1).rememberedValue();
            if((z1 | z2) != 0 || object1 == o.Companion.getEmpty()) {
                locale1 = locale0;
                t0 = (t)object0;
                v2 = v1;
                a0 a00 = new a0(q0, z10, ((t)object0), d00, s, s1, s2, "", null, null, 0x300, null);
                s3 = (s)o1;
                s3.updateRememberedValue(a00);
                object1 = a00;
            }
            else {
                locale1 = locale0;
                t0 = (t)object0;
                v2 = v1;
                s3 = (s)o1;
            }
            String s4 = t0.getPatternWithDelimiters().toUpperCase(Locale.ROOT);
            A.checkNotNullExpressionValue(s4, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            String s5 = P.getString-2EP1pXo(G1.m3c_date_input_label, s3, 0);
            w w0 = PaddingKt.padding(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), DateInputKt.a);
            int v3 = N0.Companion.getSingleDateInput-J2x2o4M();
            ((a0)object1).setCurrentStartDateMillis$material3_release(long0);
            DateInputKt.DateInputTextField-tQNruF0(w0, long0, l0, n0, b.rememberComposableLambda(0x9394082B, true, new p(s5, s4) {
                final String $labelText;
                final String $pattern;

                {
                    this.$labelText = s;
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
                    String s = this.$labelText;
                    androidx.compose.ui.t t0 = w.Companion;
                    boolean z = ((s)o0).changed(s);
                    boolean z1 = ((s)o0).changed(this.$pattern);
                    String s1 = this.$labelText;
                    String s2 = this.$pattern;
                    Object object0 = ((s)o0).rememberedValue();
                    if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                        object0 = new l(s2) {
                            final String $labelText;
                            final String $pattern;

                            {
                                this.$labelText = s;
                                this.$pattern = s1;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((androidx.compose.ui.semantics.w)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.semantics.w w0) {
                                SemanticsPropertiesKt.setContentDescription(w0, this.$labelText + ", " + this.$pattern);
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    TextKt.Text--4IGK_g(s, androidx.compose.ui.semantics.q.semantics$default(t0, false, ((l)object0), 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)o0), 0, 0, 0x1FFFC);
                }
            }, s3, 54), b.rememberComposableLambda(-564233108, true, new p(s4) {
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
                    w w0 = androidx.compose.ui.semantics.q.clearAndSetSemantics(w.Companion, androidx.compose.material3.DateInputKt.DateInputContent.3.1.INSTANCE);
                    TextKt.Text--4IGK_g(this.$pattern, w0, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, o0, 0, 0, 0x1FFFC);

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.material3.DateInputKt.DateInputContent.3.1 extends Lambda implements l {
                        public static final androidx.compose.material3.DateInputKt.DateInputContent.3.1 INSTANCE;

                        static {
                            androidx.compose.material3.DateInputKt.DateInputContent.3.1.INSTANCE = new androidx.compose.material3.DateInputKt.DateInputContent.3.1();
                        }

                        public androidx.compose.material3.DateInputKt.DateInputContent.3.1() {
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
            }, s3, 54), v3, ((a0)object1), t0, locale1, datePickerColors0, s3, v2 << 3 & 0x70 | 0x1B6006 | v2 << 3 & 0x380 | v2 << 3 & 0x1C00, v2 >> 18 & 14);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(long0, l0, n0, q0, d00, z10, datePickerColors0, v) {
                final int $$changed;
                final n $calendarModel;
                final DatePickerColors $colors;
                final d0 $dateFormatter;
                final l $onDateSelectionChange;
                final Z1 $selectableDates;
                final Long $selectedDateMillis;
                final q $yearRange;

                {
                    this.$selectedDateMillis = long0;
                    this.$onDateSelectionChange = l0;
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
                    DateInputKt.DateInputContent(this.$selectedDateMillis, this.$onDateSelectionChange, this.$calendarModel, this.$yearRange, this.$dateFormatter, this.$selectableDates, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void DateInputTextField-tQNruF0(w w0, Long long0, l l0, n n0, p p0, p p1, int v, a0 a00, t t0, Locale locale0, DatePickerColors datePickerColors0, o o0, int v1, int v2) {
        D0 d01;
        int v6;
        s s0;
        int v5;
        o o1 = ((s)o0).startRestartGroup(-857008589);
        int v3 = 4;
        int v4 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v4 |= (((s)o1).changed(long0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v4 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v4 |= (((s)o1).changedInstance(n0) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v4 |= (((s)o1).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v4 |= (((s)o1).changedInstance(p1) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v4 |= (((s)o1).changed(a00) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v1) == 0) {
            v4 |= (((s)o1).changed(t0) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v1) == 0) {
            v4 |= (((s)o1).changedInstance(locale0) ? 0x20000000 : 0x10000000);
        }
        if((v2 & 6) == 0) {
            if(!((s)o1).changed(datePickerColors0)) {
                v3 = 2;
            }
            v5 = v2 | v3;
        }
        else {
            v5 = v2;
        }
        if((306783379 & v4) != 306783378 || (v5 & 3) != 2 || !((s)o1).getSkipping()) {
            Object object0 = RememberSaveableKt.rememberSaveable(new Object[0], null, null, androidx.compose.material3.DateInputKt.DateInputTextField.errorText.1.INSTANCE, o1, 0xC00, 6);
            i i0 = Y.Companion.getSaver();
            boolean z = ((s)o1).changedInstance(n0);
            boolean z1 = ((s)o1).changedInstance(locale0);
            Object object1 = ((s)o1).rememberedValue();
            if(((v4 & 0x70) == 0x20 | z | ((0xE000000 & v4) == 0x4000000 ? 1 : 0) | z1) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new a(long0, n0, t0, locale0) {
                    final n $calendarModel;
                    final t $dateInputFormat;
                    final Long $initialDateMillis;
                    final Locale $locale;

                    {
                        this.$initialDateMillis = long0;
                        this.$calendarModel = n0;
                        this.$dateInputFormat = t0;
                        this.$locale = locale0;
                        super(0);
                    }

                    public final D0 invoke() {
                        Long long0 = this.$initialDateMillis;
                        if(long0 != null) {
                            String s = this.$calendarModel.formatWithPattern(long0.longValue(), this.$dateInputFormat.getPatternWithoutDelimiters(), this.$locale);
                            return s == null ? S1.mutableStateOf$default(new Y("", i0.TextRange(0, 0), null, 4, null), null, 2, null) : S1.mutableStateOf$default(new Y(s, i0.TextRange(0, 0), null, 4, null), null, 2, null);
                        }
                        return S1.mutableStateOf$default(new Y("", i0.TextRange(0, 0), null, 4, null), null, 2, null);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            D0 d00 = RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((a)object1), ((s)o1), 0, 4);
            Object object2 = d00.getValue();
            boolean z2 = ((s)o1).changed(d00);
            boolean z3 = ((s)o1).changed(((D0)object0));
            boolean z4 = ((s)o1).changedInstance(n0);
            boolean z5 = ((s)o1).changedInstance(locale0);
            Object object3 = ((s)o1).rememberedValue();
            if(((0xE000000 & v4) == 0x4000000 | z2 | z3 | ((v4 & 0x380) == 0x100 ? 1 : 0) | z4 | ((0x1C00000 & v4) == 0x800000 ? 1 : 0) | ((0x380000 & v4) == 0x100000 ? 1 : 0) | z5) != 0 || object3 == o.Companion.getEmpty()) {
                s0 = (s)o1;
                v6 = v4;
                d01 = (D0)object0;
                androidx.compose.material3.DateInputKt.DateInputTextField.1.1 dateInputKt$DateInputTextField$1$10 = new l(t0, ((D0)object0), l0, n0, a00, v, locale0, d00) {
                    final n $calendarModel;
                    final t $dateInputFormat;
                    final a0 $dateInputValidator;
                    final D0 $errorText;
                    final int $inputIdentifier;
                    final Locale $locale;
                    final l $onDateSelectionChange;
                    final D0 $text$delegate;

                    {
                        this.$dateInputFormat = t0;
                        this.$errorText = d00;
                        this.$onDateSelectionChange = l0;
                        this.$calendarModel = n0;
                        this.$dateInputValidator = a00;
                        this.$inputIdentifier = v;
                        this.$locale = locale0;
                        this.$text$delegate = d01;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Y)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Y y0) {
                        if(y0.getText().length() <= this.$dateInputFormat.getPatternWithoutDelimiters().length()) {
                            String s = y0.getText();
                            for(int v = 0; true; ++v) {
                                if(v >= s.length()) {
                                    DateInputKt.access$DateInputTextField_tQNruF0$lambda$5(this.$text$delegate, y0);
                                    String s1 = T.trim(y0.getText()).toString();
                                    Object object0 = null;
                                    if(s1.length() == 0 || s1.length() < this.$dateInputFormat.getPatternWithoutDelimiters().length()) {
                                        this.$errorText.setValue("");
                                        this.$onDateSelectionChange.invoke(null);
                                        return;
                                    }
                                    m m0 = this.$calendarModel.parse(s1, this.$dateInputFormat.getPatternWithoutDelimiters());
                                    String s2 = this.$dateInputValidator.validate-XivgLIo(m0, this.$inputIdentifier, this.$locale);
                                    this.$errorText.setValue(s2);
                                    l l0 = this.$onDateSelectionChange;
                                    if(((CharSequence)this.$errorText.getValue()).length() == 0 && m0 != null) {
                                        object0 = m0.getUtcTimeMillis();
                                    }
                                    l0.invoke(object0);
                                    break;
                                }
                                if(!Character.isDigit(s.charAt(v))) {
                                    break;
                                }
                            }
                        }
                    }
                };
                s0.updateRememberedValue(dateInputKt$DateInputTextField$1$10);
                object3 = dateInputKt$DateInputTextField$1$10;
            }
            else {
                s0 = (s)o1;
                v6 = v4;
                d01 = (D0)object0;
            }
            w w1 = PaddingKt.padding-qDBjuR0$default(w0, 0.0f, 0.0f, 0.0f, (T.isBlank(((CharSequence)d01.getValue())) ? DateInputKt.b : 0.0f), 7, null);
            boolean z6 = s0.changed(d01);
            Object object4 = s0.rememberedValue();
            if(z6 || object4 == o.Companion.getEmpty()) {
                object4 = new l(d01) {
                    final D0 $errorText;

                    {
                        this.$errorText = d00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        if(!T.isBlank(((CharSequence)this.$errorText.getValue()))) {
                            SemanticsPropertiesKt.error(w0, ((String)this.$errorText.getValue()));
                        }
                    }
                };
                s0.updateRememberedValue(object4);
            }
            w w2 = androidx.compose.ui.semantics.q.semantics$default(w1, false, ((l)object4), 1, null);
            androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(0xDCB6EB5A, true, new p(d01) {
                final D0 $errorText;

                {
                    this.$errorText = d00;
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
                    if(!T.isBlank(((CharSequence)this.$errorText.getValue()))) {
                        TextKt.Text--4IGK_g(((String)this.$errorText.getValue()), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, o0, 0, 0, 0x1FFFE);
                    }
                }
            }, s0, 54);
            boolean z7 = T.isBlank(((CharSequence)d01.getValue()));
            l0 l00 = new l0(t0);
            int v7 = C.Companion.getNumber-PjHm6EE();
            int v8 = androidx.compose.ui.text.input.t.Companion.getDone-eUduSuo();
            OutlinedTextFieldKt.OutlinedTextField(((Y)object2), ((l)object3), w2, false, false, null, p0, p1, null, null, null, null, a0, !z7, l00, new D(0, Boolean.FALSE, v7, v8, null, null, null, 0x71, null), null, true, 0, 0, null, null, datePickerColors0.getDateTextFieldColors(), s0, v6 << 6 & 0x1F80000, 0xC30180, 0, 0x3D0F38);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, long0, l0, n0, p0, p1, v, a00, t0, locale0, datePickerColors0, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final n $calendarModel;
                final DatePickerColors $colors;
                final t $dateInputFormat;
                final a0 $dateInputValidator;
                final Long $initialDateMillis;
                final int $inputIdentifier;
                final p $label;
                final Locale $locale;
                final w $modifier;
                final l $onDateSelectionChange;
                final p $placeholder;

                {
                    this.$modifier = w0;
                    this.$initialDateMillis = long0;
                    this.$onDateSelectionChange = l0;
                    this.$calendarModel = n0;
                    this.$label = p0;
                    this.$placeholder = p1;
                    this.$inputIdentifier = v;
                    this.$dateInputValidator = a00;
                    this.$dateInputFormat = t0;
                    this.$locale = locale0;
                    this.$colors = datePickerColors0;
                    this.$$changed = v1;
                    this.$$changed1 = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    DateInputKt.DateInputTextField-tQNruF0(this.$modifier, this.$initialDateMillis, this.$onDateSelectionChange, this.$calendarModel, this.$label, this.$placeholder, this.$inputIdentifier, this.$dateInputValidator, this.$dateInputFormat, this.$locale, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1));
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/D0;", "", "invoke", "()Landroidx/compose/runtime/D0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.DateInputKt.DateInputTextField.errorText.1 extends Lambda implements a {
            public static final androidx.compose.material3.DateInputKt.DateInputTextField.errorText.1 INSTANCE;

            static {
                androidx.compose.material3.DateInputKt.DateInputTextField.errorText.1.INSTANCE = new androidx.compose.material3.DateInputKt.DateInputTextField.errorText.1();
            }

            public androidx.compose.material3.DateInputKt.DateInputTextField.errorText.1() {
                super(0);
            }

            public final D0 invoke() {
                return S1.mutableStateOf$default("", null, 2, null);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public static final void access$DateInputTextField_tQNruF0$lambda$5(D0 d00, Y y0) {
        d00.setValue(y0);
    }

    public static final O0 getInputTextFieldPadding() {
        return DateInputKt.a;
    }
}


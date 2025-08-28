package androidx.compose.material3;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.W0;
import androidx.compose.material3.internal.P;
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
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.Locale;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class DateRangePickerDefaults {
    public static final int $stable;
    public static final DateRangePickerDefaults INSTANCE;

    static {
        DateRangePickerDefaults.INSTANCE = new DateRangePickerDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void DateRangePickerHeadline-v84Udv0(Long long0, Long long1, int v, d0 d00, w w0, o o0, int v1, int v2) {
        w w1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x9FF907E0);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(long0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(long1) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((v1 & 0x1000) == 0 ? ((s)o1).changed(d00) : ((s)o1).changedInstance(d00)) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            v3 |= (((s)o1).changed(this) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 16) == 0 ? w0 : w.Companion;
            String s = P.getString-2EP1pXo(G1.m3c_date_range_picker_start_headline, o1, 0);
            String s1 = P.getString-2EP1pXo(G1.m3c_date_range_picker_end_headline, o1, 0);
            this.a(long0, long1, v, d00, w2, s, s1, b.rememberComposableLambda(0x1CC74401, true, new p() {
                final String $startDateText;

                {
                    this.$startDateText = s;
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
                    TextKt.Text--4IGK_g(this.$startDateText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, o0, 0, 0, 0x1FFFE);
                }
            }, o1, 54), b.rememberComposableLambda(0xA53DE742, true, new p() {
                final String $endDateText;

                {
                    this.$endDateText = s;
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
                    TextKt.Text--4IGK_g(this.$endDateText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, o0, 0, 0, 0x1FFFE);
                }
            }, o1, 54), N.INSTANCE.getLambda-1$material3_release(), o1, v3 & 14 | 0x36C00000 | v3 & 0x70 | v3 & 0x380 | v3 & 0x1C00 | 0xE000 & v3, v3 >> 15 & 14);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(long0, long1, v, d00, w1, v1, v2) {
                final int $$changed;
                final int $$default;
                final d0 $dateFormatter;
                final int $displayMode;
                final w $modifier;
                final Long $selectedEndDateMillis;
                final Long $selectedStartDateMillis;
                final DateRangePickerDefaults $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = dateRangePickerDefaults0;
                    this.$selectedStartDateMillis = long0;
                    this.$selectedEndDateMillis = long1;
                    this.$displayMode = v;
                    this.$dateFormatter = d00;
                    this.$modifier = w0;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.DateRangePickerHeadline-v84Udv0(this.$selectedStartDateMillis, this.$selectedEndDateMillis, this.$displayMode, this.$dateFormatter, this.$modifier, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public final void DateRangePickerTitle-hOD91z4(int v, w w0, o o0, int v1, int v2) {
        w w1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-1412719908);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? v1 | (((s)o1).changed(v) ? 4 : 2) : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v3 & 19) != 18 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 2) == 0 ? w0 : w.Companion;
            p0 p00 = q0.Companion;
            if(q0.equals-impl0(v, p00.getPicker-jFl-4v0())) {
                ((s)o1).startReplaceGroup(980469064);
                TextKt.Text--4IGK_g(P.getString-2EP1pXo(G1.m3c_date_range_picker_title, ((s)o1), 0), w2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)o1), v3 & 0x70, 0, 0x1FFFC);
            }
            else if(q0.equals-impl0(v, p00.getInput-jFl-4v0())) {
                ((s)o1).startReplaceGroup(980473063);
                TextKt.Text--4IGK_g(P.getString-2EP1pXo(G1.m3c_date_range_input_title, ((s)o1), 0), w2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)o1), v3 & 0x70, 0, 0x1FFFC);
            }
            else {
                ((s)o1).startReplaceGroup(0x13AB0485);
            }
            ((s)o1).endReplaceGroup();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, w1, v1, v2) {
                final int $$changed;
                final int $$default;
                final int $displayMode;
                final w $modifier;
                final DateRangePickerDefaults $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = dateRangePickerDefaults0;
                    this.$displayMode = v;
                    this.$modifier = w0;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.DateRangePickerTitle-hOD91z4(this.$displayMode, this.$modifier, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public final void a(Long long0, Long long1, int v, d0 d00, w w0, String s, String s1, p p0, p p1, p p2, o o0, int v1, int v2) {
        o o1 = ((s)o0).startRestartGroup(0xCF1A3F64);
        int v3 = (v1 & 6) == 0 ? (((s)o1).changed(long0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(long1) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((v1 & 0x1000) == 0 ? ((s)o1).changed(d00) : ((s)o1).changedInstance(d00)) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= (((s)o1).changed(s1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(p2) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v3) != 306783378 || (v2 & 1) != 0 || !((s)o1).getSkipping()) {
            Locale locale0 = r.defaultLocale(o1, 0);
            String s2 = d0.formatDate$default(d00, long0, locale0, false, 4, null);
            String s3 = d0.formatDate$default(d00, long1, locale0, false, 4, null);
            String s4 = ((e0)d00).formatDate(long0, locale0, true);
            s s5 = (s)o1;
            s5.startReplaceGroup(0x3F5E8210);
            String s6 = "";
            if(s4 == null) {
                p0 p00 = q0.Companion;
                if(q0.equals-impl0(v, p00.getPicker-jFl-4v0())) {
                    s5.startReplaceGroup(0x3F5EA122);
                    s4 = P.getString-2EP1pXo(G1.m3c_date_picker_no_selection_description, s5, 0);
                    s5.endReplaceGroup();
                }
                else if(q0.equals-impl0(v, p00.getInput-jFl-4v0())) {
                    s5.startReplaceGroup(0x3F5EACBD);
                    s4 = P.getString-2EP1pXo(G1.m3c_date_input_no_input_description, s5, 0);
                    s5.endReplaceGroup();
                }
                else {
                    s5.startReplaceGroup(0xAC78082F);
                    s5.endReplaceGroup();
                    s4 = "";
                }
            }
            s5.endReplaceGroup();
            String s7 = ((e0)d00).formatDate(long1, locale0, true);
            s5.startReplaceGroup(0x3F5EC0EE);
            if(s7 == null) {
                p0 p01 = q0.Companion;
                if(q0.equals-impl0(v, p01.getPicker-jFl-4v0())) {
                    s5.startReplaceGroup(0x3F5EDFC2);
                    s6 = P.getString-2EP1pXo(G1.m3c_date_picker_no_selection_description, s5, 0);
                }
                else if(q0.equals-impl0(v, p01.getInput-jFl-4v0())) {
                    s5.startReplaceGroup(0x3F5EEB5D);
                    s6 = P.getString-2EP1pXo(G1.m3c_date_input_no_input_description, s5, 0);
                }
                else {
                    s5.startReplaceGroup(-1400922737);
                }
                s5.endReplaceGroup();
            }
            else {
                s6 = s7;
            }
            s5.endReplaceGroup();
            String s8 = s + ": " + s4;
            String s9 = s1 + ": " + s6;
            boolean z = s5.changed(s8);
            boolean z1 = s5.changed(s9);
            Object object0 = s5.rememberedValue();
            if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new DateRangePickerDefaults.DateRangePickerHeadline.4.1(s8, s9);
                s5.updateRememberedValue(object0);
            }
            w w1 = q.clearAndSetSemantics(w0, ((l)object0));
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(4.0f), g.Companion.getCenterVertically(), s5, 54);
            int v4 = k.getCurrentCompositeKeyHash(s5, 0);
            F f0 = s5.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s5, w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s5.getApplier() == null) {
                k.invalidApplier();
            }
            s5.startReusableNode();
            if(s5.getInserting()) {
                s5.createNode(a0);
            }
            else {
                s5.useNode();
            }
            p p3 = z.e(f1, s5, n00, s5, f0);
            if(s5.getInserting() || !A.areEqual(s5.rememberedValue(), v4)) {
                z.w(v4, s5, v4, p3);
            }
            Updater.set-impl(s5, w2, f1.getSetModifier());
            if(s2 == null) {
                s5.startReplaceGroup(303604222);
                p0.invoke(s5, ((int)(v3 >> 21 & 14)));
            }
            else {
                s5.startReplaceGroup(303536053);
                TextKt.Text--4IGK_g(s2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s5, 0, 0, 0x1FFFE);
            }
            s5.endReplaceGroup();
            p2.invoke(s5, ((int)(v3 >> 27 & 14)));
            if(s3 == null) {
                s5.startReplaceGroup(0x121B8DA0);
                p1.invoke(s5, ((int)(v3 >> 24 & 14)));
            }
            else {
                s5.startReplaceGroup(303729431);
                TextKt.Text--4IGK_g(s3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s5, 0, 0, 0x1FFFE);
            }
            s5.endReplaceGroup();
            s5.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new DateRangePickerDefaults.DateRangePickerHeadline.6(this, long0, long1, v, d00, w0, s, s1, p0, p1, p2, v1, v2));
        }
    }

    public static final void access$DateRangePickerHeadline-0YIUgSQ(DateRangePickerDefaults dateRangePickerDefaults0, Long long0, Long long1, int v, d0 d00, w w0, String s, String s1, p p0, p p1, p p2, o o0, int v1, int v2) {
        dateRangePickerDefaults0.a(long0, long1, v, d00, w0, s, s1, p0, p1, p2, o0, v1, v2);
    }
}


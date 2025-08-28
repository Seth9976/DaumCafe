package androidx.compose.material3;

import G.g;
import G.i;
import G.l;
import U7.p;
import Z7.q;
import androidx.compose.animation.core.B;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.z;
import androidx.compose.animation.j0;
import androidx.compose.foundation.gestures.E;
import androidx.compose.foundation.gestures.V;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.internal.P;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.h;
import androidx.compose.ui.w;
import java.util.Locale;
import kotlin.L;

public final class DatePickerDefaults {
    public static final int $stable = 0;
    public static final DatePickerDefaults INSTANCE = null;
    public static final String YearAbbrMonthDaySkeleton = "yMMMd";
    public static final String YearMonthSkeleton = "yMMMM";
    public static final String YearMonthWeekdayDaySkeleton = "yMMMMEEEEd";
    public static final q a;
    public static final float b;
    public static final b0 c;

    static {
        DatePickerDefaults.INSTANCE = new DatePickerDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
        DatePickerDefaults.a = new q(1900, 2100);
        DatePickerDefaults.b = l.INSTANCE.getLevel0-D9Ej5fM();
        DatePickerDefaults.c = new b0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void DatePickerHeadline-3kbWawI(Long long0, int v, d0 d00, w w0, o o0, int v1, int v2) {
        w w1;
        String s4;
        int v3;
        o o1 = ((s)o0).startRestartGroup(1502835813);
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
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((v1 & 0x200) == 0 ? ((s)o1).changed(d00) : ((s)o1).changedInstance(d00)) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x800 : 0x400);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 8) == 0 ? w0 : w.Companion;
            Locale locale0 = r.defaultLocale(o1, 0);
            String s = d0.formatDate$default(d00, long0, locale0, false, 4, null);
            String s1 = ((e0)d00).formatDate(long0, locale0, true);
            s s2 = (s)o1;
            s2.startReplaceGroup(0x4479D549);
            String s3 = "";
            if(s1 == null) {
                p0 p00 = q0.Companion;
                if(q0.equals-impl0(v, p00.getPicker-jFl-4v0())) {
                    s2.startReplaceGroup(0x4479F3C0);
                    s1 = P.getString-2EP1pXo(G1.m3c_date_picker_no_selection_description, s2, 0);
                    s2.endReplaceGroup();
                }
                else if(q0.equals-impl0(v, p00.getInput-jFl-4v0())) {
                    s2.startReplaceGroup(0x4479FF5B);
                    s1 = P.getString-2EP1pXo(G1.m3c_date_input_no_input_description, s2, 0);
                    s2.endReplaceGroup();
                }
                else {
                    s2.startReplaceGroup(0x4AC70951);
                    s2.endReplaceGroup();
                    s1 = "";
                }
            }
            s2.endReplaceGroup();
            s2.startReplaceGroup(1148850481);
            if(s == null) {
                p0 p01 = q0.Companion;
                if(q0.equals-impl0(v, p01.getPicker-jFl-4v0())) {
                    s2.startReplaceGroup(1148853330);
                    s = P.getString-2EP1pXo(G1.m3c_date_picker_headline, s2, 0);
                    s2.endReplaceGroup();
                    s4 = s;
                }
                else if(q0.equals-impl0(v, p01.getInput-jFl-4v0())) {
                    s2.startReplaceGroup(0x447A2631);
                    s = P.getString-2EP1pXo(G1.m3c_date_input_headline, s2, 0);
                    s2.endReplaceGroup();
                    s4 = s;
                }
                else {
                    s2.startReplaceGroup(0x4ACB97B1);
                    s2.endReplaceGroup();
                    s4 = "";
                }
            }
            else {
                s4 = s;
            }
            s2.endReplaceGroup();
            p0 p02 = q0.Companion;
            if(q0.equals-impl0(v, p02.getPicker-jFl-4v0())) {
                s2.startReplaceGroup(1148862013);
                s3 = P.getString-2EP1pXo(G1.m3c_date_picker_headline_description, s2, 0);
            }
            else if(q0.equals-impl0(v, p02.getInput-jFl-4v0())) {
                s2.startReplaceGroup(0x447A48FC);
                s3 = P.getString-2EP1pXo(G1.m3c_date_input_headline_description, s2, 0);
            }
            else {
                s2.startReplaceGroup(0x4ACFE811);
            }
            s2.endReplaceGroup();
            String s5 = j0.n(1, s3, "format(this, *args)", new Object[]{s1});
            boolean z = s2.changed(s5);
            Object object0 = s2.rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new U7.l() {
                    final String $headlineDescription;

                    {
                        this.$headlineDescription = s;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        SemanticsPropertiesKt.setLiveRegion-hR3wRGc(w0, h.Companion.getPolite-0phEisY());
                        SemanticsPropertiesKt.setContentDescription(w0, this.$headlineDescription);
                    }
                };
                s2.updateRememberedValue(object0);
            }
            TextKt.Text--4IGK_g(s4, androidx.compose.ui.semantics.q.semantics$default(w2, false, ((U7.l)object0), 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, s2, 0, 0xC00, 0x1DFFC);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(long0, v, d00, w1, v1, v2) {
                final int $$changed;
                final int $$default;
                final d0 $dateFormatter;
                final int $displayMode;
                final w $modifier;
                final Long $selectedDateMillis;
                final DatePickerDefaults $tmp9_rcvr;

                {
                    this.$tmp9_rcvr = datePickerDefaults0;
                    this.$selectedDateMillis = long0;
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
                    this.$tmp9_rcvr.DatePickerHeadline-3kbWawI(this.$selectedDateMillis, this.$displayMode, this.$dateFormatter, this.$modifier, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public final void DatePickerTitle-hOD91z4(int v, w w0, o o0, int v1, int v2) {
        w w1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x1383EF3B);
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
                ((s)o1).startReplaceGroup(406439148);
                TextKt.Text--4IGK_g(P.getString-2EP1pXo(G1.m3c_date_picker_title, ((s)o1), 0), w2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)o1), v3 & 0x70, 0, 0x1FFFC);
            }
            else if(q0.equals-impl0(v, p00.getInput-jFl-4v0())) {
                ((s)o1).startReplaceGroup(406443211);
                TextKt.Text--4IGK_g(P.getString-2EP1pXo(G1.m3c_date_input_title, ((s)o1), 0), w2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)o1), v3 & 0x70, 0, 0x1FFFC);
            }
            else {
                ((s)o1).startReplaceGroup(0xEF0208A3);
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
                final DatePickerDefaults $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = datePickerDefaults0;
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
                    this.$tmp0_rcvr.DatePickerTitle-hOD91z4(this.$displayMode, this.$modifier, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public final DatePickerColors colors(o o0, int v) {
        return this.getDefaultDatePickerColors(W0.INSTANCE.getColorScheme(o0, 6), o0, v << 3 & 0x70);
    }

    public final DatePickerColors colors-bSRYm20(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, long v23, TextFieldColors textFieldColors0, o o0, int v24, int v25, int v26, int v27) {
        long v28 = (v27 & 1) == 0 ? v : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v29 = (v27 & 2) == 0 ? v1 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v30 = (v27 & 4) == 0 ? v2 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v31 = (v27 & 8) == 0 ? v3 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v32 = (v27 & 16) == 0 ? v4 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v33 = (v27 & 0x20) == 0 ? v5 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v34 = (v27 & 0x40) == 0 ? v6 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v35 = (v27 & 0x80) == 0 ? v7 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v36 = (v27 & 0x100) == 0 ? v8 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v37 = (v27 & 0x200) == 0 ? v9 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v38 = (v27 & 0x400) == 0 ? v10 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v39 = (v27 & 0x800) == 0 ? v11 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v40 = (v27 & 0x1000) == 0 ? v12 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v41 = (v27 & 0x2000) == 0 ? v13 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v42 = (v27 & 0x4000) == 0 ? v14 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v43 = (v27 & 0x8000) == 0 ? v15 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v44 = (v27 & 0x10000) == 0 ? v16 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v45 = (v27 & 0x20000) == 0 ? v17 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v46 = (v27 & 0x40000) == 0 ? v18 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v47 = (v27 & 0x80000) == 0 ? v19 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v48 = (v27 & 0x100000) == 0 ? v20 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v49 = (v27 & 0x200000) == 0 ? v21 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v50 = (v27 & 0x400000) == 0 ? v22 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        long v51 = (v27 & 0x800000) == 0 ? v23 : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        return (v27 & 0x1000000) == 0 ? this.getDefaultDatePickerColors(W0.INSTANCE.getColorScheme(o0, 6), o0, v26 >> 12 & 0x70).copy-tNwlRmA(v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v50, v49, v51, textFieldColors0) : this.getDefaultDatePickerColors(W0.INSTANCE.getColorScheme(o0, 6), o0, v26 >> 12 & 0x70).copy-tNwlRmA(v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47, v48, v50, v49, v51, null);
    }

    public final d0 dateFormatter(String s, String s1, String s2) {
        return new e0(s, s1, s2);
    }

    public static d0 dateFormatter$default(DatePickerDefaults datePickerDefaults0, String s, String s1, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s = "yMMMM";
        }
        if((v & 2) != 0) {
            s1 = "yMMMd";
        }
        if((v & 4) != 0) {
            s2 = "yMMMMEEEEd";
        }
        return datePickerDefaults0.dateFormatter(s, s1, s2);
    }

    public final Z1 getAllDates() {
        return DatePickerDefaults.c;
    }

    public final DatePickerColors getDefaultDatePickerColors(G g0, o o0, int v) {
        DatePickerColors datePickerColors0 = g0.getDefaultDatePickerColorsCached$material3_release();
        ((s)o0).startReplaceGroup(0xD9099E73);
        if(datePickerColors0 == null) {
            datePickerColors0 = new DatePickerColors(I.fromToken(g0, g.INSTANCE.getContainerColor()), I.fromToken(g0, g.INSTANCE.getHeaderSupportingTextColor()), I.fromToken(g0, g.INSTANCE.getHeaderHeadlineColor()), I.fromToken(g0, g.INSTANCE.getWeekdaysLabelTextColor()), I.fromToken(g0, g.INSTANCE.getRangeSelectionMonthSubheadColor()), g0.getOnSurfaceVariant-0d7_KjU(), I.fromToken(g0, g.INSTANCE.getSelectionYearUnselectedLabelTextColor()), androidx.compose.ui.graphics.b0.copy-wmQWz5c$default(I.fromToken(g0, g.INSTANCE.getSelectionYearUnselectedLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, g.INSTANCE.getDateTodayLabelTextColor()), I.fromToken(g0, g.INSTANCE.getSelectionYearSelectedLabelTextColor()), androidx.compose.ui.graphics.b0.copy-wmQWz5c$default(I.fromToken(g0, g.INSTANCE.getSelectionYearSelectedLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, g.INSTANCE.getSelectionYearSelectedContainerColor()), androidx.compose.ui.graphics.b0.copy-wmQWz5c$default(I.fromToken(g0, g.INSTANCE.getSelectionYearSelectedContainerColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, g.INSTANCE.getDateUnselectedLabelTextColor()), androidx.compose.ui.graphics.b0.copy-wmQWz5c$default(I.fromToken(g0, g.INSTANCE.getDateUnselectedLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, g.INSTANCE.getDateSelectedLabelTextColor()), androidx.compose.ui.graphics.b0.copy-wmQWz5c$default(I.fromToken(g0, g.INSTANCE.getDateSelectedLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, g.INSTANCE.getDateSelectedContainerColor()), androidx.compose.ui.graphics.b0.copy-wmQWz5c$default(I.fromToken(g0, g.INSTANCE.getDateSelectedContainerColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, g.INSTANCE.getDateTodayLabelTextColor()), I.fromToken(g0, g.INSTANCE.getDateTodayContainerOutlineColor()), I.fromToken(g0, g.INSTANCE.getRangeSelectionActiveIndicatorContainerColor()), I.fromToken(g0, g.INSTANCE.getSelectionDateInRangeLabelTextColor()), I.fromToken(g0, i.INSTANCE.getColor()), OutlinedTextFieldDefaults.INSTANCE.getDefaultOutlinedTextFieldColors(g0, ((s)o0), v & 14 | 0x30), null);
            g0.setDefaultDatePickerColorsCached$material3_release(datePickerColors0);
        }
        ((s)o0).endReplaceGroup();
        return datePickerColors0;
    }

    public final w1 getShape(o o0, int v) {
        return f2.getValue(g.INSTANCE.getContainerShape(), o0, 6);
    }

    public final float getTonalElevation-D9Ej5fM() {
        return DatePickerDefaults.b;
    }

    public final q getYearRange() {
        return DatePickerDefaults.a;
    }

    public final E rememberSnapFlingBehavior$material3_release(LazyListState lazyListState0, z z0, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            z0 = B.exponentialDecay$default(0.0f, 0.0f, 3, null);
        }
        boolean z1 = ((s)o0).changed(z0);
        boolean z2 = (v & 14 ^ 6) > 4 && ((s)o0).changed(lazyListState0) || (v & 6) == 4;
        Object object0 = ((s)o0).rememberedValue();
        if((z2 | z1) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = androidx.compose.foundation.gestures.snapping.l.snapFlingBehavior(new c0(androidx.compose.foundation.gestures.snapping.i.SnapLayoutInfoProvider$default(lazyListState0, null, 2, null)), z0, f.spring$default(0.0f, 400.0f, null, 5, null));
            ((s)o0).updateRememberedValue(object0);
        }
        return (V)object0;
    }
}


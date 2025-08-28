package androidx.compose.material3;

import B.e;
import G.g;
import G.h;
import U7.a;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import androidx.compose.ui.window.i;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class DatePickerDialog_androidKt {
    public static final O0 a;
    public static final float b;
    public static final float c;

    static {
        DatePickerDialog_androidKt.a = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 6.0f, 8.0f, 3, null);
        DatePickerDialog_androidKt.b = 8.0f;
        DatePickerDialog_androidKt.c = 12.0f;
    }

    public static final void DatePickerDialog-GmEhDVc(a a0, p p0, w w0, p p1, w1 w10, float f, DatePickerColors datePickerColors0, i i0, q q0, o o0, int v, int v1) {
        i i1;
        DatePickerColors datePickerColors1;
        float f1;
        w1 w11;
        p p2;
        w w1;
        w w2;
        DatePickerColors datePickerColors2;
        float f2;
        w1 w12;
        int v3;
        i i2;
        p p3;
        DatePickerColors datePickerColors3;
        w1 w13;
        int v2;
        o o1 = ((s)o0).startRestartGroup(-36517340);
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
            v2 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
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
            v2 |= (((s)o1).changedInstance(p1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= ((v1 & 16) != 0 || !((s)o1).changed(w10) ? 0x2000 : 0x4000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o1).changed(datePickerColors0) ? 0x80000 : 0x100000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(i0) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v1 & 4) == 0 ? w0 : w.Companion;
                p p4 = (v1 & 8) == 0 ? p1 : null;
                if((v1 & 16) == 0) {
                    w13 = w10;
                }
                else {
                    w13 = DatePickerDefaults.INSTANCE.getShape(((s)o1), 6);
                    v2 &= 0xFFFF1FFF;
                }
                float f3 = (v1 & 0x20) == 0 ? f : DatePickerDefaults.INSTANCE.getTonalElevation-D9Ej5fM();
                if((v1 & 0x40) == 0) {
                    datePickerColors3 = datePickerColors0;
                }
                else {
                    datePickerColors3 = DatePickerDefaults.INSTANCE.colors(((s)o1), 6);
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) == 0) {
                    i2 = i0;
                    p3 = p4;
                    w12 = w13;
                    f2 = f3;
                    datePickerColors2 = datePickerColors3;
                }
                else {
                    p3 = p4;
                    w12 = w13;
                    f2 = f3;
                    datePickerColors2 = datePickerColors3;
                    i2 = new i(false, false, false, 3, null);
                }
                v3 = v2;
                w2 = w3;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                p3 = p1;
                i2 = i0;
                v3 = v2;
                w12 = w10;
                f2 = f;
                datePickerColors2 = datePickerColors0;
                w2 = w0;
            }
            ((s)o1).endDefaults();
            AlertDialogKt.BasicAlertDialog(a0, SizeKt.wrapContentHeight$default(w2, null, false, 3, null), i2, b.rememberComposableLambda(-10625622, true, new p(w12, datePickerColors2, f2, q0, p3, p0) {
                final DatePickerColors $colors;
                final p $confirmButton;
                final q $content;
                final p $dismissButton;
                final w1 $shape;
                final float $tonalElevation;

                {
                    this.$shape = w10;
                    this.$colors = datePickerColors0;
                    this.$tonalElevation = f;
                    this.$content = q0;
                    this.$dismissButton = p0;
                    this.$confirmButton = p1;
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
                    w w0 = SizeKt.heightIn-VpY3zN4$default(SizeKt.requiredWidth-3ABfNKs(w.Companion, g.INSTANCE.getContainerWidth-D9Ej5fM()), 0.0f, g.INSTANCE.getContainerHeight-D9Ej5fM(), 1, null);
                    androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(-1706202235, true, new p(this.$dismissButton, this.$confirmButton) {
                        final p $confirmButton;
                        final q $content;
                        final p $dismissButton;

                        {
                            this.$content = q0;
                            this.$dismissButton = p0;
                            this.$confirmButton = p1;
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
                            q q0 = this.$content;
                            p p0 = this.$dismissButton;
                            p p1 = this.$confirmButton;
                            t t0 = w.Companion;
                            d d0 = androidx.compose.ui.g.Companion;
                            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getSpaceBetween(), d0.getStart(), o0, 6);
                            int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                            s s0 = (s)o0;
                            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
                            w w0 = n.materializeModifier(s0, t0);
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
                            p p2 = z.e(f1, s0, n00, s0, f0);
                            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
                                z.w(v1, s0, v1, p2);
                            }
                            Updater.set-impl(s0, w0, f1.getSetModifier());
                            H h0 = H.INSTANCE;
                            w w1 = h0.weight(t0, 1.0f, false);
                            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                            int v2 = k.getCurrentCompositeKeyHash(s0, 0);
                            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
                            w w2 = n.materializeModifier(s0, w1);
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
                            p p3 = z.e(f1, s0, n01, s0, f2);
                            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                                z.w(v2, s0, v2, p3);
                            }
                            q0.invoke(h0, s0, e.g(f1, s0, w2, 6));
                            s0.endNode();
                            w w3 = PaddingKt.padding(h0.align(t0, d0.getEnd()), DatePickerDialog_androidKt.access$getDialogButtonsPadding$p());
                            n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
                            androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
                            w w4 = n.materializeModifier(s0, w3);
                            a a2 = f1.getConstructor();
                            if(s0.getApplier() == null) {
                                k.invalidApplier();
                            }
                            s0.startReusableNode();
                            if(s0.getInserting()) {
                                s0.createNode(a2);
                            }
                            else {
                                s0.useNode();
                            }
                            p p4 = z.e(f1, s0, n02, s0, f3);
                            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                                z.w(v3, s0, v3, p4);
                            }
                            Updater.set-impl(s0, w4, f1.getSetModifier());
                            ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(I.getValue(h.INSTANCE.getActionLabelTextColor(), s0, 6), a3.getValue(h.INSTANCE.getActionLabelTextFont(), s0, 6), b.rememberComposableLambda(0x264973CA, true, new p(p1) {
                                final p $confirmButton;
                                final p $dismissButton;

                                {
                                    this.$dismissButton = p0;
                                    this.$confirmButton = p1;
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
                                    AlertDialogKt.AlertDialogFlowRow-ixp7dh8(DatePickerDialog_androidKt.access$getDialogButtonsMainAxisSpacing$p(), DatePickerDialog_androidKt.access$getDialogButtonsCrossAxisSpacing$p(), b.rememberComposableLambda(0x4A02F473, true, new p(this.$confirmButton) {
                                        final p $confirmButton;
                                        final p $dismissButton;

                                        {
                                            this.$dismissButton = p0;
                                            this.$confirmButton = p1;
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
                                            p p0 = this.$dismissButton;
                                            ((s)o0).startReplaceGroup(0xD189FF69);
                                            if(p0 != null) {
                                                p0.invoke(((s)o0), 0);
                                            }
                                            ((s)o0).endReplaceGroup();
                                            this.$confirmButton.invoke(((s)o0), 0);
                                        }
                                    }, o0, 54), o0, 438);
                                }
                            }, s0, 54), s0, 0x180);
                            boolean z = !j0.B(s0);
                        }
                    }, o0, 54);
                    SurfaceKt.Surface-T9BRK9s(w0, this.$shape, this.$colors.getContainerColor-0d7_KjU(), 0L, this.$tonalElevation, 0.0f, null, a0, o0, 0xC00006, 104);
                }
            }, ((s)o1), 54), ((s)o1), v3 & 14 | 0xC00 | v3 >> 15 & 0x380, 0);
            w1 = w2;
            p2 = p3;
            w11 = w12;
            f1 = f2;
            datePickerColors1 = datePickerColors2;
            i1 = i2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            p2 = p1;
            w11 = w10;
            f1 = f;
            datePickerColors1 = datePickerColors0;
            i1 = i0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, p0, w1, p2, w11, f1, datePickerColors1, i1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final DatePickerColors $colors;
                final p $confirmButton;
                final q $content;
                final p $dismissButton;
                final w $modifier;
                final a $onDismissRequest;
                final i $properties;
                final w1 $shape;
                final float $tonalElevation;

                {
                    this.$onDismissRequest = a0;
                    this.$confirmButton = p0;
                    this.$modifier = w0;
                    this.$dismissButton = p1;
                    this.$shape = w10;
                    this.$tonalElevation = f;
                    this.$colors = datePickerColors0;
                    this.$properties = i0;
                    this.$content = q0;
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
                    DatePickerDialog_androidKt.DatePickerDialog-GmEhDVc(this.$onDismissRequest, this.$confirmButton, this.$modifier, this.$dismissButton, this.$shape, this.$tonalElevation, this.$colors, this.$properties, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final float access$getDialogButtonsCrossAxisSpacing$p() {
        return DatePickerDialog_androidKt.c;
    }

    public static final float access$getDialogButtonsMainAxisSpacing$p() {
        return DatePickerDialog_androidKt.b;
    }

    public static final O0 access$getDialogButtonsPadding$p() {
        return DatePickerDialog_androidKt.a;
    }
}


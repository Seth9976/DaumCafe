package androidx.compose.material3;

import U7.a;
import U7.p;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.w;
import androidx.compose.ui.window.i;
import kotlin.L;

public abstract class AndroidAlertDialog_androidKt {
    public static final void AlertDialog-Oix01E0(a a0, p p0, w w0, p p1, p p2, p p3, p p4, w1 w10, long v, long v1, long v2, long v3, float f, i i0, o o0, int v4, int v5, int v6) {
        long v13;
        i i1;
        float f1;
        long v12;
        long v11;
        long v10;
        w1 w11;
        p p8;
        p p7;
        p p6;
        p p5;
        w w1;
        float f2;
        p p12;
        w w2;
        i i2;
        int v19;
        int v18;
        long v17;
        long v16;
        long v15;
        long v14;
        w1 w12;
        p p11;
        p p10;
        p p9;
        long v23;
        long v22;
        long v21;
        long v20;
        w w4;
        int v7;
        o o1 = ((s)o0).startRestartGroup(0x83F12AD0);
        if((v6 & 1) == 0) {
            v7 = (v4 & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v4 : v4;
        }
        else {
            v7 = v4 | 6;
        }
        if((v6 & 2) != 0) {
            v7 |= 0x30;
        }
        else if((v4 & 0x30) == 0) {
            v7 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v6 & 4) != 0) {
            v7 |= 0x180;
        }
        else if((v4 & 0x180) == 0) {
            v7 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        int v8 = 0x400;
        if((v6 & 8) != 0) {
            v7 |= 0xC00;
        }
        else if((v4 & 0xC00) == 0) {
            v7 |= (((s)o1).changedInstance(p1) ? 0x800 : 0x400);
        }
        if((v6 & 16) != 0) {
            v7 |= 0x6000;
        }
        else if((v4 & 0x6000) == 0) {
            v7 |= (((s)o1).changedInstance(p2) ? 0x4000 : 0x2000);
        }
        if((v6 & 0x20) != 0) {
            v7 |= 0x30000;
        }
        else if((v4 & 0x30000) == 0) {
            v7 |= (((s)o1).changedInstance(p3) ? 0x20000 : 0x10000);
        }
        if((v6 & 0x40) != 0) {
            v7 |= 0x180000;
        }
        else if((v4 & 0x180000) == 0) {
            v7 |= (((s)o1).changedInstance(p4) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v4) == 0) {
            v7 |= ((v6 & 0x80) != 0 || !((s)o1).changed(w10) ? 0x400000 : 0x800000);
        }
        if((0x6000000 & v4) == 0) {
            v7 |= ((v6 & 0x100) != 0 || !((s)o1).changed(v) ? 0x2000000 : 0x4000000);
        }
        if((0x30000000 & v4) == 0) {
            v7 |= ((v6 & 0x200) != 0 || !((s)o1).changed(v1) ? 0x10000000 : 0x20000000);
        }
        int v9 = (v5 & 6) == 0 ? v5 | ((v6 & 0x400) != 0 || !((s)o1).changed(v2) ? 2 : 4) : v5;
        if((v5 & 0x30) == 0) {
            v9 |= ((v6 & 0x800) != 0 || !((s)o1).changed(v3) ? 16 : 0x20);
        }
        if((v6 & 0x1000) != 0) {
            v9 |= 0x180;
        }
        else if((v5 & 0x180) == 0) {
            v9 |= (((s)o1).changed(f) ? 0x100 : 0x80);
        }
        if((v6 & 0x2000) != 0) {
            v9 |= 0xC00;
        }
        else if((v5 & 0xC00) == 0) {
            if(((s)o1).changed(i0)) {
                v8 = 0x800;
            }
            v9 |= v8;
        }
        if((306783379 & v7) != 306783378 || (v9 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v4 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v6 & 4) == 0 ? w0 : w.Companion;
                p11 = null;
                p9 = (v6 & 8) == 0 ? p1 : null;
                p p13 = (v6 & 16) == 0 ? p2 : null;
                p10 = (v6 & 0x20) == 0 ? p3 : null;
                if((v6 & 0x40) == 0) {
                    p11 = p4;
                }
                if((v6 & 0x80) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = androidx.compose.material3.a.INSTANCE.getShape(((s)o1), 6);
                    v7 &= 0xFE3FFFFF;
                }
                if((v6 & 0x100) == 0) {
                    w4 = w3;
                    v20 = v;
                }
                else {
                    w4 = w3;
                    v20 = androidx.compose.material3.a.INSTANCE.getContainerColor(((s)o1), 6);
                    v7 &= 0xF1FFFFFF;
                }
                if((v6 & 0x200) == 0) {
                    v21 = v1;
                }
                else {
                    v21 = androidx.compose.material3.a.INSTANCE.getIconContentColor(((s)o1), 6);
                    v7 &= 0x8FFFFFFF;
                }
                if((v6 & 0x400) == 0) {
                    v22 = v2;
                }
                else {
                    v22 = androidx.compose.material3.a.INSTANCE.getTitleContentColor(((s)o1), 6);
                    v9 &= -15;
                }
                if((v6 & 0x800) == 0) {
                    v23 = v3;
                }
                else {
                    v23 = androidx.compose.material3.a.INSTANCE.getTextContentColor(((s)o1), 6);
                    v9 &= 0xFFFFFF8F;
                }
                float f3 = (v6 & 0x1000) == 0 ? f : androidx.compose.material3.a.INSTANCE.getTonalElevation-D9Ej5fM();
                if((v6 & 0x2000) == 0) {
                    v18 = v9;
                    v19 = v7;
                    i2 = i0;
                    v15 = v21;
                    v16 = v22;
                    v17 = v23;
                    p12 = p13;
                    w2 = w4;
                    f2 = f3;
                    v14 = v20;
                }
                else {
                    v18 = v9;
                    v19 = v7;
                    f2 = f3;
                    i2 = new i(false, false, false, 7, null);
                    v14 = v20;
                    v15 = v21;
                    v16 = v22;
                    v17 = v23;
                    p12 = p13;
                    w2 = w4;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v6 & 0x80) != 0) {
                    v7 &= 0xFE3FFFFF;
                }
                if((v6 & 0x100) != 0) {
                    v7 &= 0xF1FFFFFF;
                }
                if((v6 & 0x200) != 0) {
                    v7 &= 0x8FFFFFFF;
                }
                if((v6 & 0x400) != 0) {
                    v9 &= -15;
                }
                if((v6 & 0x800) != 0) {
                    v9 &= 0xFFFFFF8F;
                }
                p9 = p1;
                p10 = p3;
                p11 = p4;
                w12 = w10;
                v14 = v;
                v15 = v1;
                v16 = v2;
                v17 = v3;
                v18 = v9;
                v19 = v7;
                i2 = i0;
                w2 = w0;
                p12 = p2;
                f2 = f;
            }
            ((s)o1).endDefaults();
            AlertDialogKt.AlertDialogImpl-wrnwzgE(a0, p0, w2, p9, p12, p10, p11, w12, v14, v15, v16, v17, f2, i2, ((s)o1), v19 & 0x7FFFFFFE, v18 & 0x1FFE);
            f1 = f2;
            p8 = p11;
            v11 = v16;
            v12 = v17;
            i1 = i2;
            v13 = v14;
            p5 = p9;
            w1 = w2;
            p6 = p12;
            p7 = p10;
            w11 = w12;
            v10 = v15;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            p5 = p1;
            p6 = p2;
            p7 = p3;
            p8 = p4;
            w11 = w10;
            v10 = v1;
            v11 = v2;
            v12 = v3;
            f1 = f;
            i1 = i0;
            v13 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, p0, w1, p5, p6, p7, p8, w11, v13, v10, v11, v12, f1, i1, v4, v5, v6) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final p $confirmButton;
                final long $containerColor;
                final p $dismissButton;
                final p $icon;
                final long $iconContentColor;
                final w $modifier;
                final a $onDismissRequest;
                final i $properties;
                final w1 $shape;
                final p $text;
                final long $textContentColor;
                final p $title;
                final long $titleContentColor;
                final float $tonalElevation;

                {
                    this.$onDismissRequest = a0;
                    this.$confirmButton = p0;
                    this.$modifier = w0;
                    this.$dismissButton = p1;
                    this.$icon = p2;
                    this.$title = p3;
                    this.$text = p4;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$iconContentColor = v1;
                    this.$titleContentColor = v2;
                    this.$textContentColor = v3;
                    this.$tonalElevation = f;
                    this.$properties = i0;
                    this.$$changed = v4;
                    this.$$changed1 = v5;
                    this.$$default = v6;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(this.$onDismissRequest, this.$confirmButton, this.$modifier, this.$dismissButton, this.$icon, this.$title, this.$text, this.$shape, this.$containerColor, this.$iconContentColor, this.$titleContentColor, this.$textContentColor, this.$tonalElevation, this.$properties, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }
}


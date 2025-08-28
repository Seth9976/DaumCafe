package androidx.compose.material3;

import G.U;
import G.Z;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.layout.t1;
import androidx.compose.foundation.layout.v1;
import androidx.compose.material3.internal.P;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.w;
import kotlin.L;

public final class BottomSheetDefaults {
    public static final int $stable;
    public static final BottomSheetDefaults INSTANCE;
    public static final float a;
    public static final float b;
    public static final float c;

    static {
        BottomSheetDefaults.INSTANCE = new BottomSheetDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
        BottomSheetDefaults.a = Z.INSTANCE.getDockedModalContainerElevation-D9Ej5fM();
        BottomSheetDefaults.b = 56.0f;
        BottomSheetDefaults.c = 640.0f;
    }

    public final void DragHandle-lgZ2HuY(w w0, float f, float f1, w1 w10, long v, o o0, int v1, int v2) {
        w1 w12;
        float f4;
        w w1;
        long v7;
        w w2;
        int v6;
        long v5;
        int v4;
        w1 w11;
        float f3;
        float f2;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0xAEAEC815);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
            f2 = f;
        }
        else if((v1 & 0x30) == 0) {
            f2 = f;
            v3 |= (((s)o1).changed(f2) ? 0x20 : 16);
        }
        else {
            f2 = f;
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            f3 = f1;
        }
        else if((v1 & 0x180) == 0) {
            f3 = f1;
            v3 |= (((s)o1).changed(f3) ? 0x100 : 0x80);
        }
        else {
            f3 = f1;
        }
        if((v1 & 0xC00) == 0) {
            if((v2 & 8) == 0) {
                w11 = w10;
                v4 = ((s)o1).changed(w11) ? 0x800 : 0x400;
            }
            else {
                w11 = w10;
                v4 = 0x400;
            }
            v3 |= v4;
        }
        else {
            w11 = w10;
        }
        if((v1 & 0x6000) == 0) {
            if((v2 & 16) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x4000 : 0x2000;
            }
            else {
                v5 = v;
                v6 = 0x2000;
            }
            v3 |= v6;
        }
        else {
            v5 = v;
        }
        if((v3 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 2) != 0) {
                    f2 = Z.INSTANCE.getDockedDragHandleWidth-D9Ej5fM();
                }
                if((v2 & 4) != 0) {
                    f3 = Z.INSTANCE.getDockedDragHandleHeight-D9Ej5fM();
                }
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFFE3FF;
                    w11 = W0.INSTANCE.getShapes(((s)o1), 6).getExtraLarge();
                }
                if((v2 & 16) != 0) {
                    v5 = I.getValue(Z.INSTANCE.getDockedDragHandleColor(), ((s)o1), 6);
                    v3 &= 0xFFFF1FFF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFFE3FF;
                }
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                }
                w2 = w0;
            }
            ((s)o1).endDefaults();
            String s = P.getString-2EP1pXo(G1.m3c_bottom_sheet_drag_handle_description, ((s)o1), 0);
            w w3 = PaddingKt.padding-VpY3zN4$default(w2, 0.0f, SheetDefaultsKt.access$getDragHandleVerticalPadding$p(), 1, null);
            boolean z = ((s)o1).changed(s);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new l() {
                    final String $dragHandleDescription;

                    {
                        this.$dragHandleDescription = s;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        SemanticsPropertiesKt.setContentDescription(w0, this.$dragHandleDescription);
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            SurfaceKt.Surface-T9BRK9s(q.semantics$default(w3, false, ((l)object0), 1, null), w11, v5, 0L, 0.0f, 0.0f, null, b.rememberComposableLambda(0xC2095FB0, true, new p(f3) {
                final float $height;
                final float $width;

                {
                    this.$width = f;
                    this.$height = f1;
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
                    BoxKt.Box(SizeKt.size-VpY3zN4(w.Companion, this.$width, this.$height), o0, 0);
                }
            }, ((s)o1), 54), ((s)o1), v3 >> 6 & 0x70 | 0xC00000 | v3 >> 6 & 0x380, 120);
            w12 = w11;
            w1 = w2;
            v7 = v5;
            f4 = f2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v7 = v5;
            w1 = w0;
            f4 = f2;
            w12 = w11;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, f4, f3, w12, v7, v1, v2) {
                final int $$changed;
                final int $$default;
                final long $color;
                final float $height;
                final w $modifier;
                final w1 $shape;
                final BottomSheetDefaults $tmp1_rcvr;
                final float $width;

                {
                    this.$tmp1_rcvr = bottomSheetDefaults0;
                    this.$modifier = w0;
                    this.$width = f;
                    this.$height = f1;
                    this.$shape = w10;
                    this.$color = v;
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
                    this.$tmp1_rcvr.DragHandle-lgZ2HuY(this.$modifier, this.$width, this.$height, this.$shape, this.$color, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public final long getContainerColor(o o0, int v) {
        return I.getValue(Z.INSTANCE.getDockedContainerColor(), o0, 6);
    }

    public final float getElevation-D9Ej5fM() {
        return BottomSheetDefaults.a;
    }

    public final w1 getExpandedShape(o o0, int v) {
        return f2.getValue(Z.INSTANCE.getDockedContainerShape(), o0, 6);
    }

    public final w1 getHiddenShape(o o0, int v) {
        return f2.getValue(Z.INSTANCE.getDockedMinimizedContainerShape(), o0, 6);
    }

    public final long getScrimColor(o o0, int v) {
        return b0.copy-wmQWz5c$default(I.getValue(U.INSTANCE.getContainerColor(), o0, 6), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public final float getSheetMaxWidth-D9Ej5fM() {
        return BottomSheetDefaults.c;
    }

    public final float getSheetPeekHeight-D9Ej5fM() {
        return BottomSheetDefaults.b;
    }

    public final p1 getWindowInsets(o o0, int v) {
        return t1.only-bOOhFvg(androidx.compose.foundation.layout.w1.getSafeDrawing(p1.Companion, o0, 6), v1.Companion.getBottom-JoeWqyM());
    }
}


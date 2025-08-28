package androidx.compose.foundation.text;

import U7.l;
import U7.p;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt;
import androidx.compose.foundation.text.selection.SelectionHandleAnchor;
import androidx.compose.foundation.text.selection.k;
import androidx.compose.foundation.text.selection.x;
import androidx.compose.foundation.text.selection.y;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.q;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class AndroidCursorHandle_androidKt {
    public static final float a;
    public static final float b;

    static {
        AndroidCursorHandle_androidKt.a = 25.0f;
        AndroidCursorHandle_androidKt.b = 20.710678f;
    }

    public static final void CursorHandle-USBMPiE(k k0, w w0, long v, o o0, int v1, int v2) {
        int v3;
        o o1 = ((s)o0).startRestartGroup(1776202187);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((v1 & 8) == 0 ? ((s)o1).changed(k0) : ((s)o1).changedInstance(k0)) ? 4 : 2) | v1 : v1;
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
        if((v1 & 0x180) == 0) {
            v3 |= ((v2 & 4) != 0 || !((s)o1).changed(v) ? 0x80 : 0x100);
        }
        if((v3 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
            }
            else if((v2 & 4) != 0) {
                v = q.Companion.getUnspecified-MYxV2XQ();
                v3 &= -897;
            }
            ((s)o1).endDefaults();
            boolean z = (v3 & 14) == 4 || (v3 & 8) != 0 && ((s)o1).changedInstance(k0);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new l(k0) {
                    final k $offsetProvider;

                    {
                        this.$offsetProvider = k0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        SemanticsPropertyKey semanticsPropertyKey0 = y.getSelectionHandleInfoKey();
                        long v = this.$offsetProvider.provide-F1C5BW0();
                        ((androidx.compose.ui.semantics.o)w0).set(semanticsPropertyKey0, new x(Handle.Cursor, v, SelectionHandleAnchor.Middle, true, null));
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            a a0 = b.rememberComposableLambda(0x9D712E02, true, new p(v, androidx.compose.ui.semantics.q.semantics$default(w0, false, ((l)object0), 1, null)) {
                final w $finalModifier;
                final long $minTouchTargetSize;

                {
                    this.$minTouchTargetSize = v;
                    this.$finalModifier = w0;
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
                    if(Long.compare(this.$minTouchTargetSize, 0x7FC000007FC00000L) != 0) {
                        ((s)o0).startReplaceGroup(1828881000);
                        w w0 = SizeKt.requiredSizeIn-qDBjuR0$default(this.$finalModifier, q.getWidth-D9Ej5fM(this.$minTouchTargetSize), q.getHeight-D9Ej5fM(this.$minTouchTargetSize), 0.0f, 0.0f, 12, null);
                        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopCenter(), false);
                        int v1 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o0), 0);
                        F f0 = ((s)o0).getCurrentCompositionLocalMap();
                        w w1 = n.materializeModifier(((s)o0), w0);
                        f f1 = androidx.compose.ui.node.g.Companion;
                        U7.a a0 = f1.getConstructor();
                        if(((s)o0).getApplier() == null) {
                            androidx.compose.runtime.k.invalidApplier();
                        }
                        ((s)o0).startReusableNode();
                        if(((s)o0).getInserting()) {
                            ((s)o0).createNode(a0);
                        }
                        else {
                            ((s)o0).useNode();
                        }
                        o o1 = Updater.constructor-impl(((s)o0));
                        p p0 = z.e(f1, o1, n00, o1, f0);
                        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                            z.w(v1, ((s)o1), v1, p0);
                        }
                        Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                        AndroidCursorHandle_androidKt.access$DefaultCursorHandle(null, ((s)o0), 0, 1);
                        ((s)o0).endNode();
                        ((s)o0).endReplaceGroup();
                        return;
                    }
                    ((s)o0).startReplaceGroup(0x6D07A484);
                    AndroidCursorHandle_androidKt.access$DefaultCursorHandle(this.$finalModifier, ((s)o0), 0, 0);
                    ((s)o0).endReplaceGroup();
                }
            }, ((s)o1), 54);
            AndroidSelectionHandles_androidKt.HandlePopup(k0, g.Companion.getTopCenter(), a0, ((s)o1), v3 & 14 | 0x1B0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(k0, w0, v, v1, v2) {
                final int $$changed;
                final int $$default;
                final long $minTouchTargetSize;
                final w $modifier;
                final k $offsetProvider;

                {
                    this.$offsetProvider = k0;
                    this.$modifier = w0;
                    this.$minTouchTargetSize = v;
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
                    AndroidCursorHandle_androidKt.CursorHandle-USBMPiE(this.$offsetProvider, this.$modifier, this.$minTouchTargetSize, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void access$DefaultCursorHandle(w w0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(694251107);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v2 & 3) != 2 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            i1.Spacer(n.composed$default(SizeKt.size-VpY3zN4(w0, AndroidCursorHandle_androidKt.b, AndroidCursorHandle_androidKt.a), null, AndroidCursorHandle_androidKt.drawCursorHandle.1.INSTANCE, 1, null), o1, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new AndroidCursorHandle_androidKt.DefaultCursorHandle.1(w0, v, v1));
        }
    }

    public static final float getCursorHandleHeight() {
        return AndroidCursorHandle_androidKt.a;
    }

    public static final float getCursorHandleWidth() {
        return AndroidCursorHandle_androidKt.b;
    }
}


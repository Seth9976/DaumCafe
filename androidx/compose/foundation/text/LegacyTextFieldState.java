package androidx.compose.foundation.text;

import U7.l;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.b1;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.graphics.Q0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.q;
import androidx.compose.ui.platform.r1;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.input.h0;
import androidx.compose.ui.text.input.k;
import androidx.compose.ui.text.input.t;
import androidx.compose.ui.text.k0;
import g0.e;
import g0.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class LegacyTextFieldState {
    public static final int $stable = 8;
    public N a;
    public final b1 b;
    public final r1 c;
    public final k d;
    public h0 e;
    public final D0 f;
    public final D0 g;
    public androidx.compose.ui.layout.N h;
    public final D0 i;
    public i j;
    public final D0 k;
    public final D0 l;
    public final D0 m;
    public final D0 n;
    public final D0 o;
    public boolean p;
    public final D0 q;
    public final y r;
    public l s;
    public final l t;
    public final l u;
    public final Q0 v;
    public long w;
    public final D0 x;
    public final D0 y;

    public LegacyTextFieldState(N n0, b1 b10, r1 r10) {
        super();
        this.a = n0;
        this.b = b10;
        this.c = r10;
        this.d = new k();
        this.f = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.g = S1.mutableStateOf$default(j.box-impl(0.0f), null, 2, null);
        this.i = S1.mutableStateOf$default(null, null, 2, null);
        this.k = S1.mutableStateOf$default(HandleState.None, null, 2, null);
        this.l = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.m = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.n = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.o = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.p = true;
        this.q = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        this.r = new y(r10);
        this.s = androidx.compose.foundation.text.LegacyTextFieldState.onValueChangeOriginal.1.INSTANCE;
        this.t = new l() {
            {
                LegacyTextFieldState.this = legacyTextFieldState0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Y)object0));
                return L.INSTANCE;
            }

            public final void invoke(Y y0) {
                String s = y0.getText();
                i i0 = LegacyTextFieldState.this.getUntransformedText();
                if(!A.areEqual(s, (i0 == null ? null : i0.getText()))) {
                    LegacyTextFieldState.this.setHandleState(HandleState.None);
                }
                long v = androidx.compose.ui.text.h0.Companion.getZero-d9O1mEE();
                LegacyTextFieldState.this.setSelectionPreviewHighlightRange-5zc-tL8(v);
                long v1 = androidx.compose.ui.text.h0.Companion.getZero-d9O1mEE();
                LegacyTextFieldState.this.setDeletionPreviewHighlightRange-5zc-tL8(v1);
                LegacyTextFieldState.access$getOnValueChangeOriginal$p(LegacyTextFieldState.this).invoke(y0);
                ((RecomposeScopeImpl)LegacyTextFieldState.this.getRecomposeScope()).invalidate();
            }
        };
        this.u = new l() {
            {
                LegacyTextFieldState.this = legacyTextFieldState0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-KlQnJC8(((t)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-KlQnJC8(int v) {
                LegacyTextFieldState.access$getKeyboardActionRunner$p(LegacyTextFieldState.this).runAction-KlQnJC8(v);
            }
        };
        this.v = q.Paint();
        this.w = b0.Companion.getUnspecified-0d7_KjU();
        this.x = S1.mutableStateOf$default(androidx.compose.ui.text.h0.box-impl(androidx.compose.ui.text.h0.Companion.getZero-d9O1mEE()), null, 2, null);
        this.y = S1.mutableStateOf$default(androidx.compose.ui.text.h0.box-impl(androidx.compose.ui.text.h0.Companion.getZero-d9O1mEE()), null, 2, null);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/input/Y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/text/input/Y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.text.LegacyTextFieldState.onValueChangeOriginal.1 extends Lambda implements l {
            public static final androidx.compose.foundation.text.LegacyTextFieldState.onValueChangeOriginal.1 INSTANCE;

            static {
                androidx.compose.foundation.text.LegacyTextFieldState.onValueChangeOriginal.1.INSTANCE = new androidx.compose.foundation.text.LegacyTextFieldState.onValueChangeOriginal.1();
            }

            public androidx.compose.foundation.text.LegacyTextFieldState.onValueChangeOriginal.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Y)object0));
                return L.INSTANCE;
            }

            public final void invoke(Y y0) {
            }
        }

    }

    public static final y access$getKeyboardActionRunner$p(LegacyTextFieldState legacyTextFieldState0) {
        return legacyTextFieldState0.r;
    }

    public static final l access$getOnValueChangeOriginal$p(LegacyTextFieldState legacyTextFieldState0) {
        return legacyTextFieldState0.s;
    }

    public final long getDeletionPreviewHighlightRange-d9O1mEE() {
        return ((androidx.compose.ui.text.h0)this.y.getValue()).unbox-impl();
    }

    public final HandleState getHandleState() {
        return (HandleState)this.k.getValue();
    }

    public final boolean getHasFocus() {
        return ((Boolean)this.f.getValue()).booleanValue();
    }

    public final Q0 getHighlightPaint() {
        return this.v;
    }

    public final h0 getInputSession() {
        return this.e;
    }

    public final r1 getKeyboardController() {
        return this.c;
    }

    public final androidx.compose.ui.layout.N getLayoutCoordinates() {
        androidx.compose.ui.layout.N n0 = this.h;
        return n0 != null && n0.isAttached() ? n0 : null;
    }

    public final d0 getLayoutResult() {
        return (d0)this.i.getValue();
    }

    public final float getMinHeightForSingleLineField-D9Ej5fM() {
        return ((j)this.g.getValue()).unbox-impl();
    }

    public final l getOnImeActionPerformed() {
        return this.u;
    }

    public final l getOnValueChange() {
        return this.t;
    }

    public final k getProcessor() {
        return this.d;
    }

    public final b1 getRecomposeScope() {
        return this.b;
    }

    public final long getSelectionBackgroundColor-0d7_KjU() {
        return this.w;
    }

    public final long getSelectionPreviewHighlightRange-d9O1mEE() {
        return ((androidx.compose.ui.text.h0)this.x.getValue()).unbox-impl();
    }

    public final boolean getShowCursorHandle() {
        return ((Boolean)this.o.getValue()).booleanValue();
    }

    public final boolean getShowFloatingToolbar() {
        return ((Boolean)this.l.getValue()).booleanValue();
    }

    public final boolean getShowSelectionHandleEnd() {
        return ((Boolean)this.n.getValue()).booleanValue();
    }

    public final boolean getShowSelectionHandleStart() {
        return ((Boolean)this.m.getValue()).booleanValue();
    }

    public final N getTextDelegate() {
        return this.a;
    }

    public final i getUntransformedText() {
        return this.j;
    }

    // 去混淆评级： 低(20)
    public final boolean hasHighlight() {
        return !androidx.compose.ui.text.h0.getCollapsed-impl(this.getSelectionPreviewHighlightRange-d9O1mEE()) || !androidx.compose.ui.text.h0.getCollapsed-impl(this.getDeletionPreviewHighlightRange-d9O1mEE());
    }

    public final boolean isInTouchMode() {
        return ((Boolean)this.q.getValue()).booleanValue();
    }

    public final boolean isLayoutResultStale() {
        return this.p;
    }

    public final void setDeletionPreviewHighlightRange-5zc-tL8(long v) {
        androidx.compose.ui.text.h0 h00 = androidx.compose.ui.text.h0.box-impl(v);
        this.y.setValue(h00);
    }

    public final void setHandleState(HandleState handleState0) {
        this.k.setValue(handleState0);
    }

    public final void setHasFocus(boolean z) {
        this.f.setValue(Boolean.valueOf(z));
    }

    public final void setInTouchMode(boolean z) {
        this.q.setValue(Boolean.valueOf(z));
    }

    public final void setInputSession(h0 h00) {
        this.e = h00;
    }

    public final void setLayoutCoordinates(androidx.compose.ui.layout.N n0) {
        this.h = n0;
    }

    public final void setLayoutResult(d0 d00) {
        this.i.setValue(d00);
        this.p = false;
    }

    public final void setMinHeightForSingleLineField-0680j_4(float f) {
        j j0 = j.box-impl(f);
        this.g.setValue(j0);
    }

    public final void setSelectionBackgroundColor-8_81llA(long v) {
        this.w = v;
    }

    public final void setSelectionPreviewHighlightRange-5zc-tL8(long v) {
        androidx.compose.ui.text.h0 h00 = androidx.compose.ui.text.h0.box-impl(v);
        this.x.setValue(h00);
    }

    public final void setShowCursorHandle(boolean z) {
        this.o.setValue(Boolean.valueOf(z));
    }

    public final void setShowFloatingToolbar(boolean z) {
        this.l.setValue(Boolean.valueOf(z));
    }

    public final void setShowSelectionHandleEnd(boolean z) {
        this.n.setValue(Boolean.valueOf(z));
    }

    public final void setShowSelectionHandleStart(boolean z) {
        this.m.setValue(Boolean.valueOf(z));
    }

    public final void setTextDelegate(N n0) {
        this.a = n0;
    }

    public final void setUntransformedText(i i0) {
        this.j = i0;
    }

    public final void update-fnh65Uc(i i0, i i1, k0 k00, boolean z, e e0, s s0, l l0, B b0, m m0, long v) {
        this.s = l0;
        this.w = v;
        this.r.setKeyboardActions(b0);
        this.r.setFocusManager(m0);
        this.j = i0;
        N n0 = O.updateTextDelegate-rm0N8CA$default(this.a, i1, k00, e0, s0, z, 0, 0, 0, kotlin.collections.h0.emptyList(), 0x1C0, null);
        if(this.a != n0) {
            this.p = true;
        }
        this.a = n0;
    }
}


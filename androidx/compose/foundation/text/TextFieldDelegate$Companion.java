package androidx.compose.foundation.text;

import O.i;
import O.j;
import O.l;
import O.m;
import androidx.compose.foundation.text.selection.G;
import androidx.compose.ui.graphics.I0;
import androidx.compose.ui.graphics.Q0;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.o;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.e;
import androidx.compose.ui.text.f0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.M;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.input.i0;
import androidx.compose.ui.text.input.k;
import androidx.compose.ui.text.input.v;
import androidx.compose.ui.text.style.z;
import androidx.compose.ui.unit.LayoutDirection;
import g0.A;
import java.util.List;
import kotlin.L;
import kotlin.Triple;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.s;

public final class TextFieldDelegate.Companion {
    public TextFieldDelegate.Companion(s s0) {
        super();
    }

    public static void a(T t0, long v, M m0, a0 a00, Q0 q00) {
        int v1 = m0.originalToTransformed(h0.getMin-impl(v));
        int v2 = m0.originalToTransformed(h0.getMax-impl(v));
        if(v1 != v2) {
            t0.drawPath(a00.getPathForRange(v1, v2), q00);
        }
    }

    public final i0 applyCompositionDecoration-72CqOWE(long v, i0 i00) {
        int v1 = i00.getOffsetMapping().originalToTransformed(h0.getStart-impl(v));
        int v2 = i00.getOffsetMapping().originalToTransformed(h0.getEnd-impl(v));
        e e0 = new e(i00.getText());
        e0.addStyle(new S(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, z.Companion.getUnderline(), null, null, null, 0xEFFF, null), Math.min(v1, v2), Math.max(v1, v2));
        return new i0(e0.toAnnotatedString(), i00.getOffsetMapping());
    }

    public final void draw-Q1vqE60$foundation_release(T t0, Y y0, long v, long v1, M m0, a0 a00, Q0 q00, long v2) {
        if(!h0.getCollapsed-impl(v)) {
            ((o)q00).setColor-8_81llA(v2);
            TextFieldDelegate.Companion.a(t0, v, m0, a00, ((o)q00));
        }
        else if(!h0.getCollapsed-impl(v1)) {
            b0 b00 = b0.box-impl(a00.getLayoutInput().getStyle().getColor-0d7_KjU());
            if(b00.unbox-impl() == 16L) {
                b00 = null;
            }
            long v3 = b00 == null ? b0.Companion.getBlack-0d7_KjU() : b00.unbox-impl();
            ((o)q00).setColor-8_81llA(b0.copy-wmQWz5c$default(v3, b0.getAlpha-impl(v3) * 0.2f, 0.0f, 0.0f, 0.0f, 14, null));
            TextFieldDelegate.Companion.a(t0, v1, m0, a00, ((o)q00));
        }
        else if(!h0.getCollapsed-impl(y0.getSelection-d9O1mEE())) {
            ((o)q00).setColor-8_81llA(v2);
            TextFieldDelegate.Companion.a(t0, y0.getSelection-d9O1mEE(), m0, a00, ((o)q00));
        }
        f0.INSTANCE.paint(t0, a00);
    }

    public final Triple layout-_EkL_-Y$foundation_release(N n0, long v, LayoutDirection layoutDirection0, a0 a00) {
        a0 a01 = n0.layout-NN6Ew-U(v, layoutDirection0, a00);
        return new Triple(A.getWidth-impl(a01.getSize-YbymL2g()), A.getHeight-impl(a01.getSize-YbymL2g()), a01);
    }

    public static Triple layout-_EkL_-Y$foundation_release$default(TextFieldDelegate.Companion textFieldDelegate$Companion0, N n0, long v, LayoutDirection layoutDirection0, a0 a00, int v1, Object object0) {
        if((v1 & 8) != 0) {
            a00 = null;
        }
        return textFieldDelegate$Companion0.layout-_EkL_-Y$foundation_release(n0, v, layoutDirection0, a00);
    }

    public final void notifyFocusedRect$foundation_release(Y y0, N n0, a0 a00, androidx.compose.ui.layout.N n1, androidx.compose.ui.text.input.h0 h00, boolean z, M m0) {
        l l0;
        if(!z) {
            return;
        }
        int v = m0.originalToTransformed(h0.getMax-impl(y0.getSelection-d9O1mEE()));
        if(v < a00.getLayoutInput().getText().length()) {
            l0 = a00.getBoundingBox(v);
        }
        else {
            l0 = v == 0 ? new l(0.0f, 0.0f, 1.0f, ((float)A.getHeight-impl(androidx.compose.foundation.text.S.computeSizeForDefaultText$default(n0.getStyle(), n0.getDensity(), n0.getFontFamilyResolver(), null, 0, 24, null)))) : a00.getBoundingBox(v - 1);
        }
        long v1 = n1.localToRoot-MK-Hz9U(j.Offset(l0.getLeft(), l0.getTop()));
        h00.notifyFocusedRect(m.Rect-tz77jQw(j.Offset(i.getX-impl(v1), i.getY-impl(v1)), O.s.Size(l0.getWidth(), l0.getHeight())));
    }

    public final void onBlur$foundation_release(androidx.compose.ui.text.input.h0 h00, k k0, U7.l l0) {
        l0.invoke(Y.copy-3r_uNRQ$default(k0.toTextFieldValue(), null, 0L, null, 3, null));
        h00.dispose();
    }

    public final void onEditCommand$foundation_release(List list0, k k0, U7.l l0, androidx.compose.ui.text.input.h0 h00) {
        Y y0 = k0.apply(list0);
        if(h00 != null) {
            h00.updateState(null, y0);
        }
        l0.invoke(y0);
    }

    public final androidx.compose.ui.text.input.h0 onFocus$foundation_release(androidx.compose.ui.text.input.a0 a00, Y y0, k k0, v v0, U7.l l0, U7.l l1) {
        return this.restartInput$foundation_release(a00, y0, k0, v0, l0, l1);
    }

    public final androidx.compose.ui.text.input.h0 restartInput$foundation_release(androidx.compose.ui.text.input.a0 a00, Y y0, k k0, v v0, U7.l l0, U7.l l1) {
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        androidx.compose.ui.text.input.h0 h00 = a00.startInput(y0, v0, new U7.l(l0, ref$ObjectRef0) {
            final k $editProcessor;
            final U7.l $onValueChange;
            final Ref.ObjectRef $session;

            {
                this.$editProcessor = k0;
                this.$onValueChange = l0;
                this.$session = ref$ObjectRef0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((List)object0));
                return L.INSTANCE;
            }

            public final void invoke(List list0) {
                Q.Companion.onEditCommand$foundation_release(list0, this.$editProcessor, this.$onValueChange, ((androidx.compose.ui.text.input.h0)this.$session.element));
            }
        }, l1);
        ref$ObjectRef0.element = h00;
        return h00;
    }

    public final void setCursorOffset-ULxng0E$foundation_release(long v, d0 d00, k k0, M m0, U7.l l0) {
        l0.invoke(Y.copy-3r_uNRQ$default(k0.toTextFieldValue(), null, androidx.compose.ui.text.i0.TextRange(m0.transformedToOriginal(d0.getOffsetForPosition-3MmeM6k$default(d00, v, false, 2, null))), null, 5, null));
    }

    public final void updateTextLayoutResult$foundation_release(androidx.compose.ui.text.input.h0 h00, Y y0, M m0, d0 d00) {
        androidx.compose.ui.layout.N n0 = d00.getInnerTextFieldCoordinates();
        if(n0 == null || !n0.isAttached()) {
            return;
        }
        androidx.compose.ui.layout.N n1 = d00.getDecorationBoxCoordinates();
        if(n1 != null) {
            h00.updateTextLayoutResult(y0, m0, d00.getValue(), new U7.l() {
                final androidx.compose.ui.layout.N $innerTextFieldCoordinates;

                {
                    this.$innerTextFieldCoordinates = n0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke-58bKbWc(((I0)object0).unbox-impl());
                    return L.INSTANCE;
                }

                public final void invoke-58bKbWc(float[] arr_f) {
                    if(this.$innerTextFieldCoordinates.isAttached()) {
                        O.findRootCoordinates(this.$innerTextFieldCoordinates).transformFrom-EL8BTi8(this.$innerTextFieldCoordinates, arr_f);
                    }
                }
            }, G.visibleBounds(n0), n0.localBoundingBoxOf(n1, false));
        }
    }
}


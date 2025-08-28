package androidx.compose.foundation.text;

import O.j;
import U7.l;
import U7.p;
import U7.q;
import Z7.B;
import androidx.compose.animation.core.f;
import androidx.compose.foundation.text.input.internal.CursorAnimationState;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.R1;
import androidx.compose.ui.platform.T1;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.input.M;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;

public abstract class TextFieldCursorKt {
    public static final float a;

    static {
        f.infiniteRepeatable-9IiC70o$default(f.keyframes(TextFieldCursorKt.cursorAnimationSpec.1.INSTANCE), null, 0L, 6, null);
        TextFieldCursorKt.a = 2.0f;
    }

    // 去混淆评级： 低(20)
    public static final w cursor(w w0, LegacyTextFieldState legacyTextFieldState0, Y y0, M m0, P p0, boolean z) {
        return z ? n.composed$default(w0, null, new q(p0, legacyTextFieldState0, y0, m0) {
            final P $cursorBrush;
            final M $offsetMapping;
            final LegacyTextFieldState $state;
            final Y $value;

            {
                this.$cursorBrush = p0;
                this.$state = legacyTextFieldState0;
                this.$value = y0;
                this.$offsetMapping = m0;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                w w1;
                s s0 = (s)o0;
                s0.startReplaceGroup(0xFAF68513);
                Object object0 = s0.rememberedValue();
                androidx.compose.runtime.n n0 = o.Companion;
                if(object0 == n0.getEmpty()) {
                    object0 = new CursorAnimationState();
                    s0.updateRememberedValue(object0);
                }
                boolean z = !(this.$cursorBrush instanceof x1) || ((x1)this.$cursorBrush).getValue-0d7_KjU() != 16L;
                if(!((T1)(((R1)s0.consume(CompositionLocalsKt.getLocalWindowInfo())))).isWindowFocused() || !this.$state.getHasFocus() || !h0.getCollapsed-impl(this.$value.getSelection-d9O1mEE()) || !z) {
                    s0.startReplaceGroup(0x3040856E);
                    s0.endReplaceGroup();
                    w1 = w.Companion;
                }
                else {
                    s0.startReplaceGroup(0x302DFC9D);
                    i i0 = this.$value.getAnnotatedString();
                    h0 h00 = h0.box-impl(this.$value.getSelection-d9O1mEE());
                    boolean z1 = s0.changedInstance(((CursorAnimationState)object0));
                    Object object1 = s0.rememberedValue();
                    if(z1 || object1 == n0.getEmpty()) {
                        object1 = new p(null) {
                            final CursorAnimationState $cursorAnimation;
                            int label;

                            {
                                this.$cursorAnimation = cursorAnimationState0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.compose.foundation.text.TextFieldCursorKt.cursor.1.1.1(this.$cursorAnimation, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.compose.foundation.text.TextFieldCursorKt.cursor.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        return this.$cursorAnimation.snapToVisibleAndAnimate(this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        s0.updateRememberedValue(object1);
                    }
                    EffectsKt.LaunchedEffect(i0, h00, ((p)object1), s0, 0);
                    boolean z2 = s0.changedInstance(((CursorAnimationState)object0));
                    boolean z3 = s0.changedInstance(this.$offsetMapping);
                    boolean z4 = s0.changed(this.$value);
                    boolean z5 = s0.changedInstance(this.$state);
                    boolean z6 = s0.changed(this.$cursorBrush);
                    M m0 = this.$offsetMapping;
                    Y y0 = this.$value;
                    LegacyTextFieldState legacyTextFieldState0 = this.$state;
                    P p0 = this.$cursorBrush;
                    Object object2 = s0.rememberedValue();
                    if((z2 | z3 | z4 | z5 | z6) != 0 || object2 == n0.getEmpty()) {
                        object2 = new l(m0, y0, legacyTextFieldState0, p0) {
                            final CursorAnimationState $cursorAnimation;
                            final P $cursorBrush;
                            final M $offsetMapping;
                            final LegacyTextFieldState $state;
                            final Y $value;

                            {
                                this.$cursorAnimation = cursorAnimationState0;
                                this.$offsetMapping = m0;
                                this.$value = y0;
                                this.$state = legacyTextFieldState0;
                                this.$cursorBrush = p0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((androidx.compose.ui.graphics.drawscope.f)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.drawscope.f f0) {
                                O.l l0;
                                ((androidx.compose.ui.node.Y)f0).drawContent();
                                float f1 = this.$cursorAnimation.getCursorAlpha();
                                if(f1 != 0.0f) {
                                    int v = this.$offsetMapping.originalToTransformed(h0.getStart-impl(this.$value.getSelection-d9O1mEE()));
                                    d0 d00 = this.$state.getLayoutResult();
                                    if(d00 == null) {
                                        l0 = new O.l(0.0f, 0.0f, 0.0f, 0.0f);
                                    }
                                    else {
                                        a0 a00 = d00.getValue();
                                        if(a00 == null) {
                                            l0 = new O.l(0.0f, 0.0f, 0.0f, 0.0f);
                                        }
                                        else {
                                            l0 = a00.getCursorRect(v);
                                            if(l0 == null) {
                                                l0 = new O.l(0.0f, 0.0f, 0.0f, 0.0f);
                                            }
                                        }
                                    }
                                    float f2 = ((androidx.compose.ui.node.Y)f0).toPx-0680j_4(TextFieldCursorKt.getDefaultCursorThickness());
                                    float f3 = B.coerceAtLeast(B.coerceAtMost(l0.getLeft() + f2 / 2.0f, O.r.getWidth-impl(((androidx.compose.ui.node.Y)f0).getSize-NH-jbRc()) - f2 / 2.0f), f2 / 2.0f);
                                    DrawScope.drawLine-1RTmtNc$default(((androidx.compose.ui.node.Y)f0), this.$cursorBrush, j.Offset(f3, l0.getTop()), j.Offset(f3, l0.getBottom()), f2, 0, null, f1, null, 0, 0x1B0, null);
                                }
                            }
                        };
                        s0.updateRememberedValue(object2);
                    }
                    w1 = androidx.compose.ui.draw.i.drawWithContent(w0, ((l)object2));
                    s0.endReplaceGroup();
                }
                s0.endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }, 1, null) : w0;
    }

    public static final float getDefaultCursorThickness() {
        return TextFieldCursorKt.a;
    }
}


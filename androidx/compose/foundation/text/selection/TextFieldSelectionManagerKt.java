package androidx.compose.foundation.text.selection;

import O.i;
import O.j;
import O.l;
import U7.p;
import Z7.B;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.LongPressTextDragObserverKt;
import androidx.compose.foundation.text.N;
import androidx.compose.foundation.text.P;
import androidx.compose.foundation.text.d0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.t;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.w;
import g0.A;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;

public abstract class TextFieldSelectionManagerKt {
    public static final void TextFieldSelectionHandle(boolean z, ResolvedTextDirection resolvedTextDirection0, TextFieldSelectionManager textFieldSelectionManager0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xAFDBA8B8);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(resolvedTextDirection0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(textFieldSelectionManager0) ? 0x100 : 0x80);
        }
        boolean z1 = false;
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            boolean z2 = ((s)o1).changed(textFieldSelectionManager0);
            Object object0 = ((s)o1).rememberedValue();
            if(((v1 & 14) == 4 | z2) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = textFieldSelectionManager0.handleDragObserver$foundation_release(z);
                ((s)o1).updateRememberedValue(object0);
            }
            boolean z3 = ((s)o1).changedInstance(textFieldSelectionManager0);
            if((v1 & 14) == 4) {
                z1 = true;
            }
            Object object1 = ((s)o1).rememberedValue();
            if((z3 | z1) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new T(textFieldSelectionManager0, z);
                ((s)o1).updateRememberedValue(object1);
            }
            boolean z4 = h0.getReversed-impl(textFieldSelectionManager0.getValue$foundation_release().getSelection-d9O1mEE());
            t t0 = w.Companion;
            boolean z5 = ((s)o1).changedInstance(((P)object0));
            Object object2 = ((s)o1).rememberedValue();
            if(z5 || object2 == o.Companion.getEmpty()) {
                object2 = new p(((P)object0), null) {
                    final P $observer;
                    private Object L$0;
                    int label;

                    {
                        this.$observer = p0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt.TextFieldSelectionHandle.2.1(this.$observer, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(H h0, d d0) {
                        return ((androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt.TextFieldSelectionHandle.2.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((H)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return LongPressTextDragObserverKt.detectDownAndDragGesturesWithObserver(((H)this.L$0), this.$observer, this) == object1 ? object1 : L.INSTANCE;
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
                ((s)o1).updateRememberedValue(object2);
            }
            AndroidSelectionHandles_androidKt.SelectionHandle-pzduO1o(((k)object1), z, resolvedTextDirection0, z4, 0L, Q.pointerInput(t0, ((P)object0), ((p)object2)), ((s)o1), v1 << 3 & 0x3F0, 16);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, resolvedTextDirection0, textFieldSelectionManager0, v) {
                final int $$changed;
                final ResolvedTextDirection $direction;
                final boolean $isStartHandle;
                final TextFieldSelectionManager $manager;

                {
                    this.$isStartHandle = z;
                    this.$direction = resolvedTextDirection0;
                    this.$manager = textFieldSelectionManager0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextFieldSelectionManagerKt.TextFieldSelectionHandle(this.$isStartHandle, this.$direction, this.$manager, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final long calculateSelectionMagnifierCenterAndroid-O0kMr_c(TextFieldSelectionManager textFieldSelectionManager0, long v) {
        int v3;
        i i0 = textFieldSelectionManager0.getCurrentDragPosition-_m7T9-E();
        if(i0 != null) {
            long v1 = i0.unbox-impl();
            androidx.compose.ui.text.i i1 = textFieldSelectionManager0.getTransformedText$foundation_release();
            if(i1 != null && i1.length() != 0) {
                Handle handle0 = textFieldSelectionManager0.getDraggingHandle();
                int v2 = handle0 == null ? -1 : U.$EnumSwitchMapping$0[handle0.ordinal()];
                if(v2 != -1) {
                    if(v2 == 1 || v2 == 2) {
                        v3 = h0.getStart-impl(textFieldSelectionManager0.getValue$foundation_release().getSelection-d9O1mEE());
                    }
                    else {
                        if(v2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        v3 = h0.getEnd-impl(textFieldSelectionManager0.getValue$foundation_release().getSelection-d9O1mEE());
                    }
                    LegacyTextFieldState legacyTextFieldState0 = textFieldSelectionManager0.getState$foundation_release();
                    if(legacyTextFieldState0 != null) {
                        d0 d00 = legacyTextFieldState0.getLayoutResult();
                        if(d00 != null) {
                            LegacyTextFieldState legacyTextFieldState1 = textFieldSelectionManager0.getState$foundation_release();
                            if(legacyTextFieldState1 != null) {
                                N n0 = legacyTextFieldState1.getTextDelegate();
                                if(n0 != null) {
                                    androidx.compose.ui.text.i i2 = n0.getText();
                                    if(i2 != null) {
                                        int v4 = B.coerceIn(textFieldSelectionManager0.getOffsetMapping$foundation_release().originalToTransformed(v3), 0, i2.length());
                                        float f = i.getX-impl(d00.translateDecorationToInnerCoordinates-MK-Hz9U$foundation_release(v1));
                                        a0 a00 = d00.getValue();
                                        int v5 = a00.getLineForOffset(v4);
                                        float f1 = a00.getLineLeft(v5);
                                        float f2 = a00.getLineRight(v5);
                                        float f3 = B.coerceIn(f, Math.min(f1, f2), Math.max(f1, f2));
                                        if(!A.equals-impl0(v, A.Companion.getZero-YbymL2g()) && Math.abs(f - f3) > ((float)(A.getWidth-impl(v) / 2))) {
                                            return i.Companion.getUnspecified-F1C5BW0();
                                        }
                                        float f4 = a00.getLineTop(v5);
                                        return j.Offset(f3, (a00.getLineBottom(v5) - f4) / 2.0f + f4);
                                    }
                                }
                            }
                            return i.Companion.getUnspecified-F1C5BW0();
                        }
                    }
                    return i.Companion.getUnspecified-F1C5BW0();
                }
                return i.Companion.getUnspecified-F1C5BW0();
            }
            return i.Companion.getUnspecified-F1C5BW0();
        }
        return i.Companion.getUnspecified-F1C5BW0();
    }

    public static final boolean isSelectionHandleInVisibleBound(TextFieldSelectionManager textFieldSelectionManager0, boolean z) {
        LegacyTextFieldState legacyTextFieldState0 = textFieldSelectionManager0.getState$foundation_release();
        if(legacyTextFieldState0 != null) {
            androidx.compose.ui.layout.N n0 = legacyTextFieldState0.getLayoutCoordinates();
            if(n0 != null) {
                l l0 = G.visibleBounds(n0);
                return l0 == null ? false : G.containsInclusive-Uv8p0NA(l0, textFieldSelectionManager0.getHandlePosition-tuRUvjQ$foundation_release(z));
            }
        }
        return false;
    }
}


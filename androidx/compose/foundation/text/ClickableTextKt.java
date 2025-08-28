package androidx.compose.foundation.text;

import B.e;
import U7.l;
import U7.p;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.t;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.V;

public abstract class ClickableTextKt {
    @f
    public static final void ClickableText-03UYbkw(i i0, l l0, w w0, k0 k00, boolean z, int v, int v1, l l1, l l2, o o0, int v2, int v3) {
        k0 k01;
        w w1;
        l l3;
        int v6;
        int v5;
        boolean z1;
        int v4;
        o o1 = ((s)o0).startRestartGroup(1020774372);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(i0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v4 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(k00) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v2 & 0x30000) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v4 |= (((s)o1).changedInstance(l1) ? 0x800000 : 0x400000);
        }
        if((v3 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((v2 & 0x6000000) == 0) {
            v4 |= (((s)o1).changedInstance(l2) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v4) != 0x2492492 || !((s)o1).getSkipping()) {
            w w2 = (v3 & 4) == 0 ? w0 : w.Companion;
            k0 k02 = (v3 & 8) == 0 ? k00 : k0.Companion.getDefault();
            boolean z2 = (v3 & 16) == 0 ? z : true;
            int v7 = (v3 & 0x20) == 0 ? v : Q.Companion.getClip-gIe3tQ8();
            int v8 = (v3 & 0x40) == 0 ? v1 : 0x7FFFFFFF;
            l l4 = (v3 & 0x80) == 0 ? l1 : androidx.compose.foundation.text.ClickableTextKt.ClickableText.4.INSTANCE;
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(null, null, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            V v9 = ((I)object1).getCoroutineScope();
            t t0 = w.Companion;
            boolean z3 = ((s)o1).changedInstance(v9);
            Object object2 = ((s)o1).rememberedValue();
            if((((0xE000000 & v4) == 0x4000000 ? 1 : 0) | (z3 | (v4 & 0x70) == 0x20)) != 0 || object2 == n0.getEmpty()) {
                object2 = new p(v9, l0, ((D0)object0), l2, null) {
                    final V $coroutineScope;
                    final D0 $layoutResult;
                    final l $onClick;
                    final l $onHover;
                    private Object L$0;
                    int label;

                    {
                        this.$coroutineScope = v0;
                        this.$onHover = l0;
                        this.$layoutResult = d00;
                        this.$onClick = l1;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.compose.foundation.text.ClickableTextKt.ClickableText.pointerInputModifier.1.1(this.$coroutineScope, this.$onHover, this.$layoutResult, this.$onClick, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(H h0, d d0) {
                        return ((androidx.compose.foundation.text.ClickableTextKt.ClickableText.pointerInputModifier.1.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                                H h0 = (H)this.L$0;
                                androidx.compose.foundation.text.ClickableTextKt.ClickableText.pointerInputModifier.1.1.1 clickableTextKt$ClickableText$pointerInputModifier$1$1$10 = new p(this.$onHover, this.$layoutResult, null) {
                                    final H $$this$pointerInput;
                                    final D0 $layoutResult;
                                    final l $onHover;
                                    int label;

                                    {
                                        this.$$this$pointerInput = h0;
                                        this.$onHover = l0;
                                        this.$layoutResult = d00;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new androidx.compose.foundation.text.ClickableTextKt.ClickableText.pointerInputModifier.1.1.1(this.$$this$pointerInput, this.$onHover, this.$layoutResult, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((androidx.compose.foundation.text.ClickableTextKt.ClickableText.pointerInputModifier.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                androidx.compose.foundation.text.ClickableTextKt.ClickableText.pointerInputModifier.1.1.1.1 clickableTextKt$ClickableText$pointerInputModifier$1$1$1$10 = new l(this.$onHover, this.$layoutResult) {
                                                    final D0 $layoutResult;
                                                    final l $onHover;
                                                    final Ref.ObjectRef $previousIndex;

                                                    {
                                                        this.$previousIndex = ref$ObjectRef0;
                                                        this.$onHover = l0;
                                                        this.$layoutResult = d00;
                                                        super(1);
                                                    }

                                                    @Override  // U7.l
                                                    public Object invoke(Object object0) {
                                                        this.invoke-k-4lQ0M(((O.i)object0).unbox-impl());
                                                        return L.INSTANCE;
                                                    }

                                                    public final void invoke-k-4lQ0M(long v) {
                                                        Integer integer0 = ClickableTextKt.access$ClickableText_03UYbkw$getOffset(this.$layoutResult, v);
                                                        if(!A.areEqual(this.$previousIndex.element, integer0)) {
                                                            this.$previousIndex.element = integer0;
                                                            this.$onHover.invoke(integer0);
                                                        }
                                                    }
                                                };
                                                this.label = 1;
                                                return PointerMoveDetectorKt.detectMoves(this.$$this$pointerInput, PointerEventPass.Main, clickableTextKt$ClickableText$pointerInputModifier$1$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                                kotlinx.coroutines.l.launch$default(this.$coroutineScope, null, null, clickableTextKt$ClickableText$pointerInputModifier$1$1$10, 3, null);
                                androidx.compose.foundation.text.ClickableTextKt.ClickableText.pointerInputModifier.1.1.2 clickableTextKt$ClickableText$pointerInputModifier$1$1$20 = new l(this.$layoutResult) {
                                    final D0 $layoutResult;
                                    final l $onClick;

                                    {
                                        this.$onClick = l0;
                                        this.$layoutResult = d00;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke-k-4lQ0M(((O.i)object0).unbox-impl());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke-k-4lQ0M(long v) {
                                        Integer integer0 = ClickableTextKt.access$ClickableText_03UYbkw$getOffset(this.$layoutResult, v);
                                        if(integer0 != null) {
                                            this.$onClick.invoke(integer0);
                                        }
                                    }
                                };
                                this.label = 1;
                                return TapGestureDetectorKt.detectTapGestures$default(h0, null, null, null, clickableTextKt$ClickableText$pointerInputModifier$1$1$20, this, 7, null) == object1 ? object1 : L.INSTANCE;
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
            w w3 = w2.then(androidx.compose.ui.input.pointer.Q.pointerInput(t0, l2, l0, ((p)object2)));
            Object object3 = ((s)o1).rememberedValue();
            if((0x1C00000 & v4) == 0x800000 || object3 == n0.getEmpty()) {
                object3 = new l(((D0)object0), l4) {
                    final D0 $layoutResult;
                    final l $onTextLayout;

                    {
                        this.$layoutResult = d00;
                        this.$onTextLayout = l0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((a0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(a0 a00) {
                        this.$layoutResult.setValue(a00);
                        this.$onTextLayout.invoke(a00);
                    }
                };
                ((s)o1).updateRememberedValue(object3);
            }
            BasicTextKt.BasicText-RWo7tUw(i0, w3, k02, ((l)object3), v7, z2, v8, 0, null, null, ((s)o1), v4 & 14 | v4 >> 3 & 0x380 | v4 >> 3 & 0xE000 | 0x70000 & v4 << 3 | v4 & 0x380000, 0x380);
            v6 = v8;
            w1 = w2;
            k01 = k02;
            z1 = z2;
            v5 = v7;
            l3 = l4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z1 = z;
            v5 = v;
            v6 = v1;
            l3 = l1;
            w1 = w0;
            k01 = k00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(i0, l0, w1, k01, z1, v5, v6, l3, l2, v2, v3) {
                final int $$changed;
                final int $$default;
                final int $maxLines;
                final w $modifier;
                final l $onClick;
                final l $onHover;
                final l $onTextLayout;
                final int $overflow;
                final boolean $softWrap;
                final k0 $style;
                final i $text;

                {
                    this.$text = i0;
                    this.$onHover = l0;
                    this.$modifier = w0;
                    this.$style = k00;
                    this.$softWrap = z;
                    this.$overflow = v;
                    this.$maxLines = v1;
                    this.$onTextLayout = l1;
                    this.$onClick = l2;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ClickableTextKt.ClickableText-03UYbkw(this.$text, this.$onHover, this.$modifier, this.$style, this.$softWrap, this.$overflow, this.$maxLines, this.$onTextLayout, this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.text.ClickableTextKt.ClickableText.4 extends Lambda implements l {
            public static final androidx.compose.foundation.text.ClickableTextKt.ClickableText.4 INSTANCE;

            static {
                androidx.compose.foundation.text.ClickableTextKt.ClickableText.4.INSTANCE = new androidx.compose.foundation.text.ClickableTextKt.ClickableText.4();
            }

            public androidx.compose.foundation.text.ClickableTextKt.ClickableText.4() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a0)object0));
                return L.INSTANCE;
            }

            public final void invoke(a0 a00) {
            }
        }

    }

    @f
    public static final void ClickableText-4YKlhWE(i i0, w w0, k0 k00, boolean z, int v, int v1, l l0, l l1, o o0, int v2, int v3) {
        l l2;
        boolean z1;
        k0 k01;
        w w2;
        int v6;
        int v5;
        w w1;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0xF14D09D7);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(i0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
            w1 = w0;
        }
        else if((v2 & 0x30) == 0) {
            w1 = w0;
            v4 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v4 |= (((s)o1).changed(k00) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v2 & 0x30000) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o1).changedInstance(l0) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v4 |= (((s)o1).changedInstance(l1) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v4) != 4793490 || !((s)o1).getSkipping()) {
            if((v3 & 2) != 0) {
                w1 = w.Companion;
            }
            k01 = (v3 & 4) == 0 ? k00 : k0.Companion.getDefault();
            boolean z2 = (v3 & 8) == 0 ? z : true;
            int v7 = (v3 & 16) == 0 ? v : Q.Companion.getClip-gIe3tQ8();
            int v8 = (v3 & 0x20) == 0 ? v1 : 0x7FFFFFFF;
            l l3 = (v3 & 0x40) == 0 ? l0 : androidx.compose.foundation.text.ClickableTextKt.ClickableText.1.INSTANCE;
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(null, null, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            t t0 = w.Companion;
            boolean z3 = false;
            Object object1 = ((s)o1).rememberedValue();
            if((v4 & 0x1C00000) == 0x800000 || object1 == n0.getEmpty()) {
                object1 = new p(((D0)object0), l1, null) {
                    final D0 $layoutResult;
                    final l $onClick;
                    private Object L$0;
                    int label;

                    {
                        this.$layoutResult = d00;
                        this.$onClick = l0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.compose.foundation.text.ClickableTextKt.ClickableText.pressIndicator.1.1(this.$layoutResult, this.$onClick, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(H h0, d d0) {
                        return ((androidx.compose.foundation.text.ClickableTextKt.ClickableText.pressIndicator.1.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                                H h0 = (H)this.L$0;
                                androidx.compose.foundation.text.ClickableTextKt.ClickableText.pressIndicator.1.1.1 clickableTextKt$ClickableText$pressIndicator$1$1$10 = new l(this.$onClick) {
                                    final D0 $layoutResult;
                                    final l $onClick;

                                    {
                                        this.$layoutResult = d00;
                                        this.$onClick = l0;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke-k-4lQ0M(((O.i)object0).unbox-impl());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke-k-4lQ0M(long v) {
                                        a0 a00 = (a0)this.$layoutResult.getValue();
                                        if(a00 != null) {
                                            Integer integer0 = a00.getOffsetForPosition-k-4lQ0M(v);
                                            this.$onClick.invoke(integer0);
                                        }
                                    }
                                };
                                this.label = 1;
                                return TapGestureDetectorKt.detectTapGestures$default(h0, null, null, null, clickableTextKt$ClickableText$pressIndicator$1$1$10, this, 7, null) == object1 ? object1 : L.INSTANCE;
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
                ((s)o1).updateRememberedValue(object1);
            }
            w w3 = w1.then(androidx.compose.ui.input.pointer.Q.pointerInput(t0, l1, ((p)object1)));
            if((v4 & 0x380000) == 0x100000) {
                z3 = true;
            }
            Object object2 = ((s)o1).rememberedValue();
            if(z3 || object2 == n0.getEmpty()) {
                object2 = new l(((D0)object0), l3) {
                    final D0 $layoutResult;
                    final l $onTextLayout;

                    {
                        this.$layoutResult = d00;
                        this.$onTextLayout = l0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((a0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(a0 a00) {
                        this.$layoutResult.setValue(a00);
                        this.$onTextLayout.invoke(a00);
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            BasicTextKt.BasicText-RWo7tUw(i0, w3, k01, ((l)object2), v7, z2, v8, 0, null, null, ((s)o1), 0xE38E & v4 | 0x70000 & v4 << 6 | v4 << 3 & 0x380000, 0x380);
            z1 = z2;
            v5 = v7;
            w2 = w1;
            v6 = v8;
            l2 = l3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v5 = v;
            v6 = v1;
            w2 = w1;
            k01 = k00;
            z1 = z;
            l2 = l0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(i0, w2, k01, z1, v5, v6, l2, l1, v2, v3) {
                final int $$changed;
                final int $$default;
                final int $maxLines;
                final w $modifier;
                final l $onClick;
                final l $onTextLayout;
                final int $overflow;
                final boolean $softWrap;
                final k0 $style;
                final i $text;

                {
                    this.$text = i0;
                    this.$modifier = w0;
                    this.$style = k00;
                    this.$softWrap = z;
                    this.$overflow = v;
                    this.$maxLines = v1;
                    this.$onTextLayout = l0;
                    this.$onClick = l1;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ClickableTextKt.ClickableText-4YKlhWE(this.$text, this.$modifier, this.$style, this.$softWrap, this.$overflow, this.$maxLines, this.$onTextLayout, this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.text.ClickableTextKt.ClickableText.1 extends Lambda implements l {
            public static final androidx.compose.foundation.text.ClickableTextKt.ClickableText.1 INSTANCE;

            static {
                androidx.compose.foundation.text.ClickableTextKt.ClickableText.1.INSTANCE = new androidx.compose.foundation.text.ClickableTextKt.ClickableText.1();
            }

            public androidx.compose.foundation.text.ClickableTextKt.ClickableText.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a0)object0));
                return L.INSTANCE;
            }

            public final void invoke(a0 a00) {
            }
        }

    }

    public static final Integer access$ClickableText_03UYbkw$getOffset(D0 d00, long v) {
        a0 a00 = (a0)d00.getValue();
        if(a00 != null) {
            MultiParagraph multiParagraph0 = a00.getMultiParagraph();
            if(multiParagraph0 != null) {
                float f = O.i.getX-impl(v);
                float f1 = O.i.getY-impl(v);
                if(f <= 0.0f || f1 < 0.0f || f > multiParagraph0.getWidth() || f1 > multiParagraph0.getHeight()) {
                    multiParagraph0 = null;
                }
                return multiParagraph0 == null ? null : multiParagraph0.getOffsetForPosition-k-4lQ0M(v);
            }
        }
        return null;
    }
}


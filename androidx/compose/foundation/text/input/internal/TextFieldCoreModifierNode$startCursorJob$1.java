package androidx.compose.foundation.text.input.internal;

import O7.d;
import U7.p;
import androidx.compose.runtime.N1;
import androidx.compose.ui.node.i;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.R1;
import androidx.compose.ui.platform.T1;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

@d(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1", f = "TextFieldCoreModifier.kt", i = {}, l = {563}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class TextFieldCoreModifierNode.startCursorJob.1 extends SuspendLambda implements p {
    int label;

    public TextFieldCoreModifierNode.startCursorJob.1(n0 n00, kotlin.coroutines.d d0) {
        n0.this = n00;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new TextFieldCoreModifierNode.startCursorJob.1(n0.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((TextFieldCoreModifierNode.startCursorJob.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.IntRef ref$IntRef0 = new Ref.IntRef();
                ref$IntRef0.element = 1;
                h h0 = N1.snapshotFlow(new U7.a(ref$IntRef0) {
                    final Ref.IntRef $sign;

                    {
                        n0.this = n00;
                        this.$sign = ref$IntRef0;
                        super(0);
                    }

                    public final Integer invoke() {
                        n0.access$getTextFieldState$p(n0.this).getVisualText();
                        Integer integer0 = (int)((!n0.this.isAttached() || !((T1)(((R1)i.currentValueOf(n0.this, CompositionLocalsKt.getLocalWindowInfo())))).isWindowFocused() ? 2 : 1) * this.$sign.element);
                        this.$sign.element = -this.$sign.element;
                        return integer0;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
                androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode.startCursorJob.1.2 textFieldCoreModifierNode$startCursorJob$1$20 = new p(null) {
                    int I$0;
                    int label;

                    {
                        n0.this = n00;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode.startCursorJob.1.2(n0.this, d0);
                        d1.I$0 = ((Number)object0).intValue();
                        return d1;
                    }

                    public final Object invoke(int v, kotlin.coroutines.d d0) {
                        return ((androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode.startCursorJob.1.2)this.create(v, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Number)object0).intValue(), ((kotlin.coroutines.d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                if(Math.abs(this.I$0) == 1) {
                                    this.label = 1;
                                    if(n0.access$getCursorAnimation$p(n0.this).snapToVisibleAndAnimate(this) == object1) {
                                        return object1;
                                    }
                                }
                                return L.INSTANCE;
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
                this.label = 1;
                return j.collectLatest(h0, textFieldCoreModifierNode$startCursorJob$1$20, this) == object1 ? object1 : L.INSTANCE;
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
}


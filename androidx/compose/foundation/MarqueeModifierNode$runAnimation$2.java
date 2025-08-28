package androidx.compose.foundation;

import O7.d;
import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.e;
import androidx.compose.runtime.N1;
import androidx.compose.ui.node.k;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

@d(c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2", f = "BasicMarquee.kt", i = {}, l = {371}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class MarqueeModifierNode.runAnimation.2 extends SuspendLambda implements p {
    int label;

    public MarqueeModifierNode.runAnimation.2(MarqueeModifierNode marqueeModifierNode0, kotlin.coroutines.d d0) {
        MarqueeModifierNode.this = marqueeModifierNode0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new MarqueeModifierNode.runAnimation.2(MarqueeModifierNode.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((MarqueeModifierNode.runAnimation.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = N1.snapshotFlow(new U7.a() {
                    {
                        MarqueeModifierNode.this = marqueeModifierNode0;
                        super(0);
                    }

                    public final Float invoke() {
                        if(MarqueeModifierNode.access$getContentWidth(MarqueeModifierNode.this) <= MarqueeModifierNode.access$getContainerWidth(MarqueeModifierNode.this)) {
                            return null;
                        }
                        if(b0.equals-impl0(MarqueeModifierNode.this.getAnimationMode-ZbEOnfQ(), b0.Companion.getWhileFocused-ZbEOnfQ()) && !MarqueeModifierNode.access$getHasFocus(MarqueeModifierNode.this)) {
                            return null;
                        }
                        int v = MarqueeModifierNode.access$getContentWidth(MarqueeModifierNode.this);
                        return (float)(MarqueeModifierNode.access$getSpacingPx(MarqueeModifierNode.this) + v);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
                androidx.compose.foundation.MarqueeModifierNode.runAnimation.2.2 marqueeModifierNode$runAnimation$2$20 = new p(null) {
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        MarqueeModifierNode.this = marqueeModifierNode0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new androidx.compose.foundation.MarqueeModifierNode.runAnimation.2.2(MarqueeModifierNode.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(Float float0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.foundation.MarqueeModifierNode.runAnimation.2.2)this.create(float0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Float)object0), ((kotlin.coroutines.d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Throwable throwable0;
                        e e1;
                        Float float0;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                Float float1 = (Float)this.L$0;
                                if(float1 == null) {
                                    return L.INSTANCE;
                                }
                                e1 = l.access$createMarqueeAnimationSpec-Z4HSEVQ(MarqueeModifierNode.access$getIterations$p(MarqueeModifierNode.this), ((float)float1), MarqueeModifierNode.access$getInitialDelayMillis$p(MarqueeModifierNode.this), MarqueeModifierNode.access$getDelayMillis$p(MarqueeModifierNode.this), MarqueeModifierNode.access$getVelocity$p(MarqueeModifierNode.this), k.requireDensity(MarqueeModifierNode.this));
                                this.L$0 = float1;
                                this.L$1 = e1;
                                this.label = 1;
                                if(MarqueeModifierNode.access$getOffset$p(MarqueeModifierNode.this).snapTo(O7.a.boxFloat(0.0f), this) == object1) {
                                    return object1;
                                }
                                float0 = float1;
                                try {
                                label_26:
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.label = 2;
                                    if(Animatable.animateTo$default(MarqueeModifierNode.access$getOffset$p(MarqueeModifierNode.this), float0, e1, null, null, this, 12, null) == object1) {
                                        return object1;
                                    }
                                    break;
                                }
                                catch(Throwable throwable0) {
                                label_32:
                                    this.L$0 = throwable0;
                                    this.L$1 = null;
                                    this.label = 4;
                                    if(MarqueeModifierNode.access$getOffset$p(MarqueeModifierNode.this).snapTo(O7.a.boxFloat(0.0f), this) == object1) {
                                        return object1;
                                    }
                                }
                                throw throwable0;
                            }
                            case 1: {
                                e e0 = (e)this.L$1;
                                float0 = (Float)this.L$0;
                                r.throwOnFailure(object0);
                                e1 = e0;
                                goto label_26;
                            }
                            case 2: {
                                try {
                                    r.throwOnFailure(object0);
                                    break;
                                }
                                catch(Throwable throwable0) {
                                    goto label_32;
                                }
                            }
                            case 3: {
                                r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            case 4: {
                                throwable0 = (Throwable)this.L$0;
                                r.throwOnFailure(object0);
                                throw throwable0;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        this.label = 3;
                        return MarqueeModifierNode.access$getOffset$p(MarqueeModifierNode.this).snapTo(O7.a.boxFloat(0.0f), this) == object1 ? object1 : L.INSTANCE;
                    }
                };
                this.label = 1;
                return j.collectLatest(h0, marqueeModifierNode$runAnimation$2$20, this) == object1 ? object1 : L.INSTANCE;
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


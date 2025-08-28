package androidx.compose.foundation;

import O7.d;
import U7.p;
import androidx.compose.foundation.gestures.H;
import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.interaction.q;
import androidx.compose.foundation.interaction.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

@d(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1", f = "Clickable.kt", i = {0, 1, 2}, l = {0x473, 0x475, 0x47C, 0x47D, 0x486}, m = "invokeSuspend", n = {"delayJob", "success", "release"}, s = {"L$0", "Z$0", "L$0"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class AbstractClickableNode.handlePressInteraction.2.1 extends SuspendLambda implements p {
    final o $interactionSource;
    final long $offset;
    final H $this_handlePressInteraction;
    private Object L$0;
    boolean Z$0;
    int label;

    public AbstractClickableNode.handlePressInteraction.2.1(H h0, long v, o o0, AbstractClickableNode abstractClickableNode0, kotlin.coroutines.d d0) {
        this.$this_handlePressInteraction = h0;
        this.$offset = v;
        this.$interactionSource = o0;
        AbstractClickableNode.this = abstractClickableNode0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new AbstractClickableNode.handlePressInteraction.2.1(this.$this_handlePressInteraction, this.$offset, this.$interactionSource, AbstractClickableNode.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((AbstractClickableNode.handlePressInteraction.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        s s0;
        boolean z;
        Object object2;
        N0 n00;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                n00 = l.launch$default(((V)this.L$0), null, null, new p(this.$offset, this.$interactionSource, null) {
                    final o $interactionSource;
                    final long $offset;
                    Object L$0;
                    int label;

                    {
                        AbstractClickableNode.this = abstractClickableNode0;
                        this.$offset = v;
                        this.$interactionSource = o0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new androidx.compose.foundation.AbstractClickableNode.handlePressInteraction.2.1.delayJob.1(AbstractClickableNode.this, this.$offset, this.$interactionSource, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.foundation.AbstractClickableNode.handlePressInteraction.2.1.delayJob.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        androidx.compose.foundation.interaction.r r1;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                if(AbstractClickableNode.access$delayPressInteraction(AbstractClickableNode.this)) {
                                    this.label = 1;
                                    if(DelayKt.delay(v.getTapIndicationDelay(), this) == object1) {
                                        return object1;
                                    }
                                }
                                goto label_9;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                            label_9:
                                androidx.compose.foundation.interaction.r r0 = new androidx.compose.foundation.interaction.r(this.$offset, null);
                                this.L$0 = r0;
                                this.label = 2;
                                if(this.$interactionSource.emit(r0, this) == object1) {
                                    return object1;
                                }
                                r1 = r0;
                                break;
                            }
                            case 2: {
                                r1 = (androidx.compose.foundation.interaction.r)this.L$0;
                                r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        AbstractClickableNode.access$setPressInteraction$p(AbstractClickableNode.this, r1);
                        return L.INSTANCE;
                    }
                }, 3, null);
                this.L$0 = n00;
                this.label = 1;
                object2 = ((PressGestureScopeImpl)this.$this_handlePressInteraction).tryAwaitRelease(this);
                if(object2 == object1) {
                    return object1;
                }
            label_22:
                boolean z1 = ((Boolean)object2).booleanValue();
                if(n00.isActive()) {
                    this.L$0 = null;
                    this.Z$0 = z1;
                    this.label = 2;
                    if(Q0.cancelAndJoin(n00, this) == object1) {
                        return object1;
                    }
                    z = z1;
                label_30:
                    if(z) {
                        androidx.compose.foundation.interaction.r r0 = new androidx.compose.foundation.interaction.r(this.$offset, null);
                        s s1 = new s(r0);
                        this.L$0 = s1;
                        this.label = 3;
                        if(this.$interactionSource.emit(r0, this) == object1) {
                            return object1;
                        }
                        s0 = s1;
                    label_38:
                        this.L$0 = null;
                        this.label = 4;
                        if(this.$interactionSource.emit(s0, this) == object1) {
                            return object1;
                        }
                    }
                }
                else {
                    androidx.compose.foundation.interaction.r r1 = AbstractClickableNode.access$getPressInteraction$p(AbstractClickableNode.this);
                    if(r1 != null) {
                        o o0 = this.$interactionSource;
                        s s2 = z1 ? new s(r1) : new q(r1);
                        this.L$0 = null;
                        this.label = 5;
                        if(o0.emit(s2, this) == object1) {
                            return object1;
                        }
                    }
                }
                break;
            }
            case 1: {
                n00 = (N0)this.L$0;
                r.throwOnFailure(object0);
                object2 = object0;
                goto label_22;
            }
            case 2: {
                z = this.Z$0;
                r.throwOnFailure(object0);
                goto label_30;
            }
            case 3: {
                s0 = (s)this.L$0;
                r.throwOnFailure(object0);
                goto label_38;
            }
            case 4: 
            case 5: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        AbstractClickableNode.access$setPressInteraction$p(AbstractClickableNode.this, null);
        return L.INSTANCE;
    }
}


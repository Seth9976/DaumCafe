package androidx.compose.foundation.gestures;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.l;

public final class AnchoredDraggableKt.restartable.2.1 implements i {
    public final Ref.ObjectRef b;
    public final V c;
    public final p d;

    public AnchoredDraggableKt.restartable.2.1(Ref.ObjectRef ref$ObjectRef0, V v0, p p0) {
        super();
        this.b = ref$ObjectRef0;
        this.c = v0;
        this.d = p0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        AnchoredDraggableKt.restartable.2.1 anchoredDraggableKt$restartable$2$10;
        androidx.compose.foundation.gestures.AnchoredDraggableKt.restartable.2.1.emit.1 anchoredDraggableKt$restartable$2$1$emit$10;
        if(d0 instanceof androidx.compose.foundation.gestures.AnchoredDraggableKt.restartable.2.1.emit.1) {
            anchoredDraggableKt$restartable$2$1$emit$10 = (androidx.compose.foundation.gestures.AnchoredDraggableKt.restartable.2.1.emit.1)d0;
            int v = anchoredDraggableKt$restartable$2$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                anchoredDraggableKt$restartable$2$1$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        AnchoredDraggableKt.restartable.2.1.this = anchoredDraggableKt$restartable$2$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AnchoredDraggableKt.restartable.2.1.this.emit(null, this);
                    }
                };
            }
            else {
                anchoredDraggableKt$restartable$2$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            anchoredDraggableKt$restartable$2$1$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    AnchoredDraggableKt.restartable.2.1.this = anchoredDraggableKt$restartable$2$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AnchoredDraggableKt.restartable.2.1.this.emit(null, this);
                }
            };
        }
        Object object1 = anchoredDraggableKt$restartable$2$1$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(anchoredDraggableKt$restartable$2$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                N0 n00 = (N0)this.b.element;
                if(n00 != null) {
                    n00.cancel(new AnchoredDragFinishedSignal());
                    anchoredDraggableKt$restartable$2$1$emit$10.L$0 = this;
                    anchoredDraggableKt$restartable$2$1$emit$10.L$1 = object0;
                    anchoredDraggableKt$restartable$2$1$emit$10.L$2 = n00;
                    anchoredDraggableKt$restartable$2$1$emit$10.label = 1;
                    if(n00.join(anchoredDraggableKt$restartable$2$1$emit$10) == object2) {
                        return object2;
                    }
                }
                anchoredDraggableKt$restartable$2$10 = this;
                break;
            }
            case 1: {
                N0 n01 = (N0)anchoredDraggableKt$restartable$2$1$emit$10.L$2;
                object0 = anchoredDraggableKt$restartable$2$1$emit$10.L$1;
                anchoredDraggableKt$restartable$2$10 = (AnchoredDraggableKt.restartable.2.1)anchoredDraggableKt$restartable$2$1$emit$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        androidx.compose.foundation.gestures.AnchoredDraggableKt.restartable.2.1.2 anchoredDraggableKt$restartable$2$1$20 = new p(object0, anchoredDraggableKt$restartable$2$10.c, null) {
            final V $$this$coroutineScope;
            final p $block;
            final Object $latestInputs;
            int label;

            {
                this.$block = p0;
                this.$latestInputs = object0;
                this.$$this$coroutineScope = v0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.gestures.AnchoredDraggableKt.restartable.2.1.2(this.$block, this.$latestInputs, this.$$this$coroutineScope, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.gestures.AnchoredDraggableKt.restartable.2.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        if(this.$block.invoke(this.$latestInputs, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                AnchoredDragFinishedSignal anchoredDragFinishedSignal0 = new AnchoredDragFinishedSignal();
                W.cancel(this.$$this$coroutineScope, anchoredDragFinishedSignal0);
                return L.INSTANCE;
            }
        };
        anchoredDraggableKt$restartable$2$10.b.element = l.launch$default(anchoredDraggableKt$restartable$2$10.c, null, CoroutineStart.UNDISPATCHED, anchoredDraggableKt$restartable$2$1$20, 1, null);
        return L.INSTANCE;
    }
}


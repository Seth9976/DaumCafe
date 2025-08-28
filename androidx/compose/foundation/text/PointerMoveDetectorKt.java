package androidx.compose.foundation.text;

import O.i;
import U7.l;
import U7.p;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.y;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public abstract class PointerMoveDetectorKt {
    public static final Object detectMoves(H h0, PointerEventPass pointerEventPass0, l l0, d d0) {
        Object object0 = W.coroutineScope(new p(h0, pointerEventPass0, l0, null) {
            final l $onMove;
            final PointerEventPass $pointerEventPass;
            final H $this_detectMoves;
            int label;

            {
                this.$this_detectMoves = h0;
                this.$pointerEventPass = pointerEventPass0;
                this.$onMove = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.text.PointerMoveDetectorKt.detectMoves.2(this.$this_detectMoves, this.$pointerEventPass, this.$onMove, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.text.PointerMoveDetectorKt.detectMoves.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.compose.foundation.text.PointerMoveDetectorKt.detectMoves.2.1 pointerMoveDetectorKt$detectMoves$2$10 = new p(this.$pointerEventPass, this.$onMove, null) {
                            final m $currentContext;
                            final l $onMove;
                            final PointerEventPass $pointerEventPass;
                            private Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$currentContext = m0;
                                this.$pointerEventPass = pointerEventPass0;
                                this.$onMove = l0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.compose.foundation.text.PointerMoveDetectorKt.detectMoves.2.1(this.$currentContext, this.$pointerEventPass, this.$onMove, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(c c0, d d0) {
                                return ((androidx.compose.foundation.text.PointerMoveDetectorKt.detectMoves.2.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((c)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                c c1;
                                Ref.ObjectRef ref$ObjectRef0;
                                c c0;
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        c0 = (c)this.L$0;
                                        ref$ObjectRef0 = new Ref.ObjectRef();
                                        goto label_21;
                                    }
                                    case 1: {
                                        ref$ObjectRef0 = (Ref.ObjectRef)this.L$1;
                                        c1 = (c)this.L$0;
                                        r.throwOnFailure(object0);
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                while(true) {
                                    int v = ((androidx.compose.ui.input.pointer.m)object0).getType-7fucELk();
                                    if(((androidx.compose.ui.input.pointer.p.equals-impl0(v, androidx.compose.ui.input.pointer.p.Companion.getMove-7fucELk()) ? true : androidx.compose.ui.input.pointer.p.equals-impl0(v, androidx.compose.ui.input.pointer.p.Companion.getEnter-7fucELk())) ? true : androidx.compose.ui.input.pointer.p.equals-impl0(v, androidx.compose.ui.input.pointer.p.Companion.getExit-7fucELk()))) {
                                        i i0 = i.box-impl(((y)s0.first(((androidx.compose.ui.input.pointer.m)object0).getChanges())).getPosition-F1C5BW0());
                                        if(i.equals-impl(i0.unbox-impl(), ref$ObjectRef0.element)) {
                                            i0 = null;
                                        }
                                        if(i0 != null) {
                                            long v1 = i0.unbox-impl();
                                            ref$ObjectRef0.element = i.box-impl(v1);
                                            i i1 = i.box-impl(v1);
                                            this.$onMove.invoke(i1);
                                        }
                                    }
                                    c0 = c1;
                                label_21:
                                    if(!Q0.isActive(this.$currentContext)) {
                                        break;
                                    }
                                    this.L$0 = c0;
                                    this.L$1 = ref$ObjectRef0;
                                    this.label = 1;
                                    Object object2 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).awaitPointerEvent(this.$pointerEventPass, this);
                                    if(object2 == object1) {
                                        return object1;
                                    }
                                    c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                                    object0 = object2;
                                }
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return this.$this_detectMoves.awaitPointerEventScope(pointerMoveDetectorKt$detectMoves$2$10, this) == object1 ? object1 : L.INSTANCE;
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
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object detectMoves$default(H h0, PointerEventPass pointerEventPass0, l l0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            pointerEventPass0 = PointerEventPass.Initial;
        }
        return PointerMoveDetectorKt.detectMoves(h0, pointerEventPass0, l0, d0);
    }
}


package androidx.compose.foundation;

import androidx.compose.foundation.interaction.i;
import androidx.compose.foundation.interaction.j;
import androidx.compose.foundation.interaction.o;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.p;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.v;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class HoverableNode extends v implements c1 {
    public o o;
    public i p;

    public HoverableNode(o o0) {
        super();
        this.o = o0;
    }

    public static final Object access$emitEnter(HoverableNode hoverableNode0, d d0) {
        HoverableNode.emitEnter.1 hoverableNode$emitEnter$10;
        hoverableNode0.getClass();
        if(d0 instanceof HoverableNode.emitEnter.1) {
            hoverableNode$emitEnter$10 = (HoverableNode.emitEnter.1)d0;
            int v = hoverableNode$emitEnter$10.label;
            if((v & 0x80000000) == 0) {
                hoverableNode$emitEnter$10 = new HoverableNode.emitEnter.1(hoverableNode0, d0);
            }
            else {
                hoverableNode$emitEnter$10.label = v ^ 0x80000000;
            }
        }
        else {
            hoverableNode$emitEnter$10 = new HoverableNode.emitEnter.1(hoverableNode0, d0);
        }
        Object object0 = hoverableNode$emitEnter$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(hoverableNode$emitEnter$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(hoverableNode0.p == null) {
                    i i0 = new i();
                    hoverableNode$emitEnter$10.L$0 = hoverableNode0;
                    hoverableNode$emitEnter$10.L$1 = i0;
                    hoverableNode$emitEnter$10.label = 1;
                    if(hoverableNode0.o.emit(i0, hoverableNode$emitEnter$10) == object1) {
                        return object1;
                    }
                    hoverableNode0.p = i0;
                    return L.INSTANCE;
                }
                break;
            }
            case 1: {
                i i1 = (i)hoverableNode$emitEnter$10.L$1;
                HoverableNode hoverableNode1 = (HoverableNode)hoverableNode$emitEnter$10.L$0;
                r.throwOnFailure(object0);
                hoverableNode1.p = i1;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return L.INSTANCE;
    }

    public static final Object access$emitExit(HoverableNode hoverableNode0, d d0) {
        HoverableNode.emitExit.1 hoverableNode$emitExit$10;
        hoverableNode0.getClass();
        if(d0 instanceof HoverableNode.emitExit.1) {
            hoverableNode$emitExit$10 = (HoverableNode.emitExit.1)d0;
            int v = hoverableNode$emitExit$10.label;
            if((v & 0x80000000) == 0) {
                hoverableNode$emitExit$10 = new HoverableNode.emitExit.1(hoverableNode0, d0);
            }
            else {
                hoverableNode$emitExit$10.label = v ^ 0x80000000;
            }
        }
        else {
            hoverableNode$emitExit$10 = new HoverableNode.emitExit.1(hoverableNode0, d0);
        }
        Object object0 = hoverableNode$emitExit$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(hoverableNode$emitExit$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                i i0 = hoverableNode0.p;
                if(i0 != null) {
                    j j0 = new j(i0);
                    hoverableNode$emitExit$10.L$0 = hoverableNode0;
                    hoverableNode$emitExit$10.label = 1;
                    if(hoverableNode0.o.emit(j0, hoverableNode$emitExit$10) == object1) {
                        return object1;
                    }
                    hoverableNode0.p = null;
                    return L.INSTANCE;
                }
                break;
            }
            case 1: {
                hoverableNode0 = (HoverableNode)hoverableNode$emitExit$10.L$0;
                r.throwOnFailure(object0);
                hoverableNode0.p = null;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return L.INSTANCE;
    }

    public final void b() {
        i i0 = this.p;
        if(i0 != null) {
            j j0 = new j(i0);
            this.o.tryEmit(j0);
            this.p = null;
        }
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean interceptOutOfBoundsChildEvents() {
        return c1.super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onCancelPointerInput() {
        this.b();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onDensityChange() {
        c1.super.onDensityChange();
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        this.b();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onPointerEvent-H0pRuoY(m m0, PointerEventPass pointerEventPass0, long v) {
        if(pointerEventPass0 == PointerEventPass.Main) {
            int v1 = m0.getType-7fucELk();
            androidx.compose.ui.input.pointer.o o0 = p.Companion;
            if(p.equals-impl0(v1, o0.getEnter-7fucELk())) {
                l.launch$default(this.getCoroutineScope(), null, null, new U7.p(null) {
                    int label;

                    {
                        HoverableNode.this = hoverableNode0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.HoverableNode.onPointerEvent.1(HoverableNode.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.HoverableNode.onPointerEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return HoverableNode.access$emitEnter(HoverableNode.this, this) == object1 ? object1 : L.INSTANCE;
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
                }, 3, null);
                return;
            }
            if(p.equals-impl0(v1, o0.getExit-7fucELk())) {
                l.launch$default(this.getCoroutineScope(), null, null, new U7.p(null) {
                    int label;

                    {
                        HoverableNode.this = hoverableNode0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.HoverableNode.onPointerEvent.2(HoverableNode.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.HoverableNode.onPointerEvent.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return HoverableNode.access$emitExit(HoverableNode.this, this) == object1 ? object1 : L.INSTANCE;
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
                }, 3, null);
            }
        }
    }

    @Override  // androidx.compose.ui.node.c1
    public void onViewConfigurationChange() {
        c1.super.onViewConfigurationChange();
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean sharePointerInputWithSiblings() {
        return c1.super.sharePointerInputWithSiblings();
    }

    public final void updateInteractionSource(o o0) {
        if(!A.areEqual(this.o, o0)) {
            this.b();
            this.o = o0;
        }
    }
}


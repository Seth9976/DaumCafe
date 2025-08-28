package androidx.compose.foundation.draganddrop;

import U7.l;
import U7.p;
import androidx.compose.ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.ui.draganddrop.d;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.F;
import androidx.compose.ui.node.m;
import g0.A;
import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;

public final class DragAndDropSourceNode extends m implements F {
    public static final int $stable = 8;
    public l q;
    public p r;

    public DragAndDropSourceNode(l l0, p p0) {
        super();
        this.q = l0;
        this.r = p0;
        A.Companion.getZero-YbymL2g();
        this.b(Q.SuspendingPointerInputModifierNode(new p(((d)this.b(DragAndDropNodeKt.DragAndDropModifierNode())), null) {
            final d $dragAndDropModifierNode;
            private Object L$0;
            int label;

            {
                DragAndDropSourceNode.this = dragAndDropSourceNode0;
                this.$dragAndDropModifierNode = d0;
                super(2, d1);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new androidx.compose.foundation.draganddrop.DragAndDropSourceNode.1(DragAndDropSourceNode.this, this.$dragAndDropModifierNode, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(H h0, kotlin.coroutines.d d0) {
                return ((androidx.compose.foundation.draganddrop.DragAndDropSourceNode.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((H)object0), ((kotlin.coroutines.d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.compose.foundation.draganddrop.a a0 = new androidx.compose.foundation.draganddrop.a(((H)this.L$0), this.$dragAndDropModifierNode, DragAndDropSourceNode.this);
                        this.label = 1;
                        return DragAndDropSourceNode.this.getDragAndDropSourceHandler().invoke(a0, this) == object1 ? object1 : L.INSTANCE;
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
        }));
    }

    public final p getDragAndDropSourceHandler() {
        return this.r;
    }

    public final l getDrawDragDecoration() {
        return this.q;
    }

    @Override  // androidx.compose.ui.node.F
    public void onPlaced(N n0) {
        F.super.onPlaced(n0);
    }

    @Override  // androidx.compose.ui.node.F
    public void onRemeasured-ozmzZPI(long v) {
    }

    public final void setDragAndDropSourceHandler(p p0) {
        this.r = p0;
    }

    public final void setDrawDragDecoration(l l0) {
        this.q = l0;
    }
}


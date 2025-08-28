package androidx.compose.foundation.relocation;

import O.l;
import U7.p;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.F;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.k;
import androidx.compose.ui.v;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.z;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public final class BringIntoViewResponderNode extends v implements a, F, k1 {
    public static final int $stable;
    public static final h TraverseKey;
    public g o;
    public boolean p;

    static {
        BringIntoViewResponderNode.TraverseKey = new h(null);
        BringIntoViewResponderNode.$stable = 8;
    }

    public BringIntoViewResponderNode(g g0) {
        super();
        this.o = g0;
    }

    public static final l access$bringChildIntoView$localRect(BringIntoViewResponderNode bringIntoViewResponderNode0, N n0, U7.a a0) {
        if(bringIntoViewResponderNode0.isAttached() && bringIntoViewResponderNode0.p) {
            N n1 = k.requireLayoutCoordinates(bringIntoViewResponderNode0);
            if(!n0.isAttached()) {
                n0 = null;
            }
            if(n0 != null) {
                l l0 = (l)a0.invoke();
                return l0 == null ? null : e.access$localRectOf(n1, n0, l0);
            }
        }
        return null;
    }

    @Override  // androidx.compose.foundation.relocation.a
    public Object bringChildIntoView(N n0, U7.a a0, d d0) {
        Object object0 = W.coroutineScope(new p(n0, a0, new U7.a(n0, a0) {
            final U7.a $boundsProvider;
            final N $childCoordinates;

            {
                BringIntoViewResponderNode.this = bringIntoViewResponderNode0;
                this.$childCoordinates = n0;
                this.$boundsProvider = a0;
                super(0);
            }

            public final l invoke() {
                l l0 = BringIntoViewResponderNode.access$bringChildIntoView$localRect(BringIntoViewResponderNode.this, this.$childCoordinates, this.$boundsProvider);
                return l0 == null ? null : ((androidx.compose.foundation.gestures.l)BringIntoViewResponderNode.this.getResponder()).calculateRectForParent(l0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, null) {
            final U7.a $boundsProvider;
            final N $childCoordinates;
            final U7.a $parentRect;
            private Object L$0;
            int label;

            {
                BringIntoViewResponderNode.this = bringIntoViewResponderNode0;
                this.$childCoordinates = n0;
                this.$boundsProvider = a0;
                this.$parentRect = a1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.relocation.BringIntoViewResponderNode.bringChildIntoView.2(BringIntoViewResponderNode.this, this.$childCoordinates, this.$boundsProvider, this.$parentRect, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.relocation.BringIntoViewResponderNode.bringChildIntoView.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                kotlinx.coroutines.l.launch$default(v0, null, null, new p(this.$childCoordinates, this.$boundsProvider, null) {
                    final U7.a $boundsProvider;
                    final N $childCoordinates;
                    int label;

                    {
                        BringIntoViewResponderNode.this = bringIntoViewResponderNode0;
                        this.$childCoordinates = n0;
                        this.$boundsProvider = a0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.relocation.BringIntoViewResponderNode.bringChildIntoView.2.1(BringIntoViewResponderNode.this, this.$childCoordinates, this.$boundsProvider, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.relocation.BringIntoViewResponderNode.bringChildIntoView.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                androidx.compose.foundation.relocation.BringIntoViewResponderNode.bringChildIntoView.2.1.1 bringIntoViewResponderNode$bringChildIntoView$2$1$10 = new U7.a(this.$childCoordinates, this.$boundsProvider) {
                                    final U7.a $boundsProvider;
                                    final N $childCoordinates;

                                    {
                                        BringIntoViewResponderNode.this = bringIntoViewResponderNode0;
                                        this.$childCoordinates = n0;
                                        this.$boundsProvider = a0;
                                        super(0, z.class, "localRect", "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
                                    }

                                    public final l invoke() {
                                        return BringIntoViewResponderNode.access$bringChildIntoView$localRect(BringIntoViewResponderNode.this, this.$childCoordinates, this.$boundsProvider);
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        return this.invoke();
                                    }
                                };
                                this.label = 1;
                                return ((androidx.compose.foundation.gestures.l)BringIntoViewResponderNode.this.getResponder()).bringChildIntoView(bringIntoViewResponderNode$bringChildIntoView$2$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                return kotlinx.coroutines.l.launch$default(v0, null, null, new p(this.$parentRect, null) {
                    final U7.a $parentRect;
                    int label;

                    {
                        BringIntoViewResponderNode.this = bringIntoViewResponderNode0;
                        this.$parentRect = a0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.relocation.BringIntoViewResponderNode.bringChildIntoView.2.2(BringIntoViewResponderNode.this, this.$parentRect, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.relocation.BringIntoViewResponderNode.bringChildIntoView.2.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                if(BringIntoViewResponderNode.this.isAttached()) {
                                    a a0 = c.findBringIntoViewParent(BringIntoViewResponderNode.this);
                                    if(a0 != null) {
                                        N n0 = k.requireLayoutCoordinates(BringIntoViewResponderNode.this);
                                        this.label = 1;
                                        if(a0.bringChildIntoView(n0, this.$parentRect, this) == object1) {
                                            return object1;
                                        }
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
                }, 3, null);
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final g getResponder() {
        return this.o;
    }

    @Override  // androidx.compose.ui.v
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override  // androidx.compose.ui.node.k1
    public Object getTraverseKey() {
        return BringIntoViewResponderNode.TraverseKey;
    }

    @Override  // androidx.compose.ui.node.F
    public void onPlaced(N n0) {
        this.p = true;
    }

    @Override  // androidx.compose.ui.node.F
    public void onRemeasured-ozmzZPI(long v) {
        F.super.onRemeasured-ozmzZPI(v);
    }

    public final void setResponder(g g0) {
        this.o = g0;
    }
}


package androidx.compose.foundation;

import O.i;
import U7.a;
import U7.q;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.o;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.pointer.T;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.semantics.w;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.W;

public final class CombinedClickableNodeImpl extends AbstractClickableNode implements z {
    public String H;
    public a I;
    public a J;

    public CombinedClickableNodeImpl(a a0, String s, a a1, a a2, o o0, Y y0, boolean z, String s1, l l0, s s2) {
        super(o0, y0, z, s1, l0, a0, null);
        this.H = s;
        this.I = a1;
        this.J = a2;
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode
    public void applyAdditionalSemantics(w w0) {
        if(this.I != null) {
            SemanticsPropertiesKt.onLongClick(w0, this.H, new a() {
                {
                    CombinedClickableNodeImpl.this = combinedClickableNodeImpl0;
                    super(0);
                }

                public final Boolean invoke() {
                    a a0 = CombinedClickableNodeImpl.this.I;
                    if(a0 != null) {
                        a0.invoke();
                    }
                    return true;
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            });
        }
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode
    public Object clickPointerInput(H h0, d d0) {
        Object object0 = TapGestureDetectorKt.detectTapGestures(h0, (!this.u || this.J == null ? null : new U7.l() {
            {
                CombinedClickableNodeImpl.this = combinedClickableNodeImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-k-4lQ0M(long v) {
                a a0 = CombinedClickableNodeImpl.this.J;
                if(a0 != null) {
                    a0.invoke();
                }
            }
        }), (!this.u || this.I == null ? null : new U7.l() {
            {
                CombinedClickableNodeImpl.this = combinedClickableNodeImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-k-4lQ0M(long v) {
                a a0 = CombinedClickableNodeImpl.this.I;
                if(a0 != null) {
                    a0.invoke();
                }
            }
        }), new q(null) {
            long J$0;
            private Object L$0;
            int label;

            {
                CombinedClickableNodeImpl.this = combinedClickableNodeImpl0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke-d-4ec7I(((androidx.compose.foundation.gestures.H)object0), ((i)object1).unbox-impl(), ((d)object2));
            }

            public final Object invoke-d-4ec7I(androidx.compose.foundation.gestures.H h0, long v, d d0) {
                androidx.compose.foundation.CombinedClickableNodeImpl.clickPointerInput.4 combinedClickableNodeImpl$clickPointerInput$40 = new androidx.compose.foundation.CombinedClickableNodeImpl.clickPointerInput.4(CombinedClickableNodeImpl.this, d0);
                combinedClickableNodeImpl$clickPointerInput$40.L$0 = h0;
                combinedClickableNodeImpl$clickPointerInput$40.J$0 = v;
                return combinedClickableNodeImpl$clickPointerInput$40.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object2;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.compose.foundation.gestures.H h0 = (androidx.compose.foundation.gestures.H)this.L$0;
                        long v = this.J$0;
                        CombinedClickableNodeImpl combinedClickableNodeImpl0 = CombinedClickableNodeImpl.this;
                        if(combinedClickableNodeImpl0.u) {
                            this.label = 1;
                            o o0 = combinedClickableNodeImpl0.q;
                            if(o0 == null) {
                                object2 = L.INSTANCE;
                            }
                            else {
                                object2 = W.coroutineScope(new AbstractClickableNode.handlePressInteraction.2.1(h0, v, o0, combinedClickableNodeImpl0, null), this);
                                if(object2 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                                    object2 = L.INSTANCE;
                                }
                            }
                            if(object2 == object1) {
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
        }, new U7.l() {
            {
                CombinedClickableNodeImpl.this = combinedClickableNodeImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-k-4lQ0M(long v) {
                CombinedClickableNodeImpl combinedClickableNodeImpl0 = CombinedClickableNodeImpl.this;
                if(combinedClickableNodeImpl0.u) {
                    combinedClickableNodeImpl0.v.invoke();
                }
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode
    public boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode, androidx.compose.foundation.z
    public boolean interceptOutOfBoundsChildEvents() {
        return super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode, androidx.compose.foundation.z
    public void onDensityChange() {
        super.onDensityChange();
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode, androidx.compose.foundation.z
    public void onViewConfigurationChange() {
        super.onViewConfigurationChange();
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode, androidx.compose.foundation.z
    public boolean sharePointerInputWithSiblings() {
        return super.sharePointerInputWithSiblings();
    }

    @Override  // androidx.compose.foundation.z
    public void update-nSzSaCc(a a0, String s, a a1, a a2, o o0, Y y0, boolean z, String s1, l l0) {
        int v1;
        if(!A.areEqual(this.H, s)) {
            this.H = s;
            g1.invalidateSemantics(this);
        }
        int v = 0;
        if((this.I == null ? 1 : 0) == (a1 == null ? 1 : 0)) {
            v1 = 0;
        }
        else {
            this.e();
            g1.invalidateSemantics(this);
            v1 = 1;
        }
        this.I = a1;
        int v2 = this.J == null ? 1 : 0;
        if(a2 == null) {
            v = 1;
        }
        if(v2 != v) {
            v1 = 1;
        }
        this.J = a2;
        int v3 = this.u == z ? v1 : 1;
        this.g(o0, y0, z, s1, l0, a0);
        if(v3 != 0) {
            T t0 = this.y;
            if(t0 != null) {
                ((SuspendingPointerInputModifierNodeImpl)t0).resetPointerInputHandler();
            }
        }
    }
}


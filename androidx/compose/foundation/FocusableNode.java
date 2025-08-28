package androidx.compose.foundation;

import U7.a;
import U7.p;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.relocation.k;
import androidx.compose.ui.focus.B;
import androidx.compose.ui.focus.D;
import androidx.compose.ui.focus.FocusRequesterModifierNodeKt;
import androidx.compose.ui.focus.G;
import androidx.compose.ui.focus.f;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.m;
import androidx.compose.ui.node.t;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class FocusableNode extends m implements B, f, f1, t {
    public static final int $stable = 8;
    public D q;
    public final K r;
    public final L s;
    public final O t;

    public FocusableNode(o o0) {
        super();
        this.r = (K)this.b(new K(o0));
        this.s = (L)this.b(new L());
        this.t = (O)this.b(new O());
        this.b(G.FocusTargetModifierNode());
    }

    @Override  // androidx.compose.ui.node.f1
    public void applySemantics(w w0) {
        SemanticsPropertiesKt.setFocused(w0, this.q != null && this.q.isFocused());
        SemanticsPropertiesKt.requestFocus$default(w0, null, new a() {
            {
                FocusableNode.this = focusableNode0;
                super(0);
            }

            public final Boolean invoke() {
                return Boolean.valueOf(FocusRequesterModifierNodeKt.requestFocus(FocusableNode.this));
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, 1, null);
    }

    @Override  // androidx.compose.ui.v
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldClearDescendantSemantics() {
        return f1.super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldMergeDescendantSemantics() {
        return f1.super.getShouldMergeDescendantSemantics();
    }

    @Override  // androidx.compose.ui.focus.f
    public void onFocusEvent(D d0) {
        if(!A.areEqual(this.q, d0)) {
            boolean z = d0.isFocused();
            if(z) {
                l.launch$default(this.getCoroutineScope(), null, null, new p(null) {
                    int label;

                    {
                        FocusableNode.this = focusableNode0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.FocusableNode.onFocusEvent.1(FocusableNode.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.FocusableNode.onFocusEvent.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return k.scrollIntoView$default(FocusableNode.this, null, this, 1, null) == object1 ? object1 : kotlin.L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return kotlin.L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                }, 3, null);
            }
            if(this.isAttached()) {
                g1.invalidateSemantics(this);
            }
            this.r.setFocus(z);
            this.t.setFocus(z);
            this.s.setFocus(z);
            this.q = d0;
        }
    }

    @Override  // androidx.compose.ui.node.t
    public void onGloballyPositioned(N n0) {
        this.t.onGloballyPositioned(n0);
    }

    public final void update(o o0) {
        this.r.update(o0);
    }
}


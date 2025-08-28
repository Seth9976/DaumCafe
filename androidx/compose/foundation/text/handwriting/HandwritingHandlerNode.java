package androidx.compose.foundation.text.handwriting;

import U7.a;
import U7.p;
import androidx.compose.foundation.text.input.internal.r;
import androidx.compose.foundation.text.input.internal.x;
import androidx.compose.ui.focus.D;
import androidx.compose.ui.focus.f;
import androidx.compose.ui.v;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlinx.coroutines.V;

public final class HandwritingHandlerNode extends v implements f {
    public D o;
    public final l p;

    public HandwritingHandlerNode() {
        super();
        androidx.compose.foundation.text.handwriting.HandwritingHandlerNode.composeImm.2 handwritingHandlerNode$composeImm$20 = new a() {
            {
                HandwritingHandlerNode.this = handwritingHandlerNode0;
                super(0);
            }

            public final r invoke() {
                return x.ComposeInputMethodManager(androidx.compose.ui.node.l.requireView(HandwritingHandlerNode.this));
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.p = n.lazy(LazyThreadSafetyMode.NONE, handwritingHandlerNode$composeImm$20);
    }

    public static final r access$getComposeImm(HandwritingHandlerNode handwritingHandlerNode0) {
        return (r)handwritingHandlerNode0.p.getValue();
    }

    @Override  // androidx.compose.ui.focus.f
    public void onFocusEvent(D d0) {
        if(!A.areEqual(this.o, d0)) {
            this.o = d0;
            if(d0.getHasFocus()) {
                kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new p(null) {
                    int label;

                    {
                        HandwritingHandlerNode.this = handwritingHandlerNode0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.text.handwriting.HandwritingHandlerNode.onFocusEvent.1(HandwritingHandlerNode.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.text.handwriting.HandwritingHandlerNode.onFocusEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        HandwritingHandlerNode.access$getComposeImm(HandwritingHandlerNode.this).acceptStylusHandwritingDelegation();
                        return L.INSTANCE;
                    }
                }, 3, null);
            }
        }
    }
}


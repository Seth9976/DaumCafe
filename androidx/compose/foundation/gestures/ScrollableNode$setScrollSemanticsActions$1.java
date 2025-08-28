package androidx.compose.foundation.gestures;

import O.j;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "x", "", "y", "invoke", "(FF)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ScrollableNode.setScrollSemanticsActions.1 extends Lambda implements p {
    public ScrollableNode.setScrollSemanticsActions.1(ScrollableNode scrollableNode0) {
        ScrollableNode.this = scrollableNode0;
        super(2);
    }

    public final Boolean invoke(float f, float f1) {
        l.launch$default(ScrollableNode.this.getCoroutineScope(), null, null, new p(f, f1, null) {
            final float $x;
            final float $y;
            int label;

            {
                ScrollableNode.this = scrollableNode0;
                this.$x = f;
                this.$y = f1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.gestures.ScrollableNode.setScrollSemanticsActions.1.1(ScrollableNode.this, this.$x, this.$y, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.gestures.ScrollableNode.setScrollSemanticsActions.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return Q.access$semanticsScrollBy-d-4ec7I(ScrollableNode.access$getScrollingLogic$p(ScrollableNode.this), j.Offset(this.$x, this.$y), this) == object1 ? object1 : L.INSTANCE;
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
        return true;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue());
    }
}


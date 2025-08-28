package androidx.compose.material3;

import U7.p;
import Z7.B;
import androidx.compose.foundation.ScrollState;
import g0.e;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class ScrollableTabData {
    public final ScrollState a;
    public final V b;
    public Integer c;

    public ScrollableTabData(ScrollState scrollState0, V v0) {
        super();
        this.a = scrollState0;
        this.b = v0;
    }

    public final void onLaidOut(e e0, int v, List list0, int v1) {
        if(this.c == null || ((int)this.c) != v1) {
            this.c = v1;
            A2 a20 = (A2)s0.getOrNull(list0, v1);
            if(a20 != null) {
                int v2 = e0.roundToPx-0680j_4(((A2)s0.last(list0)).getRight-D9Ej5fM()) + v;
                int v3 = v2 - this.a.getMaxValue();
                int v4 = B.coerceIn(e0.roundToPx-0680j_4(a20.getLeft-D9Ej5fM()) - (v3 / 2 - e0.roundToPx-0680j_4(a20.getWidth-D9Ej5fM()) / 2), 0, B.coerceAtLeast(v2 - v3, 0));
                if(this.a.getValue() != v4) {
                    androidx.compose.material3.ScrollableTabData.onLaidOut.1.1 scrollableTabData$onLaidOut$1$10 = new p(v4, null) {
                        final int $calculatedOffset;
                        int label;

                        {
                            ScrollableTabData.this = scrollableTabData0;
                            this.$calculatedOffset = v;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new androidx.compose.material3.ScrollableTabData.onLaidOut.1.1(ScrollableTabData.this, this.$calculatedOffset, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((androidx.compose.material3.ScrollableTabData.onLaidOut.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    this.label = 1;
                                    return ScrollableTabData.this.a.animateScrollTo(this.$calculatedOffset, TabRowKt.access$getScrollableTabRowScrollSpec$p(), this) == object1 ? object1 : L.INSTANCE;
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
                    };
                    l.launch$default(this.b, null, null, scrollableTabData$onLaidOut$1$10, 3, null);
                }
            }
        }
    }
}


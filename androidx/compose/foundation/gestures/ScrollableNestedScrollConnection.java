package androidx.compose.foundation.gestures;

import O.i;
import androidx.compose.ui.input.nestedscroll.a;
import g0.J;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class ScrollableNestedScrollConnection implements a {
    public final ScrollingLogic b;
    public boolean c;

    public ScrollableNestedScrollConnection(ScrollingLogic scrollingLogic0, boolean z) {
        super();
        this.b = scrollingLogic0;
        this.c = z;
    }

    public final boolean getEnabled() {
        return this.c;
    }

    public final ScrollingLogic getScrollingLogic() {
        return this.b;
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPostFling-RZ2iAVY(long v, long v1, d d0) {
        androidx.compose.foundation.gestures.ScrollableNestedScrollConnection.onPostFling.1 scrollableNestedScrollConnection$onPostFling$10;
        if(d0 instanceof androidx.compose.foundation.gestures.ScrollableNestedScrollConnection.onPostFling.1) {
            scrollableNestedScrollConnection$onPostFling$10 = (androidx.compose.foundation.gestures.ScrollableNestedScrollConnection.onPostFling.1)d0;
            int v2 = scrollableNestedScrollConnection$onPostFling$10.label;
            if((v2 & 0x80000000) == 0) {
                scrollableNestedScrollConnection$onPostFling$10 = new ContinuationImpl(d0) {
                    long J$0;
                    int label;
                    Object result;

                    {
                        ScrollableNestedScrollConnection.this = scrollableNestedScrollConnection0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ScrollableNestedScrollConnection.this.onPostFling-RZ2iAVY(0L, 0L, this);
                    }
                };
            }
            else {
                scrollableNestedScrollConnection$onPostFling$10.label = v2 ^ 0x80000000;
            }
        }
        else {
            scrollableNestedScrollConnection$onPostFling$10 = new ContinuationImpl(d0) {
                long J$0;
                int label;
                Object result;

                {
                    ScrollableNestedScrollConnection.this = scrollableNestedScrollConnection0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ScrollableNestedScrollConnection.this.onPostFling-RZ2iAVY(0L, 0L, this);
                }
            };
        }
        Object object0 = scrollableNestedScrollConnection$onPostFling$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(scrollableNestedScrollConnection$onPostFling$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(this.c) {
                    scrollableNestedScrollConnection$onPostFling$10.J$0 = v1;
                    scrollableNestedScrollConnection$onPostFling$10.label = 1;
                    object0 = this.b.doFlingAnimation-QWom1Mo(v1, scrollableNestedScrollConnection$onPostFling$10);
                    return object0 == object1 ? object1 : J.box-impl(J.minus-AH228Gc(v1, ((J)object0).unbox-impl()));
                }
                return J.box-impl(J.Companion.getZero-9UxMQ8M());
            }
            case 1: {
                v1 = scrollableNestedScrollConnection$onPostFling$10.J$0;
                r.throwOnFailure(object0);
                return J.box-impl(J.minus-AH228Gc(v1, ((J)object0).unbox-impl()));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPostScroll-DzOQY0M(long v, long v1, int v2) {
        return this.c ? this.b.performRawScroll-MK-Hz9U(v1) : i.Companion.getZero-F1C5BW0();
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPreFling-QWom1Mo(long v, d d0) {
        return a.super.onPreFling-QWom1Mo(v, d0);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPreScroll-OzD1aCk(long v, int v1) {
        return a.super.onPreScroll-OzD1aCk(v, v1);
    }

    public final void setEnabled(boolean z) {
        this.c = z;
    }
}


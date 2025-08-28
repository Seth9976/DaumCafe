package androidx.compose.ui.input.nestedscroll;

import O.i;
import U7.a;
import g0.J;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.V;

public final class NestedScrollDispatcher {
    public static final int $stable = 8;
    public NestedScrollNode a;
    public a b;
    public V c;

    public NestedScrollDispatcher() {
        super();
        this.b = new a() {
            {
                NestedScrollDispatcher.this = nestedScrollDispatcher0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final V invoke() {
                return NestedScrollDispatcher.this.getScope$ui_release();
            }
        };
    }

    public final Object dispatchPostFling-RZ2iAVY(long v, long v1, d d0) {
        androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher.dispatchPostFling.1 nestedScrollDispatcher$dispatchPostFling$10;
        if(d0 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher.dispatchPostFling.1) {
            nestedScrollDispatcher$dispatchPostFling$10 = (androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher.dispatchPostFling.1)d0;
            int v2 = nestedScrollDispatcher$dispatchPostFling$10.label;
            if((v2 & 0x80000000) == 0) {
                nestedScrollDispatcher$dispatchPostFling$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        NestedScrollDispatcher.this = nestedScrollDispatcher0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return NestedScrollDispatcher.this.dispatchPostFling-RZ2iAVY(0L, 0L, this);
                    }
                };
            }
            else {
                nestedScrollDispatcher$dispatchPostFling$10.label = v2 ^ 0x80000000;
            }
        }
        else {
            nestedScrollDispatcher$dispatchPostFling$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    NestedScrollDispatcher.this = nestedScrollDispatcher0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return NestedScrollDispatcher.this.dispatchPostFling-RZ2iAVY(0L, 0L, this);
                }
            };
        }
        Object object0 = nestedScrollDispatcher$dispatchPostFling$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(nestedScrollDispatcher$dispatchPostFling$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                androidx.compose.ui.input.nestedscroll.a a0 = this.getParent$ui_release();
                if(a0 != null) {
                    nestedScrollDispatcher$dispatchPostFling$10.label = 1;
                    object0 = a0.onPostFling-RZ2iAVY(v, v1, nestedScrollDispatcher$dispatchPostFling$10);
                    return object0 == object1 ? object1 : J.box-impl(((J)object0).unbox-impl());
                }
                return J.box-impl(J.Companion.getZero-9UxMQ8M());
            }
            case 1: {
                r.throwOnFailure(object0);
                return J.box-impl(((J)object0).unbox-impl());
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final long dispatchPostScroll-DzOQY0M(long v, long v1, int v2) {
        androidx.compose.ui.input.nestedscroll.a a0 = this.getParent$ui_release();
        return a0 == null ? i.Companion.getZero-F1C5BW0() : a0.onPostScroll-DzOQY0M(v, v1, v2);
    }

    public final Object dispatchPreFling-QWom1Mo(long v, d d0) {
        androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher.dispatchPreFling.1 nestedScrollDispatcher$dispatchPreFling$10;
        if(d0 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher.dispatchPreFling.1) {
            nestedScrollDispatcher$dispatchPreFling$10 = (androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher.dispatchPreFling.1)d0;
            int v1 = nestedScrollDispatcher$dispatchPreFling$10.label;
            if((v1 & 0x80000000) == 0) {
                nestedScrollDispatcher$dispatchPreFling$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        NestedScrollDispatcher.this = nestedScrollDispatcher0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return NestedScrollDispatcher.this.dispatchPreFling-QWom1Mo(0L, this);
                    }
                };
            }
            else {
                nestedScrollDispatcher$dispatchPreFling$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            nestedScrollDispatcher$dispatchPreFling$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    NestedScrollDispatcher.this = nestedScrollDispatcher0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return NestedScrollDispatcher.this.dispatchPreFling-QWom1Mo(0L, this);
                }
            };
        }
        Object object0 = nestedScrollDispatcher$dispatchPreFling$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(nestedScrollDispatcher$dispatchPreFling$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                androidx.compose.ui.input.nestedscroll.a a0 = this.getParent$ui_release();
                if(a0 != null) {
                    nestedScrollDispatcher$dispatchPreFling$10.label = 1;
                    object0 = a0.onPreFling-QWom1Mo(v, nestedScrollDispatcher$dispatchPreFling$10);
                    return object0 == object1 ? object1 : J.box-impl(((J)object0).unbox-impl());
                }
                return J.box-impl(J.Companion.getZero-9UxMQ8M());
            }
            case 1: {
                r.throwOnFailure(object0);
                return J.box-impl(((J)object0).unbox-impl());
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final long dispatchPreScroll-OzD1aCk(long v, int v1) {
        androidx.compose.ui.input.nestedscroll.a a0 = this.getParent$ui_release();
        return a0 == null ? i.Companion.getZero-F1C5BW0() : a0.onPreScroll-OzD1aCk(v, v1);
    }

    public final a getCalculateNestedScrollScope$ui_release() {
        return this.b;
    }

    public final V getCoroutineScope() {
        V v0 = (V)this.b.invoke();
        if(v0 == null) {
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        return v0;
    }

    public final NestedScrollNode getNestedScrollNode$ui_release() {
        return this.a;
    }

    public final androidx.compose.ui.input.nestedscroll.a getParent$ui_release() {
        NestedScrollNode nestedScrollNode0 = this.a;
        return nestedScrollNode0 != null ? nestedScrollNode0.getParentNestedScrollNode$ui_release() : null;
    }

    public final V getScope$ui_release() {
        return this.c;
    }

    public final void setCalculateNestedScrollScope$ui_release(a a0) {
        this.b = a0;
    }

    public final void setNestedScrollNode$ui_release(NestedScrollNode nestedScrollNode0) {
        this.a = nestedScrollNode0;
    }

    public final void setScope$ui_release(V v0) {
        this.c = v0;
    }
}


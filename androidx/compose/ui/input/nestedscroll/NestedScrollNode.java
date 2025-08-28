package androidx.compose.ui.input.nestedscroll;

import O.i;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.l1;
import androidx.compose.ui.v;
import g0.J;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;

public final class NestedScrollNode extends v implements a, k1 {
    public static final int $stable = 8;
    public a o;
    public NestedScrollDispatcher p;
    public final String q;

    public NestedScrollNode(a a0, NestedScrollDispatcher nestedScrollDispatcher0) {
        super();
        this.o = a0;
        if(nestedScrollDispatcher0 == null) {
            nestedScrollDispatcher0 = new NestedScrollDispatcher();
        }
        this.p = nestedScrollDispatcher0;
        this.q = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    public static final V access$getNestedCoroutineScope(NestedScrollNode nestedScrollNode0) {
        return nestedScrollNode0.b();
    }

    public final V b() {
        V v0;
        NestedScrollNode nestedScrollNode0 = this.getParentNestedScrollNode$ui_release();
        if(nestedScrollNode0 != null) {
            v0 = nestedScrollNode0.b();
            if(v0 == null) {
                goto label_4;
            }
            return v0;
        }
    label_4:
        v0 = this.p.getScope$ui_release();
        if(v0 == null) {
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        return v0;
    }

    public final a getConnection() {
        return this.o;
    }

    // 去混淆评级： 低(20)
    public final NestedScrollNode getParentNestedScrollNode$ui_release() {
        return this.isAttached() ? ((NestedScrollNode)l1.findNearestAncestor(this)) : null;
    }

    @Override  // androidx.compose.ui.node.k1
    public Object getTraverseKey() {
        return this.q;
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        this.p.setNestedScrollNode$ui_release(this);
        this.p.setCalculateNestedScrollScope$ui_release(new NestedScrollNode.updateDispatcherFields.1(this));
        this.p.setScope$ui_release(this.getCoroutineScope());
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        if(this.p.getNestedScrollNode$ui_release() == this) {
            this.p.setNestedScrollNode$ui_release(null);
        }
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPostFling-RZ2iAVY(long v, long v1, d d0) {
        NestedScrollNode nestedScrollNode0;
        long v5;
        long v4;
        androidx.compose.ui.input.nestedscroll.NestedScrollNode.onPostFling.1 nestedScrollNode$onPostFling$10;
        if(d0 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollNode.onPostFling.1) {
            nestedScrollNode$onPostFling$10 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode.onPostFling.1)d0;
            int v2 = nestedScrollNode$onPostFling$10.label;
            if((v2 & 0x80000000) == 0) {
                nestedScrollNode$onPostFling$10 = new ContinuationImpl(d0) {
                    long J$0;
                    long J$1;
                    Object L$0;
                    int label;
                    Object result;

                    {
                        NestedScrollNode.this = nestedScrollNode0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return NestedScrollNode.this.onPostFling-RZ2iAVY(0L, 0L, this);
                    }
                };
            }
            else {
                nestedScrollNode$onPostFling$10.label = v2 ^ 0x80000000;
            }
        }
        else {
            nestedScrollNode$onPostFling$10 = new ContinuationImpl(d0) {
                long J$0;
                long J$1;
                Object L$0;
                int label;
                Object result;

                {
                    NestedScrollNode.this = nestedScrollNode0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return NestedScrollNode.this.onPostFling-RZ2iAVY(0L, 0L, this);
                }
            };
        }
        Object object0 = nestedScrollNode$onPostFling$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(nestedScrollNode$onPostFling$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                nestedScrollNode$onPostFling$10.L$0 = this;
                v4 = v;
                nestedScrollNode$onPostFling$10.J$0 = v4;
                v5 = v1;
                nestedScrollNode$onPostFling$10.J$1 = v5;
                nestedScrollNode$onPostFling$10.label = 1;
                object0 = this.o.onPostFling-RZ2iAVY(v, v1, nestedScrollNode$onPostFling$10);
                if(object0 == object1) {
                    return object1;
                }
                nestedScrollNode0 = this;
                break;
            }
            case 1: {
                long v6 = nestedScrollNode$onPostFling$10.J$1;
                long v7 = nestedScrollNode$onPostFling$10.J$0;
                nestedScrollNode0 = (NestedScrollNode)nestedScrollNode$onPostFling$10.L$0;
                r.throwOnFailure(object0);
                v5 = v6;
                v4 = v7;
                break;
            }
            case 2: {
                long v3 = nestedScrollNode$onPostFling$10.J$0;
                r.throwOnFailure(object0);
                return J.box-impl(J.plus-AH228Gc(v3, ((J)object0).unbox-impl()));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        long v8 = ((J)object0).unbox-impl();
        NestedScrollNode nestedScrollNode1 = nestedScrollNode0.isAttached() ? nestedScrollNode0.getParentNestedScrollNode$ui_release() : null;
        if(nestedScrollNode1 != null) {
            nestedScrollNode$onPostFling$10.L$0 = null;
            nestedScrollNode$onPostFling$10.J$0 = v8;
            nestedScrollNode$onPostFling$10.label = 2;
            object0 = nestedScrollNode1.onPostFling-RZ2iAVY(J.plus-AH228Gc(v4, v8), J.minus-AH228Gc(v5, v8), nestedScrollNode$onPostFling$10);
            return object0 == object1 ? object1 : J.box-impl(J.plus-AH228Gc(v8, ((J)object0).unbox-impl()));
        }
        return J.box-impl(J.plus-AH228Gc(v8, J.Companion.getZero-9UxMQ8M()));
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPostScroll-DzOQY0M(long v, long v1, int v2) {
        long v3 = this.o.onPostScroll-DzOQY0M(v, v1, v2);
        NestedScrollNode nestedScrollNode0 = this.isAttached() ? this.getParentNestedScrollNode$ui_release() : null;
        return nestedScrollNode0 == null ? i.plus-MK-Hz9U(v3, i.Companion.getZero-F1C5BW0()) : i.plus-MK-Hz9U(v3, nestedScrollNode0.onPostScroll-DzOQY0M(i.plus-MK-Hz9U(v, v3), i.minus-MK-Hz9U(v1, v3), v2));
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPreFling-QWom1Mo(long v, d d0) {
        long v3;
        NestedScrollNode nestedScrollNode1;
        androidx.compose.ui.input.nestedscroll.NestedScrollNode.onPreFling.1 nestedScrollNode$onPreFling$10;
        if(d0 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollNode.onPreFling.1) {
            nestedScrollNode$onPreFling$10 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode.onPreFling.1)d0;
            int v1 = nestedScrollNode$onPreFling$10.label;
            if((v1 & 0x80000000) == 0) {
                nestedScrollNode$onPreFling$10 = new ContinuationImpl(d0) {
                    long J$0;
                    Object L$0;
                    int label;
                    Object result;

                    {
                        NestedScrollNode.this = nestedScrollNode0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return NestedScrollNode.this.onPreFling-QWom1Mo(0L, this);
                    }
                };
            }
            else {
                nestedScrollNode$onPreFling$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            nestedScrollNode$onPreFling$10 = new ContinuationImpl(d0) {
                long J$0;
                Object L$0;
                int label;
                Object result;

                {
                    NestedScrollNode.this = nestedScrollNode0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return NestedScrollNode.this.onPreFling-QWom1Mo(0L, this);
                }
            };
        }
        Object object0 = nestedScrollNode$onPreFling$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(nestedScrollNode$onPreFling$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                NestedScrollNode nestedScrollNode0 = this.isAttached() ? this.getParentNestedScrollNode$ui_release() : null;
                if(nestedScrollNode0 == null) {
                    v3 = J.Companion.getZero-9UxMQ8M();
                    nestedScrollNode1 = this;
                }
                else {
                    nestedScrollNode$onPreFling$10.L$0 = this;
                    nestedScrollNode$onPreFling$10.J$0 = v;
                    nestedScrollNode$onPreFling$10.label = 1;
                    object0 = nestedScrollNode0.onPreFling-QWom1Mo(v, nestedScrollNode$onPreFling$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    nestedScrollNode1 = this;
                    v3 = ((J)object0).unbox-impl();
                }
                break;
            }
            case 1: {
                v = nestedScrollNode$onPreFling$10.J$0;
                nestedScrollNode1 = (NestedScrollNode)nestedScrollNode$onPreFling$10.L$0;
                r.throwOnFailure(object0);
                v3 = ((J)object0).unbox-impl();
                break;
            }
            case 2: {
                long v2 = nestedScrollNode$onPreFling$10.J$0;
                r.throwOnFailure(object0);
                return J.box-impl(J.plus-AH228Gc(v2, ((J)object0).unbox-impl()));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        nestedScrollNode$onPreFling$10.L$0 = null;
        nestedScrollNode$onPreFling$10.J$0 = v3;
        nestedScrollNode$onPreFling$10.label = 2;
        object0 = nestedScrollNode1.o.onPreFling-QWom1Mo(J.minus-AH228Gc(v, v3), nestedScrollNode$onPreFling$10);
        return object0 == object1 ? object1 : J.box-impl(J.plus-AH228Gc(v3, ((J)object0).unbox-impl()));
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPreScroll-OzD1aCk(long v, int v1) {
        long v2;
        NestedScrollNode nestedScrollNode0 = this.isAttached() ? this.getParentNestedScrollNode$ui_release() : null;
        if(nestedScrollNode0 != null) {
            v2 = nestedScrollNode0.onPreScroll-OzD1aCk(v, v1);
            return i.plus-MK-Hz9U(v2, this.o.onPreScroll-OzD1aCk(i.minus-MK-Hz9U(v, v2), v1));
        }
        v2 = i.Companion.getZero-F1C5BW0();
        return i.plus-MK-Hz9U(v2, this.o.onPreScroll-OzD1aCk(i.minus-MK-Hz9U(v, v2), v1));
    }

    public final void setConnection(a a0) {
        this.o = a0;
    }

    public final void updateNode$ui_release(a a0, NestedScrollDispatcher nestedScrollDispatcher0) {
        this.o = a0;
        if(this.p.getNestedScrollNode$ui_release() == this) {
            this.p.setNestedScrollNode$ui_release(null);
        }
        if(nestedScrollDispatcher0 == null) {
            this.p = new NestedScrollDispatcher();
        }
        else if(!A.areEqual(nestedScrollDispatcher0, this.p)) {
            this.p = nestedScrollDispatcher0;
        }
        if(this.isAttached()) {
            this.p.setNestedScrollNode$ui_release(this);
            this.p.setCalculateNestedScrollScope$ui_release(new NestedScrollNode.updateDispatcherFields.1(this));
            this.p.setScope$ui_release(this.getCoroutineScope());
        }
    }
}


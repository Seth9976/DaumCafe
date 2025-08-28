package androidx.compose.material3;

import O.i;
import O.j;
import androidx.compose.ui.input.nestedscroll.a;
import g0.J;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class ExitUntilCollapsedScrollBehavior.nestedScrollConnection.1 implements a {
    public final ExitUntilCollapsedScrollBehavior b;

    public ExitUntilCollapsedScrollBehavior.nestedScrollConnection.1(ExitUntilCollapsedScrollBehavior exitUntilCollapsedScrollBehavior0) {
        super();
        this.b = exitUntilCollapsedScrollBehavior0;
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPostFling-RZ2iAVY(long v, long v1, d d0) {
        ExitUntilCollapsedScrollBehavior.nestedScrollConnection.1 exitUntilCollapsedScrollBehavior$nestedScrollConnection$10;
        androidx.compose.material3.ExitUntilCollapsedScrollBehavior.nestedScrollConnection.1.onPostFling.1 exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10;
        if(d0 instanceof androidx.compose.material3.ExitUntilCollapsedScrollBehavior.nestedScrollConnection.1.onPostFling.1) {
            exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10 = (androidx.compose.material3.ExitUntilCollapsedScrollBehavior.nestedScrollConnection.1.onPostFling.1)d0;
            int v2 = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10.label;
            if((v2 & 0x80000000) == 0) {
                exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10 = new ContinuationImpl(d0) {
                    long J$0;
                    Object L$0;
                    int label;
                    Object result;

                    {
                        ExitUntilCollapsedScrollBehavior.nestedScrollConnection.1.this = exitUntilCollapsedScrollBehavior$nestedScrollConnection$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ExitUntilCollapsedScrollBehavior.nestedScrollConnection.1.this.onPostFling-RZ2iAVY(0L, 0L, this);
                    }
                };
            }
            else {
                exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10.label = v2 ^ 0x80000000;
            }
        }
        else {
            exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10 = new ContinuationImpl(d0) {
                long J$0;
                Object L$0;
                int label;
                Object result;

                {
                    ExitUntilCollapsedScrollBehavior.nestedScrollConnection.1.this = exitUntilCollapsedScrollBehavior$nestedScrollConnection$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ExitUntilCollapsedScrollBehavior.nestedScrollConnection.1.this.onPostFling-RZ2iAVY(0L, 0L, this);
                }
            };
        }
        Object object0 = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10.L$0 = this;
                exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10.J$0 = v1;
                exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10.label = 1;
                object0 = a.super.onPostFling-RZ2iAVY(v, v1, exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10);
                if(object0 == object1) {
                    return object1;
                }
                exitUntilCollapsedScrollBehavior$nestedScrollConnection$10 = this;
                break;
            }
            case 1: {
                v1 = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10.J$0;
                exitUntilCollapsedScrollBehavior$nestedScrollConnection$10 = (ExitUntilCollapsedScrollBehavior.nestedScrollConnection.1)exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                long v3 = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10.J$0;
                r.throwOnFailure(object0);
                return J.box-impl(J.plus-AH228Gc(v3, ((J)object0).unbox-impl()));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        long v4 = ((J)object0).unbox-impl();
        exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10.L$0 = null;
        exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10.J$0 = v4;
        exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10.label = 2;
        object0 = AppBarKt.access$settleAppBar(exitUntilCollapsedScrollBehavior$nestedScrollConnection$10.b.getState(), J.getY-impl(v1), exitUntilCollapsedScrollBehavior$nestedScrollConnection$10.b.getFlingAnimationSpec(), exitUntilCollapsedScrollBehavior$nestedScrollConnection$10.b.getSnapAnimationSpec(), exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$10);
        return object0 == object1 ? object1 : J.box-impl(J.plus-AH228Gc(v4, ((J)object0).unbox-impl()));
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPostScroll-DzOQY0M(long v, long v1, int v2) {
        ExitUntilCollapsedScrollBehavior exitUntilCollapsedScrollBehavior0 = this.b;
        if(!((Boolean)exitUntilCollapsedScrollBehavior0.getCanScroll().invoke()).booleanValue()) {
            return i.Companion.getZero-F1C5BW0();
        }
        W2 w20 = exitUntilCollapsedScrollBehavior0.getState();
        w20.setContentOffset(i.getY-impl(v) + w20.getContentOffset());
        if(i.getY-impl(v1) >= 0.0f && i.getY-impl(v) >= 0.0f) {
            if(i.getY-impl(v) == 0.0f && i.getY-impl(v1) > 0.0f) {
                exitUntilCollapsedScrollBehavior0.getState().setContentOffset(0.0f);
            }
            if(i.getY-impl(v1) > 0.0f) {
                float f = exitUntilCollapsedScrollBehavior0.getState().getHeightOffset();
                exitUntilCollapsedScrollBehavior0.getState().setHeightOffset(i.getY-impl(v1) + exitUntilCollapsedScrollBehavior0.getState().getHeightOffset());
                return j.Offset(0.0f, exitUntilCollapsedScrollBehavior0.getState().getHeightOffset() - f);
            }
            return i.Companion.getZero-F1C5BW0();
        }
        float f1 = exitUntilCollapsedScrollBehavior0.getState().getHeightOffset();
        exitUntilCollapsedScrollBehavior0.getState().setHeightOffset(i.getY-impl(v) + exitUntilCollapsedScrollBehavior0.getState().getHeightOffset());
        return j.Offset(0.0f, exitUntilCollapsedScrollBehavior0.getState().getHeightOffset() - f1);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPreFling-QWom1Mo(long v, d d0) {
        return a.super.onPreFling-QWom1Mo(v, d0);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPreScroll-OzD1aCk(long v, int v1) {
        ExitUntilCollapsedScrollBehavior exitUntilCollapsedScrollBehavior0 = this.b;
        if(((Boolean)exitUntilCollapsedScrollBehavior0.getCanScroll().invoke()).booleanValue() && i.getY-impl(v) <= 0.0f) {
            float f = exitUntilCollapsedScrollBehavior0.getState().getHeightOffset();
            exitUntilCollapsedScrollBehavior0.getState().setHeightOffset(i.getY-impl(v) + exitUntilCollapsedScrollBehavior0.getState().getHeightOffset());
            return f == exitUntilCollapsedScrollBehavior0.getState().getHeightOffset() ? i.Companion.getZero-F1C5BW0() : i.copy-dBAh8RU$default(v, 0.0f, 0.0f, 2, null);
        }
        return i.Companion.getZero-F1C5BW0();
    }
}


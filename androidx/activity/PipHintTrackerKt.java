package androidx.activity;

import U7.p;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View.OnLayoutChangeListener;
import android.view.View;
import android.view.ViewTreeObserver.OnScrollChangedListener;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.j;

public abstract class PipHintTrackerKt {
    public static final Rect access$trackPipAnimationHintView$positionInWindow(View view0) {
        Rect rect0 = new Rect();
        view0.getGlobalVisibleRect(rect0);
        return rect0;
    }

    public static final Object trackPipAnimationHintView(Activity activity0, View view0, d d0) {
        Object object0 = j.callbackFlow(new p(view0, null) {
            final View $view;
            private Object L$0;
            int label;

            {
                this.$view = view0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.activity.PipHintTrackerKt.trackPipAnimationHintView.flow.1(this.$view, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((androidx.activity.PipHintTrackerKt.trackPipAnimationHintView.flow.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y0 = (y)this.L$0;
                        S s0 = new S(y0);
                        T t0 = new T(y0, this.$view);
                        U u0 = new U(y0, this.$view, t0, s0);
                        if(this.$view.isAttachedToWindow()) {
                            y0.trySend-JP2dKIU(PipHintTrackerKt.access$trackPipAnimationHintView$positionInWindow(this.$view));
                            this.$view.getViewTreeObserver().addOnScrollChangedListener(t0);
                            this.$view.addOnLayoutChangeListener(s0);
                        }
                        this.$view.addOnAttachStateChangeListener(u0);
                        androidx.activity.PipHintTrackerKt.trackPipAnimationHintView.flow.1.1 pipHintTrackerKt$trackPipAnimationHintView$flow$1$10 = new U7.a(t0, s0, u0) {
                            final U $attachStateChangeListener;
                            final View.OnLayoutChangeListener $layoutChangeListener;
                            final ViewTreeObserver.OnScrollChangedListener $scrollChangeListener;
                            final View $view;

                            {
                                this.$view = view0;
                                this.$scrollChangeListener = viewTreeObserver$OnScrollChangedListener0;
                                this.$layoutChangeListener = view$OnLayoutChangeListener0;
                                this.$attachStateChangeListener = u0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                this.$view.getViewTreeObserver().removeOnScrollChangedListener(this.$scrollChangeListener);
                                this.$view.removeOnLayoutChangeListener(this.$layoutChangeListener);
                                this.$view.removeOnAttachStateChangeListener(this.$attachStateChangeListener);
                            }
                        };
                        this.label = 1;
                        return ProduceKt.awaitClose(y0, pipHintTrackerKt$trackPipAnimationHintView$flow$1$10, this) == object1 ? object1 : L.INSTANCE;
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

            private static final void invokeSuspend$lambda$0(y y0, View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
                if(v != v4 || v2 != v6 || v1 != v5 || v3 != v7) {
                    A.checkNotNullExpressionValue(view0, "v");
                    y0.trySend-JP2dKIU(PipHintTrackerKt.access$trackPipAnimationHintView$positionInWindow(view0));
                }
            }

            private static final void invokeSuspend$lambda$1(y y0, View view0) {
                y0.trySend-JP2dKIU(PipHintTrackerKt.access$trackPipAnimationHintView$positionInWindow(view0));
            }
        }).collect(new Q(activity0), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}


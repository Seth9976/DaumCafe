package androidx.compose.ui.scrollcapture;

import O.i;
import O.j;
import Q1.s;
import U7.p;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.f1;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.m;
import androidx.compose.ui.semantics.u;
import g0.x;
import java.util.function.Consumer;
import kotlin.L;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.l;

public final class ComposeScrollCaptureCallback implements ScrollCaptureCallback {
    public static final int $stable = 8;
    public final SemanticsNode a;
    public final x b;
    public final a c;
    public final V d;
    public final e e;

    public ComposeScrollCaptureCallback(SemanticsNode semanticsNode0, x x0, V v0, a a0) {
        super();
        this.a = semanticsNode0;
        this.b = x0;
        this.c = a0;
        this.d = W.plus(v0, d.INSTANCE);
        this.e = new e(x0.getHeight(), new p(null) {
            float F$0;
            boolean Z$0;
            int label;

            {
                ComposeScrollCaptureCallback.this = composeScrollCaptureCallback0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.scrollTracker.1(ComposeScrollCaptureCallback.this, d0);
                d1.F$0 = ((Number)object0).floatValue();
                return d1;
            }

            public final Object invoke(float f, kotlin.coroutines.d d0) {
                return ((androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.scrollTracker.1)this.create(f, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).floatValue(), ((kotlin.coroutines.d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                boolean z1;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        float f = this.F$0;
                        p p0 = g.getScrollCaptureScrollByAction(ComposeScrollCaptureCallback.access$getNode$p(ComposeScrollCaptureCallback.this));
                        if(p0 == null) {
                            throw androidx.compose.ui.contentcapture.a.y("Required value was null.");
                        }
                        boolean z = ((m)ComposeScrollCaptureCallback.access$getNode$p(ComposeScrollCaptureCallback.this).getUnmergedConfig$ui_release().get(u.INSTANCE.getVerticalScrollAxisRange())).getReverseScrolling();
                        if(z) {
                            f = -f;
                        }
                        i i0 = i.box-impl(j.Offset(0.0f, f));
                        this.Z$0 = z;
                        this.label = 1;
                        object0 = p0.invoke(i0, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        z1 = z;
                        break;
                    }
                    case 1: {
                        z1 = this.Z$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                float f1 = i.getY-impl(((i)object0).unbox-impl());
                if(z1) {
                    f1 = -f1;
                }
                return O7.a.boxFloat(f1);
            }
        });
    }

    public static final SemanticsNode access$getNode$p(ComposeScrollCaptureCallback composeScrollCaptureCallback0) {
        return composeScrollCaptureCallback0.a;
    }

    public static final Object access$onScrollCaptureImageRequest(ComposeScrollCaptureCallback composeScrollCaptureCallback0, ScrollCaptureSession scrollCaptureSession0, x x0, kotlin.coroutines.d d0) {
        int v6;
        ScrollCaptureSession scrollCaptureSession2;
        int v5;
        ComposeScrollCaptureCallback composeScrollCaptureCallback2;
        x x1;
        int v2;
        int v1;
        ComposeScrollCaptureCallback.onScrollCaptureImageRequest.2 composeScrollCaptureCallback$onScrollCaptureImageRequest$20;
        composeScrollCaptureCallback0.getClass();
        if(d0 instanceof ComposeScrollCaptureCallback.onScrollCaptureImageRequest.2) {
            composeScrollCaptureCallback$onScrollCaptureImageRequest$20 = (ComposeScrollCaptureCallback.onScrollCaptureImageRequest.2)d0;
            int v = composeScrollCaptureCallback$onScrollCaptureImageRequest$20.label;
            if((v & 0x80000000) == 0) {
                composeScrollCaptureCallback$onScrollCaptureImageRequest$20 = new ComposeScrollCaptureCallback.onScrollCaptureImageRequest.2(composeScrollCaptureCallback0, d0);
            }
            else {
                composeScrollCaptureCallback$onScrollCaptureImageRequest$20.label = v ^ 0x80000000;
            }
        }
        else {
            composeScrollCaptureCallback$onScrollCaptureImageRequest$20 = new ComposeScrollCaptureCallback.onScrollCaptureImageRequest.2(composeScrollCaptureCallback0, d0);
        }
        Object object0 = composeScrollCaptureCallback$onScrollCaptureImageRequest$20.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(composeScrollCaptureCallback$onScrollCaptureImageRequest$20.label) {
            case 0: {
                r.throwOnFailure(object0);
                v1 = x0.getTop();
                v2 = x0.getBottom();
                composeScrollCaptureCallback$onScrollCaptureImageRequest$20.L$0 = composeScrollCaptureCallback0;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$20.L$1 = scrollCaptureSession0;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$20.L$2 = x0;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$20.I$0 = v1;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$20.I$1 = v2;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$20.label = 1;
                if(composeScrollCaptureCallback0.e.scrollRangeIntoView(v1, v2, composeScrollCaptureCallback$onScrollCaptureImageRequest$20) != object1) {
                    goto label_35;
                }
                return object1;
            }
            case 1: {
                int v3 = composeScrollCaptureCallback$onScrollCaptureImageRequest$20.I$1;
                int v4 = composeScrollCaptureCallback$onScrollCaptureImageRequest$20.I$0;
                x0 = (x)composeScrollCaptureCallback$onScrollCaptureImageRequest$20.L$2;
                ScrollCaptureSession scrollCaptureSession1 = (ScrollCaptureSession)composeScrollCaptureCallback$onScrollCaptureImageRequest$20.L$1;
                ComposeScrollCaptureCallback composeScrollCaptureCallback1 = (ComposeScrollCaptureCallback)composeScrollCaptureCallback$onScrollCaptureImageRequest$20.L$0;
                r.throwOnFailure(object0);
                v1 = v4;
                scrollCaptureSession0 = scrollCaptureSession1;
                v2 = v3;
                composeScrollCaptureCallback0 = composeScrollCaptureCallback1;
            label_35:
                composeScrollCaptureCallback$onScrollCaptureImageRequest$20.L$0 = composeScrollCaptureCallback0;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$20.L$1 = scrollCaptureSession0;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$20.L$2 = x0;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$20.I$0 = v1;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$20.I$1 = v2;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$20.label = 2;
                if(MonotonicFrameClockKt.withFrameNanos(ComposeScrollCaptureCallback.onScrollCaptureImageRequest.3.INSTANCE, composeScrollCaptureCallback$onScrollCaptureImageRequest$20) != object1) {
                    x1 = x0;
                    composeScrollCaptureCallback2 = composeScrollCaptureCallback0;
                    v5 = v2;
                    scrollCaptureSession2 = scrollCaptureSession0;
                    v6 = v1;
                    break;
                }
                return object1;
            }
            case 2: {
                v5 = composeScrollCaptureCallback$onScrollCaptureImageRequest$20.I$1;
                v6 = composeScrollCaptureCallback$onScrollCaptureImageRequest$20.I$0;
                x x2 = (x)composeScrollCaptureCallback$onScrollCaptureImageRequest$20.L$2;
                ScrollCaptureSession scrollCaptureSession3 = (ScrollCaptureSession)composeScrollCaptureCallback$onScrollCaptureImageRequest$20.L$1;
                ComposeScrollCaptureCallback composeScrollCaptureCallback3 = (ComposeScrollCaptureCallback)composeScrollCaptureCallback$onScrollCaptureImageRequest$20.L$0;
                r.throwOnFailure(object0);
                scrollCaptureSession2 = scrollCaptureSession3;
                x1 = x2;
                composeScrollCaptureCallback2 = composeScrollCaptureCallback3;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        int v7 = composeScrollCaptureCallback2.e.mapOffsetToViewport(v6);
        int v8 = composeScrollCaptureCallback2.e.mapOffsetToViewport(v5);
        x x3 = x.copy$default(x1, 0, v7, 0, v8, 5, null);
        if(v7 == v8) {
            return x.Companion.getZero();
        }
        NodeCoordinator nodeCoordinator0 = composeScrollCaptureCallback2.a.findCoordinatorToGetBounds$ui_release();
        if(nodeCoordinator0 == null) {
            throw new IllegalStateException("Could not find coordinator for semantics node.");
        }
        Canvas canvas0 = T1.a.l(scrollCaptureSession2).lockHardwareCanvas();
        try {
            f1.m(canvas0, s.u());
            T t0 = androidx.compose.ui.graphics.e.Canvas(canvas0);
            t0.translate(-((float)x3.getLeft()), -((float)x3.getTop()));
            nodeCoordinator0.draw(t0, null);
        }
        catch(Throwable throwable0) {
            T1.a.l(scrollCaptureSession2).unlockCanvasAndPost(canvas0);
            throw throwable0;
        }
        T1.a.l(scrollCaptureSession2).unlockCanvasAndPost(canvas0);
        return x3.translate(0, W7.d.roundToInt(composeScrollCaptureCallback2.e.getScrollAmount()));
    }

    @Override  // android.view.ScrollCaptureCallback
    public void onScrollCaptureEnd(Runnable runnable0) {
        androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.onScrollCaptureEnd.1 composeScrollCaptureCallback$onScrollCaptureEnd$10 = new p(runnable0, null) {
            final Runnable $onReady;
            int label;

            {
                ComposeScrollCaptureCallback.this = composeScrollCaptureCallback0;
                this.$onReady = runnable0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.onScrollCaptureEnd.1(ComposeScrollCaptureCallback.this, this.$onReady, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.onScrollCaptureEnd.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        if(ComposeScrollCaptureCallback.this.e.scrollTo(0.0f, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                ((ScrollCapture)ComposeScrollCaptureCallback.this.c).onSessionEnded();
                this.$onReady.run();
                return L.INSTANCE;
            }
        };
        l.launch$default(this.d, e1.INSTANCE, null, composeScrollCaptureCallback$onScrollCaptureEnd$10, 2, null);
    }

    @Override  // android.view.ScrollCaptureCallback
    public void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession0, CancellationSignal cancellationSignal0, Rect rect0, Consumer consumer0) {
        androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.onScrollCaptureImageRequest.1 composeScrollCaptureCallback$onScrollCaptureImageRequest$10 = new p(scrollCaptureSession0, rect0, consumer0, null) {
            final Rect $captureArea;
            final Consumer $onComplete;
            final ScrollCaptureSession $session;
            int label;

            {
                ComposeScrollCaptureCallback.this = composeScrollCaptureCallback0;
                this.$session = scrollCaptureSession0;
                this.$captureArea = rect0;
                this.$onComplete = consumer0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.onScrollCaptureImageRequest.1(ComposeScrollCaptureCallback.this, this.$session, this.$captureArea, this.$onComplete, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.onScrollCaptureImageRequest.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        x x0 = k1.toComposeIntRect(this.$captureArea);
                        this.label = 1;
                        object0 = ComposeScrollCaptureCallback.access$onScrollCaptureImageRequest(ComposeScrollCaptureCallback.this, this.$session, x0, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                Rect rect0 = k1.toAndroidRect(((x)object0));
                this.$onComplete.accept(rect0);
                return L.INSTANCE;
            }
        };
        c.access$launchWithCancellationSignal(this.d, cancellationSignal0, composeScrollCaptureCallback$onScrollCaptureImageRequest$10);
    }

    @Override  // android.view.ScrollCaptureCallback
    public void onScrollCaptureSearch(CancellationSignal cancellationSignal0, Consumer consumer0) {
        consumer0.accept(k1.toAndroidRect(this.b));
    }

    @Override  // android.view.ScrollCaptureCallback
    public void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession0, CancellationSignal cancellationSignal0, Runnable runnable0) {
        this.e.reset();
        ((ScrollCapture)this.c).onSessionStarted();
        runnable0.run();
    }
}


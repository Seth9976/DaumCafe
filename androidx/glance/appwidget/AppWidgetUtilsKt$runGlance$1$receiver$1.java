package androidx.glance.appwidget;

import O7.f;
import U7.p;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;
import kotlin.r;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.q;
import kotlinx.coroutines.s;

public final class AppWidgetUtilsKt.runGlance.1.receiver.1 implements A {
    public final AtomicReference b;
    public final y c;

    public AppWidgetUtilsKt.runGlance.1.receiver.1(AtomicReference atomicReference0, y y0) {
        super();
        this.b = atomicReference0;
        this.c = y0;
    }

    @Override  // androidx.glance.appwidget.A
    public Object fold(Object object0, p p0) {
        return androidx.glance.appwidget.y.fold(this, object0, p0);
    }

    @Override  // androidx.glance.appwidget.A
    public k get(l l0) {
        return androidx.glance.appwidget.y.get(this, l0);
    }

    @Override  // androidx.glance.appwidget.A
    public l getKey() {
        return A.super.getKey();
    }

    @Override  // androidx.glance.appwidget.A
    public m minusKey(l l0) {
        return androidx.glance.appwidget.y.minusKey(this, l0);
    }

    @Override  // androidx.glance.appwidget.A
    public m plus(m m0) {
        return androidx.glance.appwidget.y.plus(this, m0);
    }

    @Override  // androidx.glance.appwidget.A
    public final Object provideContent(p p0, d d0) {
        androidx.glance.appwidget.AppWidgetUtilsKt.runGlance.1.receiver.1.provideContent.1 appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10;
        if(d0 instanceof androidx.glance.appwidget.AppWidgetUtilsKt.runGlance.1.receiver.1.provideContent.1) {
            appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10 = (androidx.glance.appwidget.AppWidgetUtilsKt.runGlance.1.receiver.1.provideContent.1)d0;
            int v = appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10.label;
            if((v & 0x80000000) == 0) {
                appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        AppWidgetUtilsKt.runGlance.1.receiver.1.this = appWidgetUtilsKt$runGlance$1$receiver$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AppWidgetUtilsKt.runGlance.1.receiver.1.this.provideContent(null, this);
                    }
                };
            }
            else {
                appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10.label = v ^ 0x80000000;
            }
        }
        else {
            appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    AppWidgetUtilsKt.runGlance.1.receiver.1.this = appWidgetUtilsKt$runGlance$1$receiver$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AppWidgetUtilsKt.runGlance.1.receiver.1.this.provideContent(null, this);
                }
            };
        }
        Object object0 = appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10.L$0 = p0;
                appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10.L$1 = this.b;
                y y0 = this.c;
                appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10.L$2 = y0;
                appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10.label = 1;
                s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10), 1);
                s0.initCancellability();
                s0.invokeOnCancellation(new U7.l() {
                    final y $$this$channelFlow;

                    {
                        this.$$this$channelFlow = y0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Throwable)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Throwable throwable0) {
                        this.$$this$channelFlow.trySend-JP2dKIU(null);
                    }
                });
                kotlinx.coroutines.r r0 = (kotlinx.coroutines.r)this.b.getAndSet(s0);
                if(r0 != null) {
                    q.cancel$default(r0, null, 1, null);
                }
                y0.trySend-JP2dKIU(p0);
                Object object2 = s0.getResult();
                if(object2 == a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10);
                }
                if(object2 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                y y1 = (y)appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10.L$2;
                AtomicReference atomicReference0 = (AtomicReference)appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10.L$1;
                p p1 = (p)appWidgetUtilsKt$runGlance$1$receiver$1$provideContent$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new KotlinNothingValueException();
    }
}


package net.daum.android.cafe.appwidget.popular;

import Ia.a;
import O7.i;
import U7.p;
import android.content.Context;
import androidx.glance.appwidget.GlanceAppWidgetManager;
import androidx.glance.v;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.w;
import java.util.Iterator;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.h;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B%\b\u0007\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000E\u0010\f\u001A\u00020\rH\u0096@¢\u0006\u0002\u0010\u000EJ\u000E\u0010\u000F\u001A\u00020\u0010H\u0082@¢\u0006\u0002\u0010\u000ER\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/appwidget/popular/PopularWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "popularApi", "Lnet/daum/android/cafe/activity/popular/service/PopularApi;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lnet/daum/android/cafe/activity/popular/service/PopularApi;)V", "getContext", "()Landroid/content/Context;", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWidget", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularWorker extends CoroutineWorker {
    public static final int $stable;
    public static final f Companion;
    public final Context b;
    public final a c;
    public static final String d;

    static {
        PopularWorker.Companion = new f(null);
        PopularWorker.$stable = 8;
        A.checkNotNullExpressionValue("PopularWorker", "getSimpleName(...)");
        PopularWorker.d = "PopularWorker";
    }

    public PopularWorker(Context context0, WorkerParameters workerParameters0, a a0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(workerParameters0, "workerParams");
        A.checkNotNullParameter(a0, "popularApi");
        super(context0, workerParameters0);
        this.b = context0;
        this.c = a0;
    }

    public static final Object access$updateWidget(PopularWorker popularWorker0, d d0) {
        int v1;
        Iterator iterator1;
        Iterable iterable0;
        PopularWorker.updateWidget.1 popularWorker$updateWidget$10;
        popularWorker0.getClass();
        if(d0 instanceof PopularWorker.updateWidget.1) {
            popularWorker$updateWidget$10 = (PopularWorker.updateWidget.1)d0;
            int v = popularWorker$updateWidget$10.label;
            if((v & 0x80000000) == 0) {
                popularWorker$updateWidget$10 = new PopularWorker.updateWidget.1(popularWorker0, d0);
            }
            else {
                popularWorker$updateWidget$10.label = v ^ 0x80000000;
            }
        }
        else {
            popularWorker$updateWidget$10 = new PopularWorker.updateWidget.1(popularWorker0, d0);
        }
        Object object0 = popularWorker$updateWidget$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        Context context0 = popularWorker0.b;
        switch(popularWorker$updateWidget$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                GlanceAppWidgetManager glanceAppWidgetManager0 = new GlanceAppWidgetManager(context0);
                popularWorker$updateWidget$10.label = 1;
                object0 = glanceAppWidgetManager0.getGlanceIds(PopularWidget.class, popularWorker$updateWidget$10);
                if(object0 == object1) {
                    return object1;
                }
                goto label_22;
            }
            case 1: {
                r.throwOnFailure(object0);
            label_22:
                Iterator iterator0 = ((Iterable)object0).iterator();
                iterable0 = (Iterable)object0;
                iterator1 = iterator0;
                v1 = 0;
                break;
            }
            case 2: {
                v1 = popularWorker$updateWidget$10.I$0;
                v v2 = (v)popularWorker$updateWidget$10.L$3;
                iterator1 = (Iterator)popularWorker$updateWidget$10.L$1;
                iterable0 = (Iterable)popularWorker$updateWidget$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(iterator1.hasNext()) {
            Object object2 = iterator1.next();
            PopularWidget popularWidget0 = new PopularWidget();
            popularWorker$updateWidget$10.L$0 = null;
            popularWorker$updateWidget$10.L$1 = iterator1;
            popularWorker$updateWidget$10.L$2 = null;
            popularWorker$updateWidget$10.L$3 = i.nullOutSpilledVariable(((v)object2));
            popularWorker$updateWidget$10.I$0 = v1;
            popularWorker$updateWidget$10.I$1 = 0;
            popularWorker$updateWidget$10.label = 2;
            if(popularWidget0.update(context0, ((v)object2), popularWorker$updateWidget$10) == object1) {
                return object1;
            }
            if(false) {
                break;
            }
        }
        return L.INSTANCE;
    }

    @Override  // androidx.work.CoroutineWorker
    public Object doWork(d d0) {
        net.daum.android.cafe.appwidget.popular.PopularWorker.doWork.1 popularWorker$doWork$10;
        if(d0 instanceof net.daum.android.cafe.appwidget.popular.PopularWorker.doWork.1) {
            popularWorker$doWork$10 = (net.daum.android.cafe.appwidget.popular.PopularWorker.doWork.1)d0;
            int v = popularWorker$doWork$10.label;
            if((v & 0x80000000) == 0) {
                popularWorker$doWork$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        PopularWorker.this = popularWorker0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PopularWorker.this.doWork(this);
                    }
                };
            }
            else {
                popularWorker$doWork$10.label = v ^ 0x80000000;
            }
        }
        else {
            popularWorker$doWork$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    PopularWorker.this = popularWorker0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PopularWorker.this.doWork(this);
                }
            };
        }
        Object object0 = popularWorker$doWork$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(popularWorker$doWork$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                net.daum.android.cafe.appwidget.popular.PopularWorker.doWork.2 popularWorker$doWork$20 = new p(null) {
                    int label;

                    {
                        PopularWorker.this = popularWorker0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.appwidget.popular.PopularWorker.doWork.2(PopularWorker.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.appwidget.popular.PopularWorker.doWork.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                h h0 = PopularWorker.this.c.loadArticlesListFlow();
                                PopularWorker.doWork.2.1 popularWorker$doWork$2$10 = new PopularWorker.doWork.2.1(PopularWorker.this);
                                this.label = 1;
                                return h0.collect(popularWorker$doWork$2$10, this) == object1 ? object1 : L.INSTANCE;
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
                popularWorker$doWork$10.label = 1;
                if(W.coroutineScope(popularWorker$doWork$20, popularWorker$doWork$10) == object1) {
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
        Object object2 = w.success();
        A.checkNotNullExpressionValue(object2, "success(...)");
        return object2;
    }

    public final Context getContext() {
        return this.b;
    }
}


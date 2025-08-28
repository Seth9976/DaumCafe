package net.daum.android.cafe.appwidget.trend;

import Cc.a;
import android.content.Context;
import androidx.glance.appwidget.GlanceAppWidgetKt;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.w;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.util.setting.DataStoreManager;
import net.daum.android.cafe.v5.data.model.home.HomeTrendKeywordContentDTO;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000F2\u00020\u0001:\u0001\u000FB%\b\u0007\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000E\u0010\f\u001A\u00020\rH\u0096@¢\u0006\u0002\u0010\u000ER\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/appwidget/trend/TrendWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "homeApi", "Lnet/daum/android/cafe/v5/data/network/HomeApi;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lnet/daum/android/cafe/v5/data/network/HomeApi;)V", "getContext", "()Landroid/content/Context;", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TrendWorker extends CoroutineWorker {
    public static final int $stable;
    public static final l Companion;
    public final Context b;
    public final a c;
    public static final String d;

    static {
        TrendWorker.Companion = new l(null);
        TrendWorker.$stable = 8;
        A.checkNotNullExpressionValue("TrendWorker", "getSimpleName(...)");
        TrendWorker.d = "TrendWorker";
    }

    public TrendWorker(Context context0, WorkerParameters workerParameters0, a a0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(workerParameters0, "workerParams");
        A.checkNotNullParameter(a0, "homeApi");
        super(context0, workerParameters0);
        this.b = context0;
        this.c = a0;
    }

    @Override  // androidx.work.CoroutineWorker
    public Object doWork(d d0) {
        Object object2;
        net.daum.android.cafe.appwidget.trend.TrendWorker.doWork.1 trendWorker$doWork$10;
        if(d0 instanceof net.daum.android.cafe.appwidget.trend.TrendWorker.doWork.1) {
            trendWorker$doWork$10 = (net.daum.android.cafe.appwidget.trend.TrendWorker.doWork.1)d0;
            int v = trendWorker$doWork$10.label;
            if((v & 0x80000000) == 0) {
                trendWorker$doWork$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        TrendWorker.this = trendWorker0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TrendWorker.this.doWork(this);
                    }
                };
            }
            else {
                trendWorker$doWork$10.label = v ^ 0x80000000;
            }
        }
        else {
            trendWorker$doWork$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    TrendWorker.this = trendWorker0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TrendWorker.this.doWork(this);
                }
            };
        }
        Object object0 = trendWorker$doWork$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(trendWorker$doWork$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    h h0 = this.c.getTrends();
                    trendWorker$doWork$10.label = 1;
                    object0 = j.first(h0, trendWorker$doWork$10);
                    if(object0 == object1) {
                        return object1;
                    label_19:
                        r.throwOnFailure(object0);
                    }
                    String s = new com.google.gson.d().toJson(((HomeTrendKeywordContentDTO)object0).toModel());
                    A.checkNotNullExpressionValue(s, "toJson(...)");
                    trendWorker$doWork$10.L$0 = null;
                    trendWorker$doWork$10.label = 2;
                    if(DataStoreManager.INSTANCE.put("WIDGET_TREND", s, trendWorker$doWork$10) == object1) {
                        return object1;
                    }
                    goto label_28;
                }
                catch(Exception unused_ex) {
                    break;
                }
            }
            case 1: {
                goto label_19;
            }
            case 2: {
                HomeTrendKeywordContentDTO homeTrendKeywordContentDTO0 = (HomeTrendKeywordContentDTO)trendWorker$doWork$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_28:
                    TrendWidget trendWidget0 = new TrendWidget();
                    trendWorker$doWork$10.L$0 = null;
                    trendWorker$doWork$10.label = 3;
                    if(GlanceAppWidgetKt.updateAll(trendWidget0, this.b, trendWorker$doWork$10) == object1) {
                        return object1;
                    }
                    goto label_35;
                }
                catch(Exception unused_ex) {
                    break;
                }
            }
            case 3: {
                HomeTrendKeywordContentDTO homeTrendKeywordContentDTO1 = (HomeTrendKeywordContentDTO)trendWorker$doWork$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_35:
                    object2 = w.success();
                    A.checkNotNull(object2);
                    return object2;
                }
                catch(Exception unused_ex) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        object2 = w.failure();
        A.checkNotNull(object2);
        return object2;
    }

    public final Context getContext() {
        return this.b;
    }
}


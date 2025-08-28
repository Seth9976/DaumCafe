package net.daum.android.cafe.activity.init;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.w;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.util.AppStateSender;
import net.daum.android.cafe.util.UpdateUtils;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000E\u0010\b\u001A\u00020\tH\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/activity/init/AppStateLogRequest;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "parameters", "Landroidx/work/WorkerParameters;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class AppStateLogRequest extends CoroutineWorker {
    public static final int $stable = 8;

    public AppStateLogRequest(Context context0, WorkerParameters workerParameters0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(workerParameters0, "parameters");
        super(context0, workerParameters0);
    }

    @Override  // androidx.work.CoroutineWorker
    public Object doWork(d d0) {
        net.daum.android.cafe.activity.init.AppStateLogRequest.doWork.1 appStateLogRequest$doWork$10;
        if(d0 instanceof net.daum.android.cafe.activity.init.AppStateLogRequest.doWork.1) {
            appStateLogRequest$doWork$10 = (net.daum.android.cafe.activity.init.AppStateLogRequest.doWork.1)d0;
            int v = appStateLogRequest$doWork$10.label;
            if((v & 0x80000000) == 0) {
                appStateLogRequest$doWork$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        AppStateLogRequest.this = appStateLogRequest0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AppStateLogRequest.this.doWork(this);
                    }
                };
            }
            else {
                appStateLogRequest$doWork$10.label = v ^ 0x80000000;
            }
        }
        else {
            appStateLogRequest$doWork$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    AppStateLogRequest.this = appStateLogRequest0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AppStateLogRequest.this.doWork(this);
                }
            };
        }
        Object object0 = appStateLogRequest$doWork$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(appStateLogRequest$doWork$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                appStateLogRequest$doWork$10.label = 1;
                if(UpdateUtils.INSTANCE.sendUpdateVersionNameToLog(appStateLogRequest$doWork$10) == object1) {
                    return object1;
                }
                goto label_18;
            }
            case 1: {
                r.throwOnFailure(object0);
            label_18:
                appStateLogRequest$doWork$10.label = 2;
                if(AppStateSender.INSTANCE.sendSettingsOnceADay(appStateLogRequest$doWork$10) == object1) {
                    return object1;
                }
                break;
            }
            case 2: {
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
}


package net.daum.android.cafe.push;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.w;
import com.google.firebase.messaging.FirebaseMessaging;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C;
import kotlinx.coroutines.tasks.b;
import net.daum.android.cafe.util.PushManager;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000E\u0010\b\u001A\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u000E\u0010\u000B\u001A\u00020\fH\u0082@¢\u0006\u0002\u0010\n¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/push/PushTokenRegisterWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getToken", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PushTokenRegisterWorker extends CoroutineWorker {
    public static final int $stable = 8;

    public PushTokenRegisterWorker(Context context0, WorkerParameters workerParameters0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(workerParameters0, "params");
        super(context0, workerParameters0);
    }

    public static final Object access$getToken(PushTokenRegisterWorker pushTokenRegisterWorker0, d d0) {
        pushTokenRegisterWorker0.getClass();
        kotlinx.coroutines.A a0 = C.CompletableDeferred$default(null, 1, null);
        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new b(a0, 1));
        return ((B)a0).await(d0);
    }

    @Override  // androidx.work.CoroutineWorker
    public Object doWork(d d0) {
        Object object3;
        Object object2;
        net.daum.android.cafe.push.PushTokenRegisterWorker.doWork.1 pushTokenRegisterWorker$doWork$10;
        if(d0 instanceof net.daum.android.cafe.push.PushTokenRegisterWorker.doWork.1) {
            pushTokenRegisterWorker$doWork$10 = (net.daum.android.cafe.push.PushTokenRegisterWorker.doWork.1)d0;
            int v = pushTokenRegisterWorker$doWork$10.label;
            if((v & 0x80000000) == 0) {
                pushTokenRegisterWorker$doWork$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        PushTokenRegisterWorker.this = pushTokenRegisterWorker0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PushTokenRegisterWorker.this.doWork(this);
                    }
                };
            }
            else {
                pushTokenRegisterWorker$doWork$10.label = v ^ 0x80000000;
            }
        }
        else {
            pushTokenRegisterWorker$doWork$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    PushTokenRegisterWorker.this = pushTokenRegisterWorker0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PushTokenRegisterWorker.this.doWork(this);
                }
            };
        }
        Object object0 = pushTokenRegisterWorker$doWork$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(pushTokenRegisterWorker$doWork$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    String s = this.getInputData().getString("PUSH_TOKEN");
                    if(s == null) {
                        pushTokenRegisterWorker$doWork$10.label = 1;
                        kotlinx.coroutines.A a0 = C.CompletableDeferred$default(null, 1, null);
                        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new b(a0, 1));
                        object0 = ((B)a0).await(pushTokenRegisterWorker$doWork$10);
                        if(object0 == object1) {
                            return object1;
                        label_22:
                            r.throwOnFailure(object0);
                        }
                        s = (String)object0;
                    }
                    pushTokenRegisterWorker$doWork$10.L$0 = null;
                    pushTokenRegisterWorker$doWork$10.label = 2;
                    object2 = PushManager.INSTANCE.register-gIAlu-s(s, pushTokenRegisterWorker$doWork$10);
                    if(object2 == object1) {
                        return object1;
                    }
                    goto label_32;
                }
                catch(Throwable unused_ex) {
                    break;
                }
            }
            case 1: {
                goto label_22;
            }
            case 2: {
                String s1 = (String)pushTokenRegisterWorker$doWork$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object2 = ((Result)object0).unbox-impl();
                label_32:
                    r.throwOnFailure(object2);
                    object3 = w.success();
                    A.checkNotNull(object3);
                    return object3;
                }
                catch(Throwable unused_ex) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(this.getRunAttemptCount() > this.getInputData().getInt("PUSH_TOKEN_RETRY_COUNT", 0)) {
            w.failure();
        }
        object3 = w.retry();
        A.checkNotNull(object3);
        return object3;
    }
}


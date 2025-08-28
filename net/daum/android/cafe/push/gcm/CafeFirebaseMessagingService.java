package net.daum.android.cafe.push.gcm;

import U7.p;
import androidx.work.B;
import androidx.work.BackoffPolicy;
import androidx.work.D;
import androidx.work.ExistingWorkPolicy;
import androidx.work.m;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import java.util.concurrent.TimeUnit;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.r;
import kotlin.t;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;
import net.daum.android.cafe.push.PushMessageHandler;
import net.daum.android.cafe.push.PushTokenRegisterWorker;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000FH\u0016J\u0010\u0010\u0010\u001A\u00020\r2\u0006\u0010\u0011\u001A\u00020\u0012H\u0016R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/push/gcm/CafeFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "pushMessageHandler", "Lnet/daum/android/cafe/push/PushMessageHandler;", "getPushMessageHandler", "()Lnet/daum/android/cafe/push/PushMessageHandler;", "pushMessageHandler$delegate", "Lkotlin/Lazy;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "onMessageReceived", "", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "onNewToken", "token", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeFirebaseMessagingService extends FirebaseMessagingService {
    public static final int $stable = 0;
    public static final a Companion = null;
    public static final String MESSAGE = "message";
    public final l i;
    public final V j;

    static {
        CafeFirebaseMessagingService.Companion = new a(null);
        CafeFirebaseMessagingService.$stable = 8;
    }

    public CafeFirebaseMessagingService() {
        super();
        this.i = n.lazy(new net.daum.android.cafe.activity.cafe.menu.view.a(this, 22));
        this.j = W.CoroutineScope(j0.getIO().plus(o1.SupervisorJob$default(null, 1, null)));
    }

    public static final PushMessageHandler access$getPushMessageHandler(CafeFirebaseMessagingService cafeFirebaseMessagingService0) {
        return (PushMessageHandler)cafeFirebaseMessagingService0.i.getValue();
    }

    @Override  // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage0) {
        A.checkNotNullParameter(remoteMessage0, "remoteMessage");
        net.daum.android.cafe.push.gcm.CafeFirebaseMessagingService.onMessageReceived.1 cafeFirebaseMessagingService$onMessageReceived$10 = new p(remoteMessage0, null) {
            final RemoteMessage $remoteMessage;
            int label;

            {
                CafeFirebaseMessagingService.this = cafeFirebaseMessagingService0;
                this.$remoteMessage = remoteMessage0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.push.gcm.CafeFirebaseMessagingService.onMessageReceived.1(CafeFirebaseMessagingService.this, this.$remoteMessage, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.push.gcm.CafeFirebaseMessagingService.onMessageReceived.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        PushMessageHandler pushMessageHandler0 = CafeFirebaseMessagingService.access$getPushMessageHandler(CafeFirebaseMessagingService.this);
                        Object object2 = this.$remoteMessage.getData().getOrDefault("message", "");
                        A.checkNotNullExpressionValue(object2, "getOrDefault(...)");
                        this.label = 1;
                        return PushMessageHandler.doWork$default(pushMessageHandler0, ((String)object2), 0L, this, 2, null) == object1 ? object1 : L.INSTANCE;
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
        kotlinx.coroutines.l.launch$default(this.j, null, null, cafeFirebaseMessagingService$onMessageReceived$10, 3, null);
    }

    @Override  // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String s) {
        A.checkNotNullParameter(s, "token");
        bc.a.e("onNewToken ======> %s", new Object[]{s});
        B b0 = new B(PushTokenRegisterWorker.class);
        Pair[] arr_pair = {t.to("PUSH_TOKEN_RETRY_COUNT", 10), t.to("PUSH_TOKEN", s)};
        androidx.work.l l0 = new androidx.work.l();
        for(int v = 0; v < 2; ++v) {
            Pair pair0 = arr_pair[v];
            l0.put(((String)pair0.getFirst()), pair0.getSecond());
        }
        m m0 = l0.build();
        A.checkNotNullExpressionValue(m0, "dataBuilder.build()");
        D d0 = (D)((B)((B)b0.setInputData(m0)).setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 10L, TimeUnit.MINUTES)).build();
        androidx.work.V.getInstance(this.getApplication()).enqueueUniqueWork("PushTokenRegister", ExistingWorkPolicy.REPLACE, d0);
    }
}


package net.daum.android.cafe.util.setting;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;

@d(c = "net.daum.android.cafe.util.setting.UserDataStoreManager$connectSrcToDestValueFlow$1", f = "UserDataStoreManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/util/setting/UserDataStoreManager$UserId;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class UserDataStoreManager.connectSrcToDestValueFlow.1 extends SuspendLambda implements p {
    int label;

    public UserDataStoreManager.connectSrcToDestValueFlow.1(kotlin.coroutines.d d0) {
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new UserDataStoreManager.connectSrcToDestValueFlow.1(d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((w)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(w w0, kotlin.coroutines.d d0) {
        return ((UserDataStoreManager.connectSrcToDestValueFlow.1)this.create(w0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        UserDataStoreManager.access$getFlowConnectorMap$p().replaceAll(new y(new x()));  // 初始化器: Ljava/lang/Object;-><init>()V
        return L.INSTANCE;
    }

    private static final t invokeSuspend$lambda$0(String s, t t0) {
        N0 n00 = t0.getConnectJob();
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        A.checkNotNull(s);
        return t.Companion.create(t0.getDestValueFlow(), s, t0.getDefValue());
    }

    private static final t invokeSuspend$lambda$1(p p0, Object object0, Object object1) {
        return (t)p0.invoke(object0, object1);
    }
}


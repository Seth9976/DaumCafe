package net.daum.android.cafe.util;

import A7.g;
import O8.e;
import U7.l;
import U7.p;
import Yb.f;
import androidx.room.S;
import com.google.firebase.messaging.FirebaseMessaging;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import m3.k;
import net.daum.android.cafe.activity.write.article.o;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.PushTestModel;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.repository.UserRepository;
import net.daum.android.cafe.util.setting.DataStoreManager;

public final class PushManager {
    public static final int $stable = 0;
    public static final PushManager INSTANCE = null;
    public static final String PUSH_GCM_TOKEN_PREFERENCE_KEY = "gcmTokenString";
    public static final UserRepository a;
    public static final V b;

    static {
        PushManager.INSTANCE = new PushManager();  // 初始化器: Ljava/lang/Object;-><init>()V
        PushManager.a = new UserRepository();
        PushManager.b = W.CoroutineScope(j0.getIO());
        PushManager.$stable = 8;
    }

    public static final Object access$getToken(PushManager pushManager0, d d0) {
        pushManager0.getClass();
        return DataStoreManager.INSTANCE.getString("gcmTokenString", "", d0);
    }

    public static final Object access$setToken(PushManager pushManager0, String s, d d0) {
        pushManager0.getClass();
        Object object0 = DataStoreManager.INSTANCE.put("gcmTokenString", s, d0);
        return object0 != a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public final void deleteFirebaseToken() {
        PushManager.deleteFirebaseToken$default(this, null, null, 3, null);
    }

    public final void deleteFirebaseToken(U7.a a0) {
        PushManager.deleteFirebaseToken$default(this, a0, null, 2, null);
    }

    public final void deleteFirebaseToken(U7.a a0, U7.a a1) {
        FirebaseMessaging.getInstance().deleteToken().addOnSuccessListener(new k(new S(a0, 2), 29)).addOnFailureListener(new e(a1));
    }

    public static void deleteFirebaseToken$default(PushManager pushManager0, U7.a a0, U7.a a1, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = null;
        }
        if((v & 2) != 0) {
            a1 = null;
        }
        pushManager0.deleteFirebaseToken(a0, a1);
    }

    public final Object register-gIAlu-s(String s, d d0) {
        net.daum.android.cafe.util.PushManager.register.1 pushManager$register$10;
        if(d0 instanceof net.daum.android.cafe.util.PushManager.register.1) {
            pushManager$register$10 = (net.daum.android.cafe.util.PushManager.register.1)d0;
            int v = pushManager$register$10.label;
            if((v & 0x80000000) == 0) {
                pushManager$register$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        PushManager.this = pushManager0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        Object object1 = PushManager.this.register-gIAlu-s(null, this);
                        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                    }
                };
            }
            else {
                pushManager$register$10.label = v ^ 0x80000000;
            }
        }
        else {
            pushManager$register$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    PushManager.this = pushManager0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    Object object1 = PushManager.this.register-gIAlu-s(null, this);
                    return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                }
            };
        }
        Object object0 = pushManager$register$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(pushManager$register$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                pushManager$register$10.L$0 = s;
                pushManager$register$10.label = 1;
                Object object2 = DataStoreManager.INSTANCE.put("gcmTokenString", s, pushManager$register$10);
                if(object2 != a.getCOROUTINE_SUSPENDED()) {
                    object2 = L.INSTANCE;
                }
                if(object2 == object1) {
                    return object1;
                }
                goto label_26;
            }
            case 1: {
                s = (String)pushManager$register$10.L$0;
                r.throwOnFailure(object0);
            label_26:
                pushManager$register$10.L$0 = s;
                pushManager$register$10.label = 2;
                object0 = LoginFacade.INSTANCE.awaitLoginResult(pushManager$register$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 2: {
                s = (String)pushManager$register$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 3: {
                String s1 = (String)pushManager$register$10.L$0;
                r.throwOnFailure(object0);
                return ((Result)object0).unbox-impl();
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((f)object0).isLogin()) {
            pushManager$register$10.L$0 = null;
            pushManager$register$10.label = 3;
            Object object3 = PushManager.a.register-gIAlu-s(s, pushManager$register$10);
            return object3 == object1 ? object1 : object3;
        }
        return Result.constructor-impl(r.createFailure(new Throwable("AutoLogin Failure")));
    }

    public final void registerByFirebaseMessagingInstance() {
        PushManager.registerByFirebaseMessagingInstance$default(this, null, null, 3, null);
    }

    public final void registerByFirebaseMessagingInstance(l l0) {
        A.checkNotNullParameter(l0, "onSuccess");
        PushManager.registerByFirebaseMessagingInstance$default(this, l0, null, 2, null);
    }

    public final void registerByFirebaseMessagingInstance(l l0, l l1) {
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onFailure");
        FirebaseMessaging.getInstance().getToken().addOnFailureListener(new androidx.compose.ui.graphics.colorspace.A(l1, 5)).addOnCompleteListener(new m0(l1, l0));

        @O7.d(c = "net.daum.android.cafe.util.PushManager$registerByFirebaseMessagingInstance$4$1", f = "PushManager.kt", i = {}, l = {59, 60}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.util.PushManager.registerByFirebaseMessagingInstance.4.1 extends SuspendLambda implements p {
            final l $onFailure;
            final l $onSuccess;
            final String $token;
            int label;

            public net.daum.android.cafe.util.PushManager.registerByFirebaseMessagingInstance.4.1(String s, l l0, l l1, d d0) {
                this.$token = s;
                this.$onFailure = l0;
                this.$onSuccess = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.util.PushManager.registerByFirebaseMessagingInstance.4.1(this.$token, this.$onFailure, this.$onSuccess, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.util.PushManager.registerByFirebaseMessagingInstance.4.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object2;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        A.checkNotNull(this.$token);
                        this.label = 1;
                        if(PushManager.access$setToken(PushManager.INSTANCE, this.$token, this) == object1) {
                            return object1;
                        }
                        goto label_9;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                    label_9:
                        A.checkNotNull(this.$token);
                        this.label = 2;
                        object2 = PushManager.a.register-gIAlu-s(this.$token, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        object2 = ((Result)object0).unbox-impl();
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                l l0 = this.$onSuccess;
                String s = this.$token;
                if(Result.isSuccess-impl(object2)) {
                    RequestResult requestResult0 = (RequestResult)object2;
                    A.checkNotNull(s);
                    l0.invoke(s);
                }
                l l1 = this.$onFailure;
                Throwable throwable0 = Result.exceptionOrNull-impl(object2);
                if(throwable0 != null) {
                    l1.invoke(throwable0);
                }
                return L.INSTANCE;
            }
        }

    }

    public static void registerByFirebaseMessagingInstance$default(PushManager pushManager0, l l0, l l1, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = new o(19);
        }
        if((v & 2) != 0) {
            l1 = new o(20);
        }
        pushManager0.registerByFirebaseMessagingInstance(l0, l1);
    }

    public final void sendTestPush(PushTestModel pushTestModel0, g g0, g g1) {
        A.checkNotNullParameter(pushTestModel0, "pushTestModel");
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onFailure");
        PushManager.a.pushSelfTest(pushTestModel0, g0, g1);
    }

    public final void unsubscribe(String s) {
        A.checkNotNullParameter(s, "logoutedUserId");
        if(s.length() == 0) {
            return;
        }
        net.daum.android.cafe.util.PushManager.unsubscribe.1 pushManager$unsubscribe$10 = new p(null) {
            final String $logoutedUserId;
            Object L$0;
            int label;

            {
                this.$logoutedUserId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.util.PushManager.unsubscribe.1(this.$logoutedUserId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.util.PushManager.unsubscribe.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                UserRepository userRepository1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        UserRepository userRepository0 = PushManager.a;
                        this.L$0 = userRepository0;
                        this.label = 1;
                        Object object2 = PushManager.access$getToken(PushManager.INSTANCE, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        userRepository1 = userRepository0;
                        object0 = object2;
                        break;
                    }
                    case 1: {
                        userRepository1 = (UserRepository)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                userRepository1.unsubscribe(((String)object0), this.$logoutedUserId);
                return L.INSTANCE;
            }
        };
        kotlinx.coroutines.l.launch$default(PushManager.b, null, null, pushManager$unsubscribe$10, 3, null);
    }

    public final void update() {
        net.daum.android.cafe.util.PushManager.update.1 pushManager$update$10 = new p() {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.util.PushManager.update.1(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.util.PushManager.update.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                UserRepository userRepository1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        UserRepository userRepository0 = PushManager.a;
                        this.L$0 = userRepository0;
                        this.label = 1;
                        Object object2 = PushManager.access$getToken(PushManager.INSTANCE, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        userRepository1 = userRepository0;
                        object0 = object2;
                        break;
                    }
                    case 1: {
                        userRepository1 = (UserRepository)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                userRepository1.update(((String)object0));
                return L.INSTANCE;
            }
        };
        kotlinx.coroutines.l.launch$default(PushManager.b, null, null, pushManager$update$10, 3, null);
    }
}


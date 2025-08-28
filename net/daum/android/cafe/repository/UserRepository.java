package net.daum.android.cafe.repository;

import A7.g;
import Bd.d;
import Hb.B;
import kotlin.Result;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.PushModel;
import net.daum.android.cafe.model.PushTestModel;
import net.daum.android.cafe.model.RequestResult;
import v7.N;

public final class UserRepository {
    public static final int $stable = 8;
    public final RetrofitManager a;
    public final B b;

    public UserRepository() {
        super();
        this.a = new RetrofitManager();
        this.b = v.INSTANCE.getUserApi();
    }

    public final void pushSelfTest(PushTestModel pushTestModel0, g g0, g g1) {
        A.checkNotNullParameter(pushTestModel0, "pushTestModel");
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onFailure");
        N n0 = this.b.pushSelfTest(pushTestModel0);
        this.a.subscribe(n0, g0, g1);
    }

    public static void pushSelfTest$default(UserRepository userRepository0, PushTestModel pushTestModel0, g g0, g g1, int v, Object object0) {
        if((v & 2) != 0) {
            g0 = new d(11);
        }
        if((v & 4) != 0) {
            g1 = new d(2);
        }
        userRepository0.pushSelfTest(pushTestModel0, g0, g1);
    }

    public final Object register-gIAlu-s(String s, kotlin.coroutines.d d0) {
        net.daum.android.cafe.repository.UserRepository.register.1 userRepository$register$10;
        if(d0 instanceof net.daum.android.cafe.repository.UserRepository.register.1) {
            userRepository$register$10 = (net.daum.android.cafe.repository.UserRepository.register.1)d0;
            int v = userRepository$register$10.label;
            if((v & 0x80000000) == 0) {
                userRepository$register$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        UserRepository.this = userRepository0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        Object object1 = UserRepository.this.register-gIAlu-s(null, this);
                        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                    }
                };
            }
            else {
                userRepository$register$10.label = v ^ 0x80000000;
            }
        }
        else {
            userRepository$register$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    UserRepository.this = userRepository0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    Object object1 = UserRepository.this.register-gIAlu-s(null, this);
                    return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                }
            };
        }
        Object object0 = userRepository$register$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(userRepository$register$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(s.length() == 0) {
                    return Result.constructor-impl(r.createFailure(new IllegalArgumentException("Empty token")));
                }
                try {
                    PushModel pushModel0 = PushModel.Companion.getInstance(s);
                    userRepository$register$10.L$0 = null;
                    userRepository$register$10.L$1 = null;
                    userRepository$register$10.I$0 = 0;
                    userRepository$register$10.label = 1;
                    object0 = this.b.register(pushModel0, userRepository$register$10);
                    return object0 == object1 ? object1 : Result.constructor-impl(((RequestResult)object0));
                }
                catch(Throwable throwable0) {
                    return Result.constructor-impl(r.createFailure(throwable0));
                }
            }
            case 1: {
                UserRepository userRepository0 = (UserRepository)userRepository$register$10.L$1;
                String s1 = (String)userRepository$register$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    return Result.constructor-impl(((RequestResult)object0));
                }
                catch(Throwable throwable0) {
                    return Result.constructor-impl(r.createFailure(throwable0));
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final void unsubscribe(String s, String s1) {
        A.checkNotNullParameter(s, "token");
        A.checkNotNullParameter(s1, "userId");
        PushModel pushModel0 = PushModel.Companion.getInstanceForUnregisterLastLoginUser(s, s1);
        v7.a a0 = this.b.updatePushInfo(pushModel0);
        this.a.subscribe(a0);
    }

    public final void update(String s) {
        A.checkNotNullParameter(s, "token");
        PushModel pushModel0 = PushModel.Companion.getInstance(s);
        v7.a a0 = this.b.updatePushInfo(pushModel0);
        this.a.subscribe(a0);
    }
}


package net.daum.mf.login.data.account;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import net.daum.mf.login.model.DaumLoginAccount;

public final class DaumLoginAccountRepository {
    public static final DaumLoginAccountRepository INSTANCE;

    static {
        DaumLoginAccountRepository.INSTANCE = new DaumLoginAccountRepository();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Object getLastLoginAccount(d d0) {
        return j.withContext(j0.getIO(), new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.data.account.DaumLoginAccountRepository.getLastLoginAccount.2(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.data.account.DaumLoginAccountRepository.getLastLoginAccount.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = DaumLoginAccountPreferencesDataSource.INSTANCE.getLastLoginAccount(this);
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
                return ((b)object0) == null ? null : new DaumLoginAccount(((b)object0).getLoginId(), ((b)object0).getUserId(), ((b)object0).getDaumId(), ((b)object0).getKakaoAccountId(), ((b)object0).getKakaoEmailId(), ((b)object0).getTermOfLoginValidity());
            }
        }, d0);
    }

    public final Object removeLastLoginAccount(d d0) {
        Object object0 = j.withContext(j0.getIO(), new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.data.account.DaumLoginAccountRepository.removeLastLoginAccount.2(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.data.account.DaumLoginAccountRepository.removeLastLoginAccount.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return DaumLoginAccountPreferencesDataSource.INSTANCE.clearLastLoginAccount(this) == object1 ? object1 : L.INSTANCE;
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
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object setLastLoginAccount(DaumLoginAccount daumLoginAccount0, d d0) {
        Object object0 = j.withContext(j0.getIO(), new p(null) {
            final DaumLoginAccount $account;
            int label;

            {
                this.$account = daumLoginAccount0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.data.account.DaumLoginAccountRepository.setLastLoginAccount.2(this.$account, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.data.account.DaumLoginAccountRepository.setLastLoginAccount.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        b b0 = new b(this.$account.getLoginId(), this.$account.getUserId(), this.$account.getDaumId(), this.$account.getKakaoAccountId(), this.$account.getKakaoEmailId(), this.$account.getTermOfLoginValidity$daum_login_sdk_release());
                        this.label = 1;
                        return DaumLoginAccountPreferencesDataSource.INSTANCE.setLastLoginAccount(b0, this) == object1 ? object1 : L.INSTANCE;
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
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}


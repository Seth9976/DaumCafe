package net.daum.android.cafe.util.setting;

import O7.d;
import U7.p;
import androidx.datastore.core.i;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "net.daum.android.cafe.util.setting.UserDataStoreManager$set$1", f = "UserDataStoreManager.kt", i = {}, l = {59, 60}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class UserDataStoreManager.set.1 extends SuspendLambda implements p {
    final String $userId;
    int label;

    public UserDataStoreManager.set.1(String s, kotlin.coroutines.d d0) {
        this.$userId = s;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new UserDataStoreManager.set.1(this.$userId, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((UserDataStoreManager.set.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                UserDataStoreManager userDataStoreManager0 = UserDataStoreManager.INSTANCE;
                i i0 = userDataStoreManager0.getDataStore$app_prodRelease();
                if(i0 != null) {
                    this.label = 1;
                    if(userDataStoreManager0.initDataMapForCache(i0, this) == object1) {
                        return object1;
                    }
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        UserDataStoreManager userDataStoreManager1 = UserDataStoreManager.INSTANCE;
        i i1 = userDataStoreManager1.getDataStore$app_prodRelease();
        if(i1 != null) {
            this.label = 2;
            if(UserDataStoreManager.access$migrateUserDataStore(userDataStoreManager1, i1, this.$userId, this) == object1) {
                return object1;
            }
        }
        return L.INSTANCE;
    }
}


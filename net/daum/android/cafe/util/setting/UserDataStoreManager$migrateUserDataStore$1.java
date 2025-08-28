package net.daum.android.cafe.util.setting;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.util.setting.UserDataStoreManager", f = "UserDataStoreManager.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6}, l = {78, 0x4F, 80, 83, 84, 85, 88}, m = "migrateUserDataStore", n = {"$this$migrateUserDataStore", "userId", "$this$migrateUserDataStore", "userId", "$this$migrateUserDataStore", "userId", "$this$migrateUserDataStore", "userId", "$this$migrateUserDataStore", "userId", "$this$migrateUserDataStore", "userId", "$this$migrateUserDataStore", "userId"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class UserDataStoreManager.migrateUserDataStore.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public UserDataStoreManager.migrateUserDataStore.1(UserDataStoreManager userDataStoreManager0, kotlin.coroutines.d d0) {
        UserDataStoreManager.this = userDataStoreManager0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return UserDataStoreManager.access$migrateUserDataStore(UserDataStoreManager.this, null, null, this);
    }
}


package net.daum.android.cafe.util.setting;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.util.setting.UserDataStoreManager", f = "UserDataStoreManager.kt", i = {0}, l = {99}, m = "migrateWriteAttachImage", n = {"$this$migrateWriteAttachImage"}, s = {"L$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class UserDataStoreManager.migrateWriteAttachImage.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public UserDataStoreManager.migrateWriteAttachImage.1(UserDataStoreManager userDataStoreManager0, kotlin.coroutines.d d0) {
        UserDataStoreManager.this = userDataStoreManager0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return UserDataStoreManager.access$migrateWriteAttachImage(UserDataStoreManager.this, null, this);
    }
}


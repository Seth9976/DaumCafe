package net.daum.android.cafe.activity.homemain.apphome;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.activity.homemain.apphome.AppHomeMigrationRepository", f = "AppHomeMigrationRepository.kt", i = {1, 1, 1, 2, 2, 2}, l = {0x20, 37, 40}, m = "checkMigratedAppHome", n = {"$this$checkMigratedAppHome_u24lambda_u241", "migrated", "$i$a$-runCatching-AppHomeMigrationRepository$checkMigratedAppHome$2", "migrated", "$this$checkMigratedAppHome_u24lambda_u242", "$i$a$-apply-AppHomeMigrationRepository$checkMigratedAppHome$3"}, s = {"L$0", "Z$0", "I$0", "Z$0", "Z$1", "I$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class AppHomeMigrationRepository.checkMigratedAppHome.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    boolean Z$0;
    boolean Z$1;
    int label;
    Object result;

    public AppHomeMigrationRepository.checkMigratedAppHome.1(AppHomeMigrationRepository appHomeMigrationRepository0, kotlin.coroutines.d d0) {
        AppHomeMigrationRepository.this = appHomeMigrationRepository0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return AppHomeMigrationRepository.access$checkMigratedAppHome(AppHomeMigrationRepository.this, this);
    }
}


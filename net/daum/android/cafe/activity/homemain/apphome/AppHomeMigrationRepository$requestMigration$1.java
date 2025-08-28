package net.daum.android.cafe.activity.homemain.apphome;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.activity.homemain.apphome.AppHomeMigrationRepository", f = "AppHomeMigrationRepository.kt", i = {0, 0, 0, 0}, l = {120}, m = "requestMigration", n = {"appHome", "items", "$this$requestMigration_u24lambda_u248", "$i$a$-runCatching-AppHomeMigrationRepository$requestMigration$2"}, s = {"L$0", "L$1", "L$2", "I$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class AppHomeMigrationRepository.requestMigration.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;

    public AppHomeMigrationRepository.requestMigration.1(AppHomeMigrationRepository appHomeMigrationRepository0, kotlin.coroutines.d d0) {
        AppHomeMigrationRepository.this = appHomeMigrationRepository0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return AppHomeMigrationRepository.access$requestMigration(AppHomeMigrationRepository.this, null, this);
    }
}


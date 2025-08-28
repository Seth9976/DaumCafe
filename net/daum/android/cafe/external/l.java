package net.daum.android.cafe.external;

import android.content.Context;
import android.content.Intent;
import com.kakao.sdk.common.util.IntentResolveClient;
import kotlin.L;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;

public final class l {
    public static final int $stable;
    public static final l INSTANCE;

    static {
        l.INSTANCE = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void open(Context context0, q q0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(q0, "scheme");
        Intent intent0 = this.resolveIntent(context0, q0);
        if(intent0 != null) {
            context0.startActivity(intent0);
            return;
        }
        Result.box-impl(this.openStoreForInstall-IoAF18A(context0));
    }

    public final Object openStoreForInstall-IoAF18A(Context context0) {
        A.checkNotNullParameter(context0, "context");
        try {
            context0.startActivity(new Intent("android.intent.action.VIEW", p.INSTANCE.getUri()));
            return L.INSTANCE;
        }
        catch(Throwable throwable0) {
            return Result.constructor-impl(r.createFailure(throwable0));
        }
    }

    public final Intent resolveIntent(Context context0, q q0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(q0, "scheme");
        Intent intent0 = new Intent("android.intent.action.VIEW", q0.getUri());
        return IntentResolveClient.Companion.getInstance().resolveTalkIntent(context0, intent0) == null ? null : intent0;
    }
}


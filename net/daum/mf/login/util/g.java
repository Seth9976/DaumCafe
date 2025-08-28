package net.daum.mf.login.util;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri.Builder;
import kotlin.L;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;

public final class g {
    public static final g INSTANCE;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean startMarketAsOverlay(Activity activity0, String s) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(s, "packageName");
        try {
            activity0.startActivityForResult(new Intent("android.intent.action.VIEW").setData(new Uri.Builder().scheme("market").authority("details").appendQueryParameter("id", s).build()).addFlags(0x10000000).putExtra("overlay", true).putExtra("callerId", activity0.getPackageName()), 0);
            return Result.isSuccess-impl(L.INSTANCE);
        }
        catch(Throwable throwable0) {
            return Result.isSuccess-impl(Result.constructor-impl(r.createFailure(throwable0)));
        }
    }
}


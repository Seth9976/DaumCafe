package jd;

import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteEventHandler;

public final class a {
    public static final int $stable;
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final OcafeFavoriteEventHandler provideOcafeFavoriteEventHandler(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return new OcafeFavoriteEventHandler(((CafeNewBaseAppCompatActivity)context0));
    }
}


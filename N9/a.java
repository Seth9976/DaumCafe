package n9;

import Kd.c;
import android.content.Context;
import android.view.LayoutInflater;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.view.CafeViewController;

public final class a {
    public static final int $stable;
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final CafeActivity provideCafeActivity(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return (CafeActivity)context0;
    }

    public final c provideCafeProgressDialog(CafeActivity cafeActivity0) {
        A.checkNotNullParameter(cafeActivity0, "activity");
        return new c(cafeActivity0);
    }

    public final CafeViewController provideCafeViewController(CafeActivity cafeActivity0, Ib.a a0) {
        A.checkNotNullParameter(cafeActivity0, "activity");
        A.checkNotNullParameter(a0, "binding");
        return new CafeViewController(cafeActivity0, a0);
    }

    public final Ib.a provideViewBinding(CafeActivity cafeActivity0) {
        A.checkNotNullParameter(cafeActivity0, "activity");
        Ib.a a0 = Ib.a.inflate(LayoutInflater.from(cafeActivity0));
        A.checkNotNullExpressionValue(a0, "inflate(...)");
        return a0;
    }
}


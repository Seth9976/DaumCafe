package Oc;

import Bc.c;
import androidx.activity.ComponentActivity;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.login.LoginFacade;

public final class g {
    public static final int $stable;
    public static final g INSTANCE;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void openReportPage(ComponentActivity componentActivity0, f f0) {
        A.checkNotNullParameter(componentActivity0, "activity");
        A.checkNotNullParameter(f0, "reportData");
        c c0 = new c(6, f0, componentActivity0);
        LoginFacade.startLogin$default(LoginFacade.INSTANCE, componentActivity0, c0, null, 4, null);
    }
}


package Ad;

import android.content.Context;
import androidx.activity.ComponentActivity;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.activity.homemain.m;
import net.daum.android.cafe.extension.k;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class g implements d {
    public static final int $stable;
    public static final g INSTANCE;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // Ad.d
    public boolean onClick(Context context0, MainTab mainTab0, boolean z) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(mainTab0, "tab");
        ComponentActivity componentActivity0 = k.scanForActivity(context0);
        if(componentActivity0 != null) {
            switch(f.$EnumSwitchMapping$0[mainTab0.ordinal()]) {
                case 1: 
                case 2: 
                case 3: 
                case 4: {
                    context0.startActivity(m.newIntentForUserSelectedTab$default(HomeMainActivity.Companion, context0, mainTab0, null, null, 12, null));
                    break;
                }
                case 5: {
                    e e0 = new e(context0, 0);
                    LoginFacade.startLoginWithShowDialogWhenError$default(LoginFacade.INSTANCE, componentActivity0, e0, null, 4, null);
                    return false;
                }
                case 6: {
                    e e1 = new e(context0, 1);
                    LoginFacade.startLoginWithShowDialogWhenError$default(LoginFacade.INSTANCE, componentActivity0, e1, null, 4, null);
                    return false;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        return false;
    }
}


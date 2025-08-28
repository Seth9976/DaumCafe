package net.daum.android.cafe.activity.webbrowser;

import U7.l;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.extension.FlowKt;
import rb.j;

public final class f implements p {
    public final WebBrowserActivity b;

    public f(WebBrowserActivity webBrowserActivity0) {
        super();
        this.b = webBrowserActivity0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        WebBrowserActivity webBrowserActivity0 = this.b;
        net.daum.android.cafe.activity.webbrowser.o o0 = (net.daum.android.cafe.activity.webbrowser.o)FlowKt.collectAsStateWithLifecycle(webBrowserActivity0.h().getTabBarStateFlow(), null, null, ((o)object0), 0, 3).getValue();
        boolean z = ((s)(((o)object0))).changedInstance(webBrowserActivity0);
        Object object2 = ((s)(((o)object0))).rememberedValue();
        if(z || object2 == o.Companion.getEmpty()) {
            object2 = new WebBrowserActivity.initView.1.1.1(webBrowserActivity0);
            ((s)(((o)object0))).updateRememberedValue(object2);
        }
        j.WebBrowserBottomTabBar(o0, ((l)object2), ((s)(((o)object0))), 0);
        return L.INSTANCE;
    }
}


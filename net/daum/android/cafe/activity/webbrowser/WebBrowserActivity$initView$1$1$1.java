package net.daum.android.cafe.activity.webbrowser;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import rb.g;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class WebBrowserActivity.initView.1.1.1 extends FunctionReferenceImpl implements l {
    public WebBrowserActivity.initView.1.1.1(Object object0) {
        super(1, object0, WebBrowserActivity.class, "onTabBarAction", "onTabBarAction(Lnet/daum/android/cafe/activity/webbrowser/composable/WebBrowserBottomTabBarAction;)V", 0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((g)object0));
        return L.INSTANCE;
    }

    public final void invoke(g g0) {
        A.checkNotNullParameter(g0, "p0");
        WebBrowserActivity.access$onTabBarAction(((WebBrowserActivity)this.receiver), g0);
    }
}


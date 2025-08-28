package net.daum.android.cafe.activity.setting;

import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.model.InitInfo;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.z;

public final class u0 implements View.OnClickListener {
    public final int b;
    public final w0 c;

    public u0(w0 w00, int v) {
        this.b = v;
        this.c = w00;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        w0 w00 = this.c;
        switch(this.b) {
            case 0: {
                Context context1 = w00.requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext(...)");
                w0.Companion.openWithInnerBrowser(context1, "https://policy.daum.net/docs/policy");
                return;
            }
            case 1: {
                Context context2 = w00.requireContext();
                A.checkNotNullExpressionValue(context2, "requireContext(...)");
                w0.Companion.openWithInnerBrowser(context2, "https://policy.daum.net/docs/policy?type=info_protection");
                return;
            }
            case 2: {
                w00.getClass();
                InitInfo initInfo0 = SettingManager.getInitInfoObjectSync();
                String s = initInfo0 == null ? null : initInfo0.getOssNoticeUrl();
                v0 v00 = w0.Companion;
                Context context3 = w00.requireContext();
                A.checkNotNullExpressionValue(context3, "requireContext(...)");
                if(z.isEmpty(s)) {
                    s = "https://t1.daumcdn.net/osa/hermes/notice/569.html";
                }
                A.checkNotNull(s);
                v00.openWithInnerBrowser(context3, s);
                return;
            }
            case 3: {
                Context context4 = w00.requireContext();
                A.checkNotNullExpressionValue(context4, "requireContext(...)");
                w0.Companion.openWithInnerBrowser(context4, "https://m.cafe.daum.net/_agreement?svc=webview");
                return;
            }
            case 4: {
                Context context5 = w00.requireContext();
                A.checkNotNullExpressionValue(context5, "requireContext(...)");
                w0.Companion.openWithInnerBrowser(context5, "https://policy.daum.net/youthpolicy/youthpolicy");
                return;
            }
            case 5: {
                Context context6 = w00.requireContext();
                A.checkNotNullExpressionValue(context6, "requireContext(...)");
                w0.Companion.goCustomerCenter(context6);
                return;
            }
            case 6: {
                Context context7 = w00.requireContext();
                A.checkNotNullExpressionValue(context7, "requireContext(...)");
                w0.Companion.openWithInnerBrowser(context7, "https://www.kakao.com/conflict");
                return;
            }
            case 7: {
                Context context8 = w00.requireContext();
                A.checkNotNullExpressionValue(context8, "requireContext(...)");
                w0.Companion.openWithInnerBrowser(context8, "https://info.ad.daum.net/optout.do");
                return;
            }
            default: {
                w00.getClass();
                Context context0 = w00.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                WebBrowserActivity.Companion.intent(context0).type(WebBrowserType.Default).url("https://member.daum.net/m/withdraw.daum").pcView(false).start();
            }
        }
    }
}


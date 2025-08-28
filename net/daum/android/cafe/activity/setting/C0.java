package net.daum.android.cafe.activity.setting;

import android.app.Dialog;
import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.util.AppStateSender;
import s4.c;

public final class c0 implements View.OnClickListener {
    public final int b;
    public final h0 c;

    public c0(h0 h00, int v) {
        this.b = v;
        this.c = h00;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        h0 h00 = this.c;
        switch(this.b) {
            case 0: {
                h00.getClass();
                c c0 = c.getInstance();
                A.checkNotNullExpressionValue(c0, "getInstance(...)");
                int v = c0.isGooglePlayServicesAvailable(h00.requireContext());
                if(v != 0) {
                    if(c0.isUserResolvableError(v)) {
                        TextView textView0 = h00.j;
                        if(textView0 != null) {
                            textView0.setVisibility(8);
                        }
                        h00.l(Z0.NotiSettingFragment_noti_self_test_googleplay_fail_with_can_user_recover_desc);
                        Dialog dialog0 = c0.getErrorDialog(h00.requireActivity(), v, 9000);
                        if(dialog0 != null) {
                            dialog0.show();
                        }
                    }
                    else if(v == 7 || v == 8) {
                        h00.l(Z0.NotiSettingFragment_noti_self_test_googleplay_fail_with_network_error_desc);
                        TextView textView1 = h00.j;
                        if(textView1 != null) {
                            textView1.setText(Z0.ErrorLayout_button_retry);
                        }
                    }
                    else {
                        h00.l(Z0.NotiSettingFragment_noti_self_test_googleplay_fail_with_can_not_user_recover_desc);
                        h00.showGoContactButton();
                    }
                    String s = c0.getErrorString(v);
                    A.checkNotNullExpressionValue(s, "getErrorString(...)");
                    AppStateSender.INSTANCE.sendGooglePlayNotAvailable(v, s);
                    return;
                }
                l0 l00 = h00.k;
                if(l00 != null) {
                    l00.test(false);
                }
                return;
            }
            case 1: {
                U u0 = new U();
                String s1 = U.TAG;
                O o0 = h00.getActivity();
                if(o0 instanceof SettingActivity) {
                    ((SettingActivity)o0).addNewFragment(u0, s1);
                }
                return;
            }
            case 2: {
                l0 l01 = h00.k;
                if(l01 != null) {
                    l01.test(true);
                }
                return;
            }
            default: {
                Context context0 = h00.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                WebBrowserActivity.Companion.intent(context0).type(WebBrowserType.Default).url("https://cs.daum.net/m/ask?serviceId=283").pcView(false).start();
            }
        }
    }
}


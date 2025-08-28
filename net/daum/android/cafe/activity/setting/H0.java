package net.daum.android.cafe.activity.setting;

import Kd.d;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import eb.c;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000F\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000B\b\u0007\u0018\u0000 N2\u00020\u00012\u00020\u0002:\u0001NB\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J&\u0010\u0013\u001A\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AH\u0016J\u001A\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u00142\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AH\u0016J\u0018\u0010*\u001A\u00020\u001C2\u0006\u0010+\u001A\u00020,2\u0006\u0010-\u001A\u00020.H\u0002J\u0012\u0010/\u001A\u00020\u001C2\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AH\u0016J\b\u00100\u001A\u00020\u001CH\u0016J\b\u00101\u001A\u00020\u001CH\u0016J\b\u00102\u001A\u00020\u001CH\u0016J\b\u00103\u001A\u00020\u001CH\u0016J\b\u00104\u001A\u00020\u001CH\u0016J\b\u00105\u001A\u00020\u001CH\u0016J\b\u00106\u001A\u00020\u001CH\u0016J\b\u00107\u001A\u00020\u001CH\u0016J\b\u00108\u001A\u00020\u001CH\u0016J\b\u00109\u001A\u00020\u001CH\u0016J\b\u0010:\u001A\u00020\u001CH\u0016J\b\u0010;\u001A\u00020\u001CH\u0016J\b\u0010<\u001A\u00020\u001CH\u0016J\b\u0010=\u001A\u00020>H\u0002J\b\u0010?\u001A\u00020\u001CH\u0002J\b\u0010@\u001A\u00020\u001CH\u0002J\b\u0010A\u001A\u00020\u001CH\u0002J\u0018\u0010B\u001A\u00020\u001C2\u0006\u0010C\u001A\u00020D2\u0006\u0010E\u001A\u00020.H\u0002J\u0006\u0010F\u001A\u00020\u001CJ\u0006\u0010G\u001A\u00020\u001CJ\u0006\u0010H\u001A\u00020\u001CJ\u0006\u0010I\u001A\u00020\u001CJ\b\u0010J\u001A\u00020\u001CH\u0016J\u0010\u0010K\u001A\u00020\u001C2\u0006\u0010L\u001A\u00020.H\u0002J\u0010\u0010K\u001A\u00020\u001C2\u0006\u0010M\u001A\u00020DH\u0002R\u0010\u0010\u0005\u001A\u0004\u0018\u00010\u0006X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001A\u0004\u0018\u00010\u0006X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\b\u001A\u0004\u0018\u00010\u0006X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\t\u001A\u0004\u0018\u00010\nX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001B\u0010\u000B\u001A\u00020\f8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\r\u0010\u000ER\u000E\u0010\u0011\u001A\u00020\u0012X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u001E\u001A\u00020\u001F8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b \u0010!R\u0014\u0010\"\u001A\u00020\u001F8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b#\u0010!R\u0014\u0010$\u001A\u00020\u001F8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b%\u0010!R\u0014\u0010&\u001A\u00020\u001F8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\'\u0010!R\u0014\u0010(\u001A\u00020\u001F8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b)\u0010!\u00A8\u0006O"}, d2 = {"Lnet/daum/android/cafe/activity/setting/PushTestFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "Lnet/daum/android/cafe/activity/setting/PushTestView;", "<init>", "()V", "pushTestDescText", "Landroid/widget/TextView;", "successTestDescText", "pushTestButton", "presenter", "Lnet/daum/android/cafe/activity/setting/PushTestPresenter;", "progressDialog", "Lnet/daum/android/cafe/widget/progressdialog/OcafeProgressDialog;", "getProgressDialog", "()Lnet/daum/android/cafe/widget/progressdialog/OcafeProgressDialog;", "progressDialog$delegate", "Lkotlin/Lazy;", "selfPushTestListener", "Lnet/daum/android/cafe/activity/setting/handler/SelfPushTestNotificationHandler$SelfPushTestNotificationListener;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "testStart", "Landroid/view/View$OnClickListener;", "getTestStart", "()Landroid/view/View$OnClickListener;", "testRetry", "getTestRetry", "appPushButtonAction", "getAppPushButtonAction", "settingStartAction", "getSettingStartAction", "serviceInfoButtonAction", "getServiceInfoButtonAction", "addNewFragment", "fragment", "Landroidx/fragment/app/Fragment;", "tag", "", "onActivityCreated", "onResume", "onPause", "resetViews", "showNoLoginToastMessage", "showPushOffMessage", "showGeneralPushOffMessage", "startProcess", "finishProcess", "showRetry", "showSuccess", "showSystemNotificationOffMessage", "showRetryOverflow", "setTestButton", "checkPlayServices", "", "showCheckGooglePlayState", "showRetryGooglePlayCheck", "showGooglePlayNotUseable", "LogGooglePlayNotAvailable", "errorCode", "", "errorMessage", "showTestRetryButton", "showGoSystemSettingsButton", "showAppInnerPushSettingButton", "showAppGeneralPushSettingButton", "showGoContactButton", "setDescription", "text", "descStringId", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class h0 extends CafeBaseFragment implements m0 {
    public static final int $stable;
    public static final e0 Companion;
    public TextView h;
    public TextView i;
    public TextView j;
    public l0 k;
    public final l l;
    public final g0 m;
    public static final String n;

    static {
        h0.Companion = new e0(null);
        h0.$stable = 8;
        h0.n = h0.class.getSimpleName();
    }

    public h0() {
        super();
        this.l = n.lazy(new A0(this, 18));
        this.m = new g0(this);
    }

    public static final String access$getTAG$cp() {
        return h0.n;
    }

    @Override  // net.daum.android.cafe.activity.setting.m0
    public void finishProcess() {
        ((d)this.l.getValue()).dismiss();
    }

    public final void l(int v) {
        TextView textView0 = this.i;
        if(textView0 != null) {
            textView0.setVisibility((v == Z0.NotiSettingFragment_noti_self_test_finish_desc ? 0 : 8));
        }
        TextView textView1 = this.h;
        if(textView1 != null) {
            textView1.setVisibility(0);
        }
        TextView textView2 = this.h;
        if(textView2 != null) {
            textView2.setText(v);
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        this.k = new l0(this, context0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        return layoutInflater0.inflate(V0.fragment_setting_push_test, viewGroup0, false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        c.getInstance().unregisterPushHandler();
        super.onPause();
        l0 l00 = this.k;
        if(l00 != null) {
            l00.pause();
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        l0 l00 = this.k;
        if(l00 != null) {
            l00.resume();
        }
        c.getInstance().registerPushHandler(this.m);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        CafeLayout cafeLayout0 = (CafeLayout)view0.findViewById(T0.cafe_layout);
        View view1 = view0.findViewById(T0.fragment_noti_setting_push_desc_text);
        A.checkNotNull(view1, "null cannot be cast to non-null type android.widget.TextView");
        this.h = (TextView)view1;
        View view2 = view0.findViewById(T0.fragment_noti_setting_success_desc_text);
        A.checkNotNull(view2, "null cannot be cast to non-null type android.widget.TextView");
        this.i = (TextView)view2;
        View view3 = view0.findViewById(T0.fragment_noti_setting_button_self_test_push);
        A.checkNotNull(view3, "null cannot be cast to non-null type android.widget.TextView");
        this.j = (TextView)view3;
        if(((TextView)view3) != null) {
            ((TextView)view3).setOnClickListener(new c0(this, 0));
        }
        cafeLayout0.setNavigationBarTitle(Z0.NotiSettingFragment_noti_self_test_title);
        cafeLayout0.setOnClickNavigationBarMenuListener(new f0(this));
    }

    @Override  // net.daum.android.cafe.activity.setting.m0
    public void resetViews() {
        TextView textView0 = this.h;
        if(textView0 != null) {
            textView0.setText("");
        }
    }

    @Override  // net.daum.android.cafe.activity.setting.m0
    public void setTestButton() {
        TextView textView0 = this.i;
        if(textView0 != null) {
            textView0.setVisibility(8);
        }
        TextView textView1 = this.h;
        if(textView1 != null) {
            textView1.setVisibility(8);
        }
        TextView textView2 = this.j;
        if(textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.j;
        if(textView3 != null) {
            textView3.setText(Z0.NotiSettingFragment_noti_self_test_start_button);
        }
        TextView textView4 = this.j;
        if(textView4 != null) {
            textView4.setOnClickListener(new c0(this, 0));
        }
    }

    public final void showAppGeneralPushSettingButton() {
        TextView textView0 = this.j;
        if(textView0 != null) {
            textView0.setVisibility(0);
        }
        TextView textView1 = this.j;
        if(textView1 != null) {
            textView1.setText(Z0.NotiSettingFragment_noti_self_test_app_setting_button);
        }
        TextView textView2 = this.j;
        if(textView2 != null) {
            textView2.setOnClickListener(new d0(1));
        }
    }

    public final void showAppInnerPushSettingButton() {
        TextView textView0 = this.j;
        if(textView0 != null) {
            textView0.setVisibility(0);
        }
        TextView textView1 = this.j;
        if(textView1 != null) {
            textView1.setText(Z0.NotiSettingFragment_noti_self_test_app_setting_button);
        }
        TextView textView2 = this.j;
        if(textView2 != null) {
            textView2.setOnClickListener(new c0(this, 1));
        }
    }

    @Override  // net.daum.android.cafe.activity.setting.m0
    public void showGeneralPushOffMessage() {
        this.l(Z0.NotiSettingFragment_noti_self_test_turn_on_general_alarm_desc);
        this.showAppGeneralPushSettingButton();
    }

    @Override  // net.daum.android.cafe.activity.setting.m0
    public void showGoContactButton() {
        TextView textView0 = this.j;
        if(textView0 != null) {
            textView0.setVisibility(0);
        }
        TextView textView1 = this.j;
        if(textView1 != null) {
            textView1.setText(Z0.NotiSettingFragment_noti_self_test_cs_button);
        }
        TextView textView2 = this.j;
        if(textView2 != null) {
            textView2.setOnClickListener(new c0(this, 3));
        }
    }

    public final void showGoSystemSettingsButton() {
        TextView textView0 = this.j;
        if(textView0 != null) {
            textView0.setVisibility(0);
        }
        TextView textView1 = this.j;
        if(textView1 != null) {
            textView1.setText(Z0.NotiSettingFragment_noti_self_test_system_setting_button);
        }
        TextView textView2 = this.j;
        if(textView2 != null) {
            textView2.setOnClickListener(new d0(0));
        }
    }

    @Override  // net.daum.android.cafe.activity.setting.m0
    public void showNoLoginToastMessage() {
        TextView textView0 = this.j;
        if(textView0 != null) {
            textView0.setVisibility(4);
        }
        this.l(Z0.AlertDialog_toast_not_login);
    }

    @Override  // net.daum.android.cafe.activity.setting.m0
    public void showPushOffMessage() {
        this.l(Z0.NotiSettingFragment_noti_self_test_turn_on_alarm_desc);
        this.showAppInnerPushSettingButton();
    }

    @Override  // net.daum.android.cafe.activity.setting.m0
    public void showRetry() {
        this.showTestRetryButton();
        this.l(Z0.NotiSettingFragment_noti_self_test_regist_token_fail_desc);
    }

    @Override  // net.daum.android.cafe.activity.setting.m0
    public void showRetryOverflow() {
        this.showGoContactButton();
        this.l(Z0.NotiSettingFragment_noti_self_test_regist_token_fail_over_count_desc);
    }

    @Override  // net.daum.android.cafe.activity.setting.m0
    public void showSuccess() {
        this.showGoContactButton();
        this.l(Z0.NotiSettingFragment_noti_self_test_finish_desc);
    }

    @Override  // net.daum.android.cafe.activity.setting.m0
    public void showSystemNotificationOffMessage() {
        this.showGoSystemSettingsButton();
        this.l(Z0.NotiSettingFragment_noti_self_test_system_setting_off_desc);
    }

    public final void showTestRetryButton() {
        TextView textView0 = this.j;
        if(textView0 != null) {
            textView0.setVisibility(0);
        }
        TextView textView1 = this.j;
        if(textView1 != null) {
            textView1.setText(Z0.ErrorLayout_button_retry);
        }
        TextView textView2 = this.j;
        if(textView2 != null) {
            textView2.setOnClickListener(new c0(this, 2));
        }
    }

    @Override  // net.daum.android.cafe.activity.setting.m0
    public void startProcess() {
        ((d)this.l.getValue()).show();
    }
}


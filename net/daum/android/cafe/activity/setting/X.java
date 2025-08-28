package net.daum.android.cafe.activity.setting;

import android.content.Context;
import android.content.Intent;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.setting.history.article.HistoryArticleFragment;
import net.daum.android.cafe.dao.base.b;
import net.daum.android.cafe.util.Permission;
import net.daum.android.cafe.util.k0;
import net.daum.android.cafe.util.setting.SettingManager;
import xd.m;

public final class x implements View.OnClickListener {
    public final int b;
    public final z c;

    public x(int v, z z0) {
        this.b = v;
        this.c = z0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        String[] arr_s = null;
        z z0 = this.c;
        switch(this.b) {
            case 0: {
                z0.getClass();
                ManageUserDataFragment manageUserDataFragment0 = new ManageUserDataFragment();
                String s = ManageUserDataFragment.Companion.getTAG();
                O o0 = z0.getActivity();
                if(o0 instanceof SettingActivity) {
                    ((SettingActivity)o0).addNewFragment(manageUserDataFragment0, s);
                }
                return;
            }
            case 1: {
                z0.getClass();
                if(SettingManager.isUseCustomizeFont()) {
                    Context context0 = z0.requireContext();
                    A.checkNotNullExpressionValue(context0, "requireContext(...)");
                    new m(context0, 0, 2, null).setTitle(Z0.LabSettingFragment_use_customize_font_disable_message_detail).setPositiveButton(Z0.confirmation, new v(2, z0)).setNegativeButton(Z0.cancel, new H0(1)).show();
                    return;
                }
                O o1 = z0.requireActivity();
                A.checkNotNullExpressionValue(o1, "requireActivity(...)");
                if(k0.hasPermissionOrRequest(o1, Permission.READ_WRITE_SHARED_STORAGE, RequestCode.SETTING_ACTIVITY_CUSTOM_FONT_ATTACH_FILE.getCode())) {
                    Intent intent0 = new Intent("android.intent.action.GET_CONTENT");
                    intent0.setType("*/*");
                    intent0.putExtra("android.intent.extra.LOCAL_ONLY", true);
                    z0.n.launch(intent0);
                }
                return;
            }
            case 2: {
                z0.getClass();
                HistoryArticleFragment historyArticleFragment0 = new HistoryArticleFragment();
                O o2 = z0.getActivity();
                if(o2 instanceof SettingActivity) {
                    ((SettingActivity)o2).addNewFragment(historyArticleFragment0, "");
                }
                return;
            }
            case 3: {
                String[] arr_s2 = z0.r;
                if(arr_s2 == null) {
                    A.throwUninitializedPropertyAccessException("cafeApiUrlList");
                }
                else {
                    arr_s = arr_s2;
                }
                z0.p(b.INSTANCE.getCafeServer().ordinal(), Z0.LabSettingFragment_cafe_api_url, z0.o, arr_s);
                return;
            }
            case 4: {
                String[] arr_s3 = z0.s;
                if(arr_s3 == null) {
                    A.throwUninitializedPropertyAccessException("tableApiUrlList");
                }
                else {
                    arr_s = arr_s3;
                }
                z0.p(b.INSTANCE.getTableServer().ordinal(), Z0.LabSettingFragment_table_api_url, z0.p, arr_s);
                return;
            }
            default: {
                String[] arr_s1 = z0.t;
                if(arr_s1 == null) {
                    A.throwUninitializedPropertyAccessException("devModeArray");
                }
                else {
                    arr_s = arr_s1;
                }
                z0.p(SettingManager.INSTANCE.getDevMode().ordinal(), Z0.LabSettingFragment_dev_mode, z0.q, arr_s);
            }
        }
    }
}


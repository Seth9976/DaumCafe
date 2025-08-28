package net.daum.android.cafe.util;

import Ab.b;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import com.kakao.kphotopicker.util.PermissionUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.view.G;
import s0.l;
import xd.m;

public final class k0 {
    public static final int $stable;
    public static final k0 INSTANCE;

    static {
        k0.INSTANCE = new k0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final List getGrantedPermissions() {
        MainApplication mainApplication0 = MainApplication.Companion.getInstance();
        List list0 = new ArrayList();
        try {
            PackageInfo packageInfo0 = mainApplication0.getPackageManager().getPackageInfo(mainApplication0.getPackageName(), 0x1000);
            A.checkNotNullExpressionValue(packageInfo0, "getPackageInfo(...)");
            for(int v = 0; v < packageInfo0.requestedPermissions.length; ++v) {
                if((packageInfo0.requestedPermissionsFlags[v] & 2) != 0) {
                    String s = packageInfo0.requestedPermissions[v];
                    A.checkNotNullExpressionValue(s, "get(...)");
                    list0.add(s);
                }
            }
        }
        catch(Exception unused_ex) {
        }
        return list0;
    }

    public static final boolean hasPermission(Context context0, Permission permission0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(permission0, "permission");
        String[] arr_s = permission0.getValue();
        k0.INSTANCE.getClass();
        return PermissionUtil.INSTANCE.checkPermission(context0, arr_s);
    }

    public static final boolean hasPermissionOrRequest(Activity activity0, Permission permission0, int v) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(permission0, "permission");
        if(k0.hasPermission(activity0, permission0)) {
            return true;
        }
        l.requestPermissions(activity0, permission0.getValue(), v);
        return false;
    }

    public final boolean shouldShowRequestPermission(Activity activity0, String s) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(s, "permission");
        return !PermissionUtil.INSTANCE.checkPermission(activity0, new String[]{s}) && !k0.shouldShowRequestPermissionRationale(activity0, s);
    }

    public static final boolean shouldShowRequestPermissionRationale(Activity activity0, String s) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(s, "permission");
        return l.shouldShowRequestPermissionRationale(activity0, s);
    }

    public static final void showCustomPermissionRationaleDialog(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        if(!C0.isEnableToShowDialog(activity0)) {
            return;
        }
        new m(activity0, 0, 2, null).setMessage(Z0.permission_rationale_dialog_msg).setPositiveButton(Z0.AlertDialog_select_button_yes, new b(activity0, 29)).setNegativeButton(Z0.AlertDialog_select_button_no, new G(23)).show();
    }
}


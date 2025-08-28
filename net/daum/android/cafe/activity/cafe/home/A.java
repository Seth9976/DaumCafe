package net.daum.android.cafe.activity.cafe.home;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.View.OnClickListener;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.model.CafeBizInfo;

public final class a implements View.OnClickListener {
    public final int b;
    public final CafeBizInfo c;
    public final CafeCompanyInfoFragment d;

    public a(CafeCompanyInfoFragment cafeCompanyInfoFragment0, CafeBizInfo cafeBizInfo0, int v) {
        this.b = v;
        this.d = cafeCompanyInfoFragment0;
        this.c = cafeBizInfo0;
        super();
    }

    public a(CafeBizInfo cafeBizInfo0, CafeCompanyInfoFragment cafeCompanyInfoFragment0) {
        this.b = 1;
        super();
        this.c = cafeBizInfo0;
        this.d = cafeCompanyInfoFragment0;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                Context context1 = this.d.requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext(...)");
                WebBrowserActivity.Companion.intent(context1).type(WebBrowserType.Default).url(this.c.getProvisionurl()).start();
                return;
            }
            case 1: {
                Intent intent1 = new Intent("android.intent.action.SENDTO");
                intent1.setData(Uri.parse(("mailto:" + U.fromHtml$default(this.c.getEmail(), null, 1, null))));
                CafeCompanyInfoFragment cafeCompanyInfoFragment1 = this.d;
                Context context2 = cafeCompanyInfoFragment1.getContext();
                if(context2 != null) {
                    PackageManager packageManager1 = context2.getPackageManager();
                    if(packageManager1 != null && intent1.resolveActivity(packageManager1) != null) {
                        cafeCompanyInfoFragment1.startActivity(intent1);
                    }
                }
                return;
            }
            default: {
                Intent intent0 = new Intent("android.intent.action.DIAL");
                intent0.setData(Uri.parse(("tel:" + U.fromHtml$default(this.c.getTel(), null, 1, null))));
                CafeCompanyInfoFragment cafeCompanyInfoFragment0 = this.d;
                Context context0 = cafeCompanyInfoFragment0.getContext();
                if(context0 != null) {
                    PackageManager packageManager0 = context0.getPackageManager();
                    if(packageManager0 != null && intent0.resolveActivity(packageManager0) != null) {
                        cafeCompanyInfoFragment0.startActivity(intent0);
                    }
                }
            }
        }
    }
}


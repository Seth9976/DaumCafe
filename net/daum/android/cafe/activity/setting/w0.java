package net.daum.android.cafe.activity.setting;

import Ib.f1;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0017\u0018\u0000 \u001B2\u00020\u0001:\u0001\u001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001A\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001A\u00020\u00072\b\u0010\b\u001A\u0004\u0018\u00010\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016J\u001A\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u00052\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016J\b\u0010\u000F\u001A\u00020\rH\u0002J\b\u0010\u0010\u001A\u00020\rH\u0002J\b\u0010\u0011\u001A\u00020\rH\u0002J\b\u0010\u0012\u001A\u00020\rH\u0002J\b\u0010\u0013\u001A\u00020\rH\u0002J\b\u0010\u0018\u001A\u00020\rH\u0002J\b\u0010\u0019\u001A\u00020\rH\u0002J\b\u0010\u001A\u001A\u00020\rH\u0002R\u0016\u0010\u0014\u001A\u0004\u0018\u00010\u00158BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u0016\u0010\u0017¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/activity/setting/ServiceInfoFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "<init>", "()V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "goAgreementWeb", "goPrivarcyAgreementWeb", "goCafeAgreementWeb", "goYouthPolicyWeb", "goOpenSourceLicense", "initOSSUrl", "", "getInitOSSUrl", "()Ljava/lang/String;", "goClaimCommerceInformation", "goADInformation", "openDeleteAccountPage", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public class w0 extends CafeBaseFragment {
    public static final int $stable;
    public static final v0 Companion;
    public static final String TAG;

    static {
        w0.Companion = new v0(null);
        w0.$stable = 8;
        String s = w0.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        w0.TAG = s;
    }

    public w0() {
        super();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        return f1.inflate(layoutInflater0).getRoot();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        f1 f10 = f1.bind(view0);
        A.checkNotNullExpressionValue(f10, "bind(...)");
        u0 u00 = new u0(this, 0);
        f10.fragmentServiceInfoAgreement.setOnClickListener(u00);
        u0 u01 = new u0(this, 1);
        f10.fragmentServiceInfoPrivarcyAgreement.setOnClickListener(u01);
        u0 u02 = new u0(this, 2);
        f10.fragmentServiceInfoOpensource.setOnClickListener(u02);
        u0 u03 = new u0(this, 3);
        f10.fragmentServiceInfoCafeAgreement.setOnClickListener(u03);
        u0 u04 = new u0(this, 4);
        f10.fragmentServiceInfoYouthPolicy.setOnClickListener(u04);
        u0 u05 = new u0(this, 5);
        f10.fragmentServiceInfoCustomerCenter.setOnClickListener(u05);
        u0 u06 = new u0(this, 6);
        f10.fragmentServiceInfoClaimCommerce.setOnClickListener(u06);
        u0 u07 = new u0(this, 7);
        f10.fragmentServiceInfoAd.setOnClickListener(u07);
        u0 u08 = new u0(this, 8);
        f10.fragmentServiceInfoWithdraw.setOnClickListener(u08);
        d d0 = new d(this, 10);
        f10.cafeLayout.setOnClickNavigationBarMenuListener(d0);
    }
}


package gb;

import Bb.c;
import Ib.l0;
import Md.d;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.O;
import db.o;
import g9.e;
import java.util.List;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import xd.m;

public class f extends CafeBaseFragment implements l {
    public static final String TAG = "gb.f";
    public l0 h;
    public k i;
    public r j;
    public final c k;

    public f() {
        super();
        this.k = new c(this, 10);
    }

    @Override  // gb.l
    public void dismissProgress() {
    }

    @Override  // gb.l
    public void hideError() {
        this.h.errorLayout.setVisibility(8);
    }

    public final void l(ErrorLayoutType errorLayoutType0) {
        boolean z = false;
        if(errorLayoutType0 != null) {
            this.h.errorLayout.show(errorLayoutType0);
            if(errorLayoutType0 == ErrorLayoutType.HOTPLY_NOT_EXIST) {
                z = true;
            }
            this.setAddEnable(z);
            return;
        }
        this.h.errorLayout.show(ErrorLayoutType.INTERNAL_ERROR);
        this.setAddEnable(false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onActivityResult(int v, int v1, Intent intent0) {
        if(v != RequestCode.UNLOCK_REST_USER.getCode()) {
            if(v == RequestCode.SELECT_HOTPLY.getCode() && v1 == -1) {
                this.i.loadData();
            }
        }
        else if(v1 == -1) {
            this.i.retryRequestBoards();
        }
        else if(v1 == 0) {
            this.showToast(Z0.MCAFE_RESTRICTED_BECAUSE_FAILED_UNREST);
        }
        super.onActivityResult(v, v1, intent0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        k k0 = new k(this, v.getCafeApi());
        this.i = k0;
        this.j = new r(k0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        l0 l00 = l0.inflate(layoutInflater0, viewGroup0, false);
        this.h = l00;
        l00.recyclerView.setNestedScrollingEnabled(false);
        this.h.recyclerView.addItemDecoration(new d(0, 8));
        this.h.recyclerView.getItemAnimator().setChangeDuration(0L);
        this.h.recyclerView.setAdapter(this.j);
        this.h.errorLayout.setOnButtonClickListener(new gb.d(this));
        this.h.cafeLayout.setOnClickNavigationBarMenuListener(this.k);
        O o0 = this.getActivity();
        a a0 = new a(this, 0);
        a a1 = new a(this, 1);
        LoginFacade.INSTANCE.startLogin(o0, a0, a1);
        return this.h.getRoot();
    }

    @Override  // gb.l
    public void setAddEnable(boolean z) {
        View view0 = this.h.cafeLayout.findNavigationButtonByType_Java(NavigationButtonType.CREATE);
        if(view0 == null) {
            return;
        }
        view0.setEnabled(z);
    }

    @Override  // gb.l
    public void setData(List list0) {
        this.j.setHotplyBoards(list0);
    }

    @Override  // gb.l
    public void showAlert(int v, wd.a a0) {
        Context context0 = this.getContext();
        if(!C0.isEnableToShowDialog(context0)) {
            return;
        }
        new m(context0).setTitle(v).setPositiveButton(Z0.ok, a0).setOnCancelListener(a0).setCancelable(true).show();
    }

    @Override  // gb.l
    public void showConfirmUnsubscribe(String s, String s1) {
        new m(this.getContext()).setTitle(this.getString(Z0.HotplyNotiSettingFragment_hotply_unsubscribe)).setNegativeButton(Z0.cancel, new e(4)).setPositiveButton(Z0.HotplyNotiSettingFragment_hotply_unsubscribe_confirm, new Q8.e(3, s1, this, s)).show();
    }

    @Override  // gb.l
    public void showCountChangeDialog(int v, int v1) {
        String[] arr_s = {"50", "100", "300", "500"};
        int v2 = 0;
        for(int v3 = 0; v3 < 4; ++v3) {
            if(((int)Integer.valueOf(arr_s[v3])) == v1) {
                v2 = v3;
                break;
            }
        }
        db.m m0 = new db.m();
        m0.initialize(this.getActivity(), o.getBuilder());
        m0.setItem(arr_s);
        m0.setSelectedPosition(v2);
        new m(this.getContext()).setTitle(Z0.HotplyNotiSettingFragment_hotply_select_count).setSingleChoiceItems(m0, v2, new b(this, m0, v)).setCancelable(true).create().show();
    }

    @Override  // gb.l
    public void showError(ExceptionCode exceptionCode0) {
        this.h.errorLayout.setVisibility(0);
        this.l(exceptionCode0.getErrorLayoutType());
    }

    @Override  // gb.l
    public void showErrorToast(String s) {
        x0.showToast(this.getContext(), s);
    }

    @Override  // gb.l
    public void showPregress() {
    }

    public void showToast(int v) {
        x0.showToast(this.getContext(), v);
    }

    @Override  // gb.l
    public void startUnlock(String s) {
        this.startActivityForResult(LockScreenActivity.getRestIntentNotiKeyword(this.getContext(), s, 0x64000000), RequestCode.UNLOCK_REST_USER.getCode());
    }
}


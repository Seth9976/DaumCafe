package net.daum.android.cafe.activity.cafe.admin;

import Hb.e;
import Kd.c;
import Z8.d;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.N0;
import c9.a;
import e9.l;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.PendingJoinActivity;
import net.daum.android.cafe.activity.cafe.j0;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import v7.N;

public class ManagementFragment extends CafeBaseFragment {
    public O h;
    public final RetrofitManager i;
    public final e j;
    public final a k;
    public l l;
    public c m;
    public View n;

    public ManagementFragment() {
        super();
        this.i = new RetrofitManager();
        this.j = v.getCafeApi();
        this.k = v.getManagementApi();
    }

    public void goManageArticle() {
        this.h.cafeGoAction(j0.INSTANCE);
    }

    public void goPendingJoin() {
        PendingJoinActivity.intent(this.getActivity()).grpCode(this.h.getGrpCode()).start();
    }

    public final void l() {
        this.m.show();
        String s = this.h.getGrpCode();
        N n0 = this.k.getStatistics(s);
        d d0 = new d(this, 2);
        d d1 = new d(this, 3);
        this.i.subscribe(n0, d0, d1);
    }

    public void load() {
        this.m.show();
        String s = this.h.getGrpCode();
        N n0 = this.j.getCafeProfileInfo(s);
        d d0 = new d(this, 0);
        d d1 = new d(this, 1);
        this.i.subscribe(n0, d0, d1);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.h = (O)new N0(this.requireActivity()).get(O.class);
        this.m = c.getInstance(this.getActivity());
        l l0 = l.getInstance(((CafeActivity)this.getActivity()));
        this.l = l0;
        l0.setFragment(this);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        View view0 = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.n = view0;
        if(view0 == null) {
            this.n = layoutInflater0.inflate(V0.fragment_management, viewGroup0, false);
        }
        return this.n;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroy() {
        c c0 = this.m;
        if(c0 != null) {
            c0.dismiss();
            this.m = null;
        }
        super.onDestroy();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        this.m.afterSetContentView();
        this.l.afterSetContentView(view0);
        this.load();
    }
}


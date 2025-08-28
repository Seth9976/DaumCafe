package net.daum.android.cafe.activity.cafe;

import D9.q;
import Hb.e;
import Hb.l;
import Kd.c;
import android.content.Context;
import android.os.Bundle;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.activity.cafe.view.j;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import v7.N;

public class PendingJoinActivity extends a {
    public String r;
    public c s;
    public final RetrofitManager t;
    public final l u;
    public j v;
    public static final int w;

    public PendingJoinActivity() {
        super();
        this.t = new RetrofitManager();
        this.u = v.getJoinApi();
    }

    public final void h() {
        e e0 = v.getCafeApi();
        this.s.show();
        N n0 = e0.getCafeProfileInfo(this.r);
        B0 b00 = new B0(this, 1);
        B0 b01 = new B0(this, 2);
        this.t.subscribe(n0, b00, b01);
    }

    public static C0 intent(Context context0) {
        return new C0(context0);
    }

    public void joinAllow(String s) {
        this.s.show();
        N n0 = this.u.joinAllowDeny(this.r, "allow", s);
        q q0 = new q(14, this, "allow");
        B0 b00 = new B0(this, 0);
        this.t.subscribe(n0, q0, b00);
    }

    public void joinDeny(String s) {
        this.s.show();
        N n0 = this.u.joinAllowDeny(this.r, "reject", s);
        q q0 = new q(14, this, "reject");
        B0 b00 = new B0(this, 0);
        this.t.subscribe(n0, q0, b00);
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        Bundle bundle1 = this.getIntent().getExtras();
        if(bundle1 != null && bundle1.containsKey("GRPCODE")) {
            this.r = bundle1.getString("GRPCODE");
        }
        super.onCreate(bundle0);
        this.setContentView(V0.activity_pending_join);
        j j0 = j.getInstance(this);
        this.v = j0;
        j0.afterSetContentView();
        c c0 = c.getInstance(this);
        this.s = c0;
        c0.afterSetContentView();
        this.v.setOnRequestRefreshDataListener(new z(this));
        this.h();
    }
}


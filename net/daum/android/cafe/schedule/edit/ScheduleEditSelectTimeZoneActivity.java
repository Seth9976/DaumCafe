package net.daum.android.cafe.schedule.edit;

import Bb.c;
import Hb.y;
import Ib.S2;
import android.os.Bundle;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;

public class ScheduleEditSelectTimeZoneActivity extends a {
    public S2 r;
    public x s;
    public RetrofitManager t;
    public y u;
    public String v;
    public static final int w;

    public ScheduleEditSelectTimeZoneActivity() {
        super();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        S2 s20 = S2.inflate(this.getLayoutInflater());
        this.r = s20;
        this.setContentView(s20.getRoot());
        this.v = this.getIntent().getStringExtra("ScheduleTimeZone");
        this.r.cafeLayout.setOnClickNavigationBarMenuListener(new c(this, 23));
        this.t = new RetrofitManager();
        y y0 = v.getScheduleApi();
        this.u = y0;
        this.t.subscribe(y0.getTimezones(), new w(this, 0), new w(this, 1));
        x x0 = new x(this);
        this.s = x0;
        this.r.recyclerView.setAdapter(x0);
        this.r.recyclerView.addItemDecoration(new Md.c(this));
    }
}


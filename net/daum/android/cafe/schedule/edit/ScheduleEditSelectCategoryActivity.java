package net.daum.android.cafe.schedule.edit;

import Bb.c;
import Hb.y;
import Ib.R2;
import android.os.Bundle;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.model.schedule.ScheduleCategory;

public class ScheduleEditSelectCategoryActivity extends a {
    public R2 r;
    public v s;
    public RetrofitManager t;
    public y u;
    public ScheduleCategory v;
    public static final int w;

    public ScheduleEditSelectCategoryActivity() {
        super();
        this.v = null;
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        R2 r20 = R2.inflate(this.getLayoutInflater());
        this.r = r20;
        this.setContentView(r20.getRoot());
        this.r.cafeLayout.setOnClickNavigationBarMenuListener(new c(this, 22));
        String s = this.getIntent().getStringExtra("fldid");
        String s1 = this.getIntent().getStringExtra("grpcode");
        if(this.getIntent().hasExtra("category")) {
            this.v = (ScheduleCategory)net.daum.android.cafe.extension.y.getSerializableExtraCompat(this.getIntent(), "category", ScheduleCategory.class);
        }
        this.t = new RetrofitManager();
        y y0 = net.daum.android.cafe.external.retrofit.v.getScheduleApi();
        this.u = y0;
        this.t.subscribe(y0.getCategoryList(s1, s), new r(this), new s(this));
        v v0 = new v(this);
        this.s = v0;
        this.r.recyclerView.setAdapter(v0);
        this.r.recyclerView.addItemDecoration(new Md.c(this));
    }
}


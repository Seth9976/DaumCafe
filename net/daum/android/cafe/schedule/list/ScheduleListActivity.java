package net.daum.android.cafe.schedule.list;

import android.content.Intent;
import android.os.Bundle;
import java.util.Map;
import kc.f;
import lc.l;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.schedule.entity.ScheduleType;
import net.daum.android.cafe.util.A0;

public class ScheduleListActivity extends a {
    public String A;
    public final ic.a B;
    public l r;
    public f s;
    public String t;
    public String u;
    public boolean v;
    public boolean w;
    public boolean x;
    public long y;
    public ScheduleType z;

    public ScheduleListActivity() {
        super();
        this.x = true;
        this.B = new ic.a(this);
    }

    @Override  // net.daum.android.cafe.activity.a
    public void finish() {
        if(this.s.needBoardUpdate()) {
            Intent intent0 = new Intent();
            intent0.putExtra("updateBoard", true);
            this.setResult(-1, intent0);
        }
        if(this.x) {
            int v = A0.INSTANCE.getActivityCounts();
            if(this.v && v <= 1 || A0.INSTANCE.isTopActivityContainInitActivity(this)) {
                HomeMainActivity.intent(this).flags(0x10008000).start();
            }
        }
        super.finish();
        this.overridePendingTransition(N0.no_anim, N0.slide_down);
    }

    public boolean isEmptyParams() {
        return this.t == null || this.t.length() == 0 || (this.u == null || this.u.length() == 0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onActivityResult(int v, int v1, Intent intent0) {
        if(v1 == -1) {
            if(v == RequestCode.JOIN_ACTIVITY.getCode()) {
                this.s.loadScheduleInfo();
            }
            else if(v == RequestCode.SCHEDULE_WRITE.getCode()) {
                this.s.reloadFromActivityResult();
                if(intent0 != null) {
                    long v2 = intent0.getLongExtra("scheduleId", -1L);
                    this.s.requestDetailView(this, v2);
                }
            }
            else if(v == RequestCode.SCHEDULE_DETAIL.getCode()) {
                this.s.reloadFromActivityResult();
                if(intent0 != null) {
                    long v3 = intent0.getLongExtra("scheduleId", -1L);
                    this.r.showDetailSuggest(v3);
                }
            }
        }
        super.onActivityResult(v, v1, intent0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(V0.activity_schedule_list);
        Intent intent0 = this.getIntent();
        if(intent0 != null) {
            this.w = intent0.getBooleanExtra("fromShortcut", false);
            boolean z = intent0.getBooleanExtra("FROM_NOTIFICATION", false);
            this.v = z;
            if(z) {
                this.y = intent0.getLongExtra("scheduleId", 0L);
                this.z = (ScheduleType)y.getSerializableExtraCompat(intent0, "SCHEDULE_TYPE", ScheduleType.class);
            }
            this.t = intent0.getStringExtra("grpcode");
            this.u = intent0.getStringExtra("fldid");
            this.A = intent0.getStringExtra("fldname");
        }
        if(this.isEmptyParams()) {
            this.finish();
            return;
        }
        l l0 = new l(this, this.B);
        this.r = l0;
        f f0 = new f(this.t, this.u, this.A, l0);
        this.s = f0;
        f0.setNoficiationInfo(this.v, this.y, this.z);
        this.r.setPresenter(this.s);
        this.s.init();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onResume() {
        super.onResume();
        if(this.isFirstOnResume()) {
            net.daum.android.cafe.external.tiara.a a0 = new net.daum.android.cafe.external.tiara.a();
            String s = this.t;
            String s1 = "";
            if(s == null) {
                s = "";
            }
            net.daum.android.cafe.external.tiara.a a1 = a0.grpCode(s);
            String s2 = this.u;
            if(s2 != null) {
                s1 = s2;
            }
            Map map0 = a1.fldId(s1).build();
            t.pageViewWithQuery(Section.calendar, Page.article_list, map0);
            this.n = false;
        }
    }
}


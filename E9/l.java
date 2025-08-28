package e9;

import android.content.res.Resources;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import f9.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.admin.ManagementFragment;
import net.daum.android.cafe.activity.cafe.admin.view.StatisticalCntView;
import net.daum.android.cafe.activity.cafe.admin.view.graph.LineView;
import net.daum.android.cafe.model.CafeProfileInfo;
import net.daum.android.cafe.model.admin.DailyStat;
import net.daum.android.cafe.model.admin.Statistics;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import wd.d;

public final class l implements d {
    public static final double MAX_STATISTIC = 9.0;
    public final CafeActivity b;
    public CafeLayout c;
    public StatisticalCntView d;
    public StatisticalCntView e;
    public StatisticalCntView f;
    public StatisticalCntView g;
    public TextView h;
    public RelativeLayout i;
    public LineView j;
    public TextView k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public Statistics w;
    public ManagementFragment x;
    public final j y;

    public l(CafeActivity cafeActivity0) {
        super();
        this.y = new j(this);
        this.b = cafeActivity0;
        Resources resources0 = cafeActivity0.getResources();
        this.u = resources0.getString(Z0.management_statistical_article_title);
        this.v = resources0.getString(Z0.management_statistical_comment_title);
        this.m = resources0.getString(Z0.management_statistical_member_cnt);
        this.s = resources0.getString(Z0.management_statistical_visit_title);
        this.q = resources0.getString(Z0.management_statistical_article_desc);
        this.l = resources0.getString(Z0.management_statistical_visit_cnt);
        this.t = resources0.getString(Z0.management_statistical_member_title);
        this.n = resources0.getString(Z0.management_statistical_article_cnt);
        this.p = resources0.getString(Z0.management_statistical_visit_desc);
        this.o = resources0.getString(Z0.comment);
        this.r = resources0.getString(Z0.management_statistical_comment_desc);
    }

    public static ArrayList a(Statistics statistics0, int v) {
        List list0 = statistics0.getDailyStats().getStat();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            arrayList0.add(((DailyStat)object0).getData(v));
        }
        ArrayList arrayList1 = new ArrayList();
        double f = ((double)(((int)(((Integer)Collections.max(arrayList0)))))) / 9.0;
        for(Object object1: arrayList0) {
            arrayList1.add(new a(z.separateLargeNumberByComma(((int)(((Integer)object1)))), ((int)Math.ceil(((double)(((int)(((Integer)object1))))) / f))));
        }
        return arrayList1;
    }

    public void afterSetContentView(View view0) {
        this.c = (CafeLayout)view0.findViewById(T0.fragment_management_cafe_layout);
        this.h = (TextView)view0.findViewById(T0.fragment_management_text_statistical_desc);
        this.f = (StatisticalCntView)view0.findViewById(T0.fragment_management_layout_article_cnt);
        this.g = (StatisticalCntView)view0.findViewById(T0.fragment_management_layout_comment_cnt);
        this.k = (TextView)view0.findViewById(T0.fragment_management_text_pending_join_cnt);
        this.i = (RelativeLayout)view0.findViewById(T0.fragment_management_layout_pending_join);
        this.e = (StatisticalCntView)view0.findViewById(T0.fragment_management_layout_member_cnt);
        this.j = (LineView)view0.findViewById(T0.fragment_management_graph_statistical);
        this.d = (StatisticalCntView)view0.findViewById(T0.fragment_management_layout_visit_cnt);
        this.i.setOnClickListener(new i(this, 0));
        this.e.setOnClickListener(new i(this, 1));
        this.f.setOnClickListener(new i(this, 2));
        this.g.setOnClickListener(new i(this, 3));
        this.d.setOnClickListener(new i(this, 4));
        view0.findViewById(T0.fragment_management_layout_manage_article).setOnClickListener(new i(this, 5));
        this.c.setOnClickNavigationBarMenuListener(this.y);
        this.d.setTitle(this.l);
        this.e.setTitle(this.m);
        this.f.setTitle(this.n);
        this.g.setTitle(this.o);
    }

    public final void b(int v) {
        if(this.w != null && this.w.getDailyStats() != null) {
            this.j.setDataList(l.a(this.w, v));
        }
    }

    public final void c(View view0) {
        this.d.setSelected(view0.equals(this.d));
        this.e.setSelected(view0.equals(this.e));
        this.f.setSelected(view0.equals(this.f));
        this.g.setSelected(view0.equals(this.g));
    }

    public final void d(String s) {
        if(z.isNotEmpty(s)) {
            this.h.setVisibility(0);
        }
        else {
            this.h.setVisibility(8);
        }
        this.h.setText(s);
    }

    public static l getInstance(CafeActivity cafeActivity0) {
        return new l(cafeActivity0);
    }

    @Override  // wd.d
    public void onUpdateData(Object object0) {
        this.onUpdateData(((Statistics)object0));
    }

    public void onUpdateData(CafeProfileInfo cafeProfileInfo0) {
        if(cafeProfileInfo0.getCafeInfo().getUseJoinApproval()) {
            int v = 0;
            this.i.setVisibility(0);
            int v1 = cafeProfileInfo0.getJoinWaiters().getTotalSize();
            TextView textView0 = this.k;
            StringBuilder stringBuilder0 = new StringBuilder();
            if(v1 > 0) {
                v = v1;
            }
            stringBuilder0.append(v);
            stringBuilder0.append(" 명");
            textView0.setText(stringBuilder0.toString());
            return;
        }
        this.i.setVisibility(8);
    }

    public void onUpdateData(Statistics statistics0) {
        this.w = statistics0;
        this.d.setText(statistics0.getCurStat().getVisitMemberCntString());
        this.e.setText(statistics0.getCurStat().getNewMemberCntString());
        this.f.setText(statistics0.getCurStat().getNewArticleCntString());
        this.g.setText(statistics0.getCurStat().getNewCommentCntString());
        this.c(this.d);
        this.j.setTitleText(this.s);
        LineView lineView0 = this.j;
        List list0 = statistics0.getDailyStats().getStat();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            arrayList0.add(K.convertToDateFormatForSimple(((DailyStat)object0).getCollectDt()));
        }
        lineView0.setBottomTextList(arrayList0);
        this.j.setDataList(l.a(statistics0, 0));
        this.j.setShowPopup(3);
    }

    public void setFragment(ManagementFragment managementFragment0) {
        this.x = managementFragment0;
    }
}


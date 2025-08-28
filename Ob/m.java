package ob;

import N8.g;
import Na.b;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ListView;
import androidx.fragment.app.O;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.view.G;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Cafes;
import net.daum.android.cafe.model.Keyword;
import net.daum.android.cafe.model.Keywords;
import net.daum.android.cafe.model.SuggestedKeywords;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.i;
import net.daum.android.cafe.v5.presentation.screen.otable.restricted.e;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import vd.d;

public final class m implements View.OnClickListener, r {
    public static final int $stable;
    public static final j Companion;
    public final O b;
    public final k c;
    public CafeLayout d;
    public ListView e;
    public h f;
    public d g;
    public final l h;
    public r i;
    public ErrorLayout j;
    public final e k;

    static {
        m.Companion = new j(null);
        m.$stable = 8;
    }

    public m(O o0, k k0, s s0) {
        super();
        this.b = o0;
        this.c = k0;
        this.h = n.lazy(new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.d(this, 9));
        this.k = new e(this, 3);
        this.g = new d();
    }

    public final void a() {
        if((this.e == null ? 0 : this.e.getFooterViewsCount()) > 0) {
            ListView listView0 = this.e;
            if(listView0 != null) {
                listView0.removeFooterView(this.j);
            }
        }
    }

    public static final k access$getOnActionListener$p(m m0) {
        return m0.c;
    }

    public static final void access$showUnsubscribeDialog(m m0, Keyword keyword0) {
        m0.getClass();
        int v = Z0.KeyWordNotiSetting_alert_delete_keyword;
        int v1 = Z0.AlertDialog_select_button_unsubscribe;
        b b0 = new b(3, m0, keyword0);
        new xd.m(m0.b, 0, 2, null).setTitle(v).setPositiveButton(v1, new i(b0, 4)).setNegativeButton(Z0.cancel, new G(29)).show();
    }

    public final void afterSetContentView(View view0) {
        A.checkNotNullParameter(view0, "view");
        this.d = (CafeLayout)view0.findViewById(T0.cafe_layout);
        ListView listView0 = (ListView)view0.findViewById(T0.fragment_noti_keyword_setting_list_keyword);
        this.e = listView0;
        if(listView0 != null) {
            listView0.setOnItemClickListener(new g(this, 1));
        }
        CafeLayout cafeLayout0 = this.d;
        if(cafeLayout0 != null) {
            cafeLayout0.setOnClickNavigationBarMenuListener(this.k);
        }
        d d0 = this.g;
        if(d0 != null) {
            vd.g g0 = ob.b.Companion.getBuilder();
            d0.initialize(this.b, g0);
        }
        h h0 = new h(this.b, null, 0, 6, null);
        this.f = h0;
        h0.setListener(this);
        h h1 = this.f;
        if(h1 != null) {
            h1.setImportantForAccessibility(2);
        }
        ListView listView1 = this.e;
        if(listView1 != null) {
            listView1.addHeaderView(this.f, null, false);
        }
        ListView listView2 = this.e;
        if(listView2 != null) {
            listView2.setAdapter(this.g);
        }
    }

    public final void b() {
        h h0 = this.f;
        if(h0 != null) {
            int v = 0;
            int v1 = this.g == null ? 0 : this.g.getCount();
            d d0 = this.g;
            if(d0 != null) {
                List list0 = d0.getAllItems();
                if(list0 != null) {
                    v = list0.size();
                }
            }
            h0.setCount(v1, v);
        }
    }

    public final void c(ErrorLayoutType errorLayoutType0) {
        this.a();
        int v = Q0.transparent;
        int v1 = z0.getDeviceHeightWithoutStatusBar();
        int v2 = this.f == null ? 0 : this.f.getSelectAreaHeight();
        int v3 = z0.getPxFromRes(R0.navigation_bar_height);
        int v4 = this.e == null ? 0 : this.e.getPaddingBottom();
        ErrorLayout errorLayout0 = ErrorLayout.Companion.newInstance(this.b, v, v1 - v2 - v3 - v4, errorLayoutType0, this);
        this.j = errorLayout0;
        if(errorLayout0 != null) {
            errorLayout0.setImportantForAccessibility(2);
        }
        ListView listView0 = this.e;
        if(listView0 != null) {
            listView0.addFooterView(this.j, null, false);
        }
    }

    public final void createBoardList(CafeInfo cafeInfo0, List list0, boolean z, String s) {
        A.checkNotNullParameter(cafeInfo0, "cafeInfo");
        A.checkNotNullParameter(list0, "keywordNotiEnableBoard");
        int v = -1;
        if(z) {
            h h0 = this.f;
            if(h0 != null) {
                h0.initCafeSelectButton(cafeInfo0);
            }
            int v1 = -1;
            if(!z.isEmpty(s)) {
                for(Object object0: list0) {
                    Board board0 = (Board)object0;
                    if(A.areEqual(s, board0.getFldid())) {
                        v1 = list0.indexOf(board0);
                        break;
                    }
                }
            }
            if(v1 == -1) {
                ArrayList arrayList0 = z.createFilter(new String[]{cafeInfo0.getGrpid()});
                A.checkNotNullExpressionValue(arrayList0, "createFilter(...)");
                d d0 = this.g;
                if(d0 != null) {
                    d0.perfomeFiltering(arrayList0, new ob.i(this));
                }
            }
            v = v1;
        }
        h h1 = this.f;
        if(h1 != null) {
            h1.createBoardList(list0, v);
        }
    }

    public final d getAdapter() {
        return this.g;
    }

    public final h getHeaderView() {
        return this.f;
    }

    public final ListView getKeywordList() {
        return this.e;
    }

    public final r getListener() {
        return this.i;
    }

    public final Kd.d getProgress() {
        return (Kd.d)this.h.getValue();
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "v");
        if(view0.getId() == T0.error_layout_button_retry) {
            r r0 = this.i;
            if(r0 != null) {
                r0.onRequestData("LIST", "");
            }
        }
    }

    @Override  // ob.r
    public void onClick(View view0, Object object0) {
        r r0 = this.i;
        if(r0 != null) {
            r0.onClick(view0, object0);
        }
    }

    public final void onDestroy() {
        h h0 = this.f;
        if(h0 != null) {
            h0.onDestroy();
        }
    }

    @Override  // ob.r
    public void onRequestData(String s, Object object0) {
        A.checkNotNullParameter(s, "type");
        r r0 = this.i;
        if(r0 != null) {
            r0.onRequestData(s, object0);
        }
    }

    @Override  // ob.r
    public void onResultData(String s, Object object0) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(object0, "object");
        if(A.areEqual("FILTER", s)) {
            d d0 = this.g;
            if(d0 != null) {
                d0.perfomeFiltering(((ArrayList)object0), new ob.i(this));
            }
        }
    }

    public final void setAdapter(d d0) {
        this.g = d0;
    }

    public final void setHeaderView(h h0) {
        this.f = h0;
    }

    public final void setKeyword(String s) {
        A.checkNotNullParameter(s, "keyword");
        h h0 = this.f;
        if(h0 != null) {
            h0.setKeyword(s);
        }
    }

    public final void setKeywordList(ListView listView0) {
        this.e = listView0;
    }

    public final void setKeywordsListItem(Keywords keywords0, ArrayList arrayList0) {
        A.checkNotNullParameter(arrayList0, "filter");
        d d0 = this.g;
        if(d0 == null) {
            return;
        }
        d0.setHaveToNotifyChange(false);
        d0.clear();
        d0.addAll((keywords0 == null ? null : keywords0.getKeywords()));
        this.a();
        if(d0.isFltered()) {
            arrayList0 = d0.getFilterStr();
            A.checkNotNullExpressionValue(arrayList0, "getFilterStr(...)");
        }
        if(arrayList0.size() > 0) {
            d d1 = this.g;
            if(d1 != null) {
                d1.perfomeFiltering(arrayList0, new ob.i(this));
            }
        }
        else {
            this.b();
            d0.notifyDataSetChanged();
        }
    }

    public final void setListener(r r0) {
        this.i = r0;
    }

    public final void setSuggestKeywords(SuggestedKeywords suggestedKeywords0) {
        A.checkNotNullParameter(suggestedKeywords0, "result");
        h h0 = this.f;
        if(h0 != null) {
            h0.setSuggestKeywords(suggestedKeywords0);
        }
    }

    public final void showCafeList(Cafes cafes0) {
        A.checkNotNullParameter(cafes0, "cafes");
        h h0 = this.f;
        if(h0 != null) {
            List list0 = cafes0.getList();
            A.checkNotNullExpressionValue(list0, "getList(...)");
            h0.initCafeList(list0);
        }
        h h1 = this.f;
        if(h1 != null) {
            h1.showCafeList();
        }
    }

    public final void showErrorView(ErrorLayoutType errorLayoutType0) {
        A.checkNotNullParameter(errorLayoutType0, "errorLayoutType");
        this.c(errorLayoutType0);
        d d0 = this.g;
        if(d0 != null) {
            d0.clear();
        }
        this.b();
    }
}


package F9;

import Ab.b;
import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ArrayAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.search.g;
import net.daum.android.cafe.activity.cafe.search.j;
import xd.m;

public final class o implements View.OnClickListener {
    public final int b;
    public final t c;

    public o(t t0, int v) {
        this.b = v;
        this.c = t0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            ((j)this.c.b).expandHeaderView();
            return;
        }
        int v = view0.getId();
        t t0 = this.c;
        if(v == T0.fragment_search_button_select_search_area) {
            ArrayList arrayList0 = t0.c(t0.f);
            Context context0 = t0.getContext();
            A.checkNotNullExpressionValue(context0, "getContext(...)");
            m m0 = new m(context0, 0, 2, null).setTitle(Z0.SearchContent_title_select_search_area);
            Object object0 = t0.i.getTag();
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
            db.m m1 = new db.m();
            m1.initialize(t0.getContext(), db.o.getBuilder());
            m1.setItem(arrayList0);
            m1.setSelectedPosition(((int)(((Integer)object0))));
            m0.setAdapter(m1, new p(t0, arrayList0, 1)).setCancelable(true).show();
            g g0 = t0.d;
            if(t0.f.isBoardArticle()) {
                g0.clickRangeOption();
                return;
            }
            if(t0.f.isBoardComment()) {
                g0.clickCommentRangeOption();
                return;
            }
            if(t0.f.isMemoArticle()) {
                g0.clickMemoRangeOption();
                return;
            }
            if(t0.f.isMemoComment()) {
                g0.clickMemoCommentRangeOption();
            }
        }
        else if(v == T0.fragment_search_button_selected_headcont) {
            if(t0.u.size() > 1) {
                ArrayAdapter arrayAdapter0 = new ArrayAdapter(t0.getContext(), V0.item_cafe_flatdialog_list, 0x1020014, t0.u);
                Context context1 = t0.getContext();
                A.checkNotNullExpressionValue(context1, "getContext(...)");
                new m(context1, 0, 2, null).setTitle(Z0.SearchContent_title_select_head_cont).setAdapter(arrayAdapter0, new b(t0, 4)).setCancelable(true).show();
            }
        }
        else if(v == T0.fragment_search_button_select_sort_type) {
            ArrayList arrayList1 = t0.e(t0.f);
            Context context2 = t0.getContext();
            A.checkNotNullExpressionValue(context2, "getContext(...)");
            m m2 = new m(context2, 0, 2, null).setTitle(Z0.SearchContent_title_select_sorttype);
            Object object1 = t0.j.getTag();
            A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Int");
            db.m m3 = new db.m();
            m3.initialize(t0.getContext(), db.o.getBuilder());
            m3.setItem(arrayList1);
            m3.setSelectedPosition(((int)(((Integer)object1))));
            m2.setAdapter(m3, new p(t0, arrayList1, 0)).setCancelable(true).show();
            g g1 = t0.d;
            if(t0.f.isBoardArticle() || t0.f.isMemoArticle()) {
                g1.clickSortOption();
            }
            else if(t0.f.isBoardComment() || t0.f.isMemoComment()) {
                g1.clickCommentSortOption();
            }
        }
        else if(v == T0.fragment_search_button_go_keyword) {
            ((j)t0.b).requestGoKeywordNotice();
            t0.d.clickKeywordNotiEmptyView();
        }
    }
}


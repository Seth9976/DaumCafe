package F9;

import E9.b;
import J7.m;
import Md.c;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Spanned;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.animation.j0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.search.content.list.SearchType;
import net.daum.android.cafe.activity.cafe.search.f;
import net.daum.android.cafe.activity.cafe.search.g;
import net.daum.android.cafe.activity.cafe.search.s;
import net.daum.android.cafe.activity.cafe.search.v;
import net.daum.android.cafe.extension.C;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.search.SearchArticleEntity;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;
import u0.h;

public final class t extends RelativeLayout implements b {
    public static final int $stable = 8;
    public final f b;
    public final boolean c;
    public final g d;
    public SearchArticleEntity e;
    public SearchType f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final LinearLayout k;
    public final TextView l;
    public final RecyclerView m;
    public final l n;
    public ArrayList o;
    public final String[] p;
    public final String[] q;
    public final String[] r;
    public final String[] s;
    public final String[] t;
    public ArrayList u;
    public String v;
    public String w;
    public v x;

    public t(Context context0, f f0, int v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(f0, "bridge");
        super(context0);
        this.b = f0;
        this.d = new g();
        this.f = SearchType.BOARD_ARTICLE;
        this.p = new String[]{"subject", "onlytitle", "writer"};
        this.q = new String[]{"content", "nick"};
        this.r = new String[]{"cmtContent", "cmtNicknameNgram"};
        this.s = new String[]{"0", "1", "2"};
        this.t = new String[]{"newest", "accuracy"};
        this.u = new ArrayList();
        this.v = "";
        this.w = "";
        this.x = s.from$default(v.Companion, null, null, 3, null);
        boolean z = false;
        o o0 = new o(this, 0);
        if(v == 0) {
            z = true;
        }
        this.c = z;
        View.inflate(context0, (z ? V0.layout_search_contents_result : V0.layout_search_contents_comment_result), this);
        this.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        View view0 = this.findViewById(T0.fragment_search_text_result_count);
        A.checkNotNull(view0, "null cannot be cast to non-null type android.widget.TextView");
        this.g = (TextView)view0;
        View view1 = this.findViewById(T0.fragment_search_button_selected_headcont);
        A.checkNotNull(view1, "null cannot be cast to non-null type android.widget.TextView");
        this.h = (TextView)view1;
        View view2 = this.findViewById(T0.fragment_search_button_select_search_area);
        A.checkNotNull(view2, "null cannot be cast to non-null type android.widget.TextView");
        this.i = (TextView)view2;
        View view3 = this.findViewById(T0.fragment_search_button_select_sort_type);
        A.checkNotNull(view3, "null cannot be cast to non-null type android.widget.TextView");
        this.j = (TextView)view3;
        View view4 = this.findViewById((z ? T0.fragment_search_list_result_contents : T0.fragment_search_list_result_contents_comment));
        A.checkNotNull(view4, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        this.m = (RecyclerView)view4;
        View view5 = this.findViewById(T0.fragment_search_layout_empty_result);
        A.checkNotNull(view5, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.k = (LinearLayout)view5;
        View view6 = this.findViewById(T0.fragment_search_text_empty_result);
        A.checkNotNull(view6, "null cannot be cast to non-null type android.widget.TextView");
        this.l = (TextView)view6;
        View view7 = this.findViewById(T0.fragment_search_button_go_keyword);
        A.checkNotNull(view7, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView)view1).setOnClickListener(o0);
        j.applyAccessibilityInfo$default(((TextView)view1), G.getOrCreateKotlinClass(Button.class), null, null, null, null, null, 62, null);
        ((TextView)view2).setOnClickListener(o0);
        j.applyAccessibilityInfo$default(((TextView)view2), G.getOrCreateKotlinClass(Button.class), null, null, null, null, null, 62, null);
        ((TextView)view3).setOnClickListener(o0);
        j.applyAccessibilityInfo$default(((TextView)view2), G.getOrCreateKotlinClass(Button.class), null, null, null, null, null, 62, null);
        ((TextView)view7).setOnClickListener(o0);
        l l0 = new l(null, null, null, 7, null);
        this.n = l0;
        l0.setOnArticleItemClickListener(new q(this, 0));
        l l1 = this.n;
        if(l1 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            l1 = null;
        }
        l1.setOnCommentItemClickListener(new q(this, 1));
        l l2 = this.n;
        if(l2 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            l2 = null;
        }
        l2.setMoreLoadListener(new F9.s(this));
        l l3 = this.n;
        if(l3 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            l3 = null;
        }
        ((RecyclerView)view4).setAdapter(l3);
        ((RecyclerView)view4).setLayoutManager(new LinearLayoutManager(this.getContext()));
        ((RecyclerView)view4).setItemAnimator(new m());
        ((RecyclerView)view4).addItemDecoration(new c(this.getContext()));
        ((RecyclerView)view4).setOnTouchListener(new r(this, 0));
        t9.f.newInstance(this, ((RecyclerView)view4), new o(this, 1)).noUseAutoHide().attach();
        this.setImportantForAccessibility(2);
        this.j(null, 0);
        this.l(null, 0);
        this.i(null);
    }

    public static void a(t t0, DialogInterface dialogInterface0, int v) {
        String s;
        A.checkNotNullParameter(dialogInterface0, "dialog");
        t0.setHeadContFromDialog(((String)t0.u.get(v)));
        dialogInterface0.dismiss();
        t0.g();
        Object object0 = t0.i.getTag();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
        if(((int)(((Integer)object0))) != 0) {
            ArrayList arrayList0 = t0.o;
            if(arrayList0 == null) {
                s = "";
            }
            else {
                s = (String)arrayList0.get(0);
                if(s == null) {
                    s = "";
                }
            }
            t0.j(s, 0);
            x0.showToast(t0.getContext(), Z0.SearchContent_toast_reset_search_area);
        }
        ((net.daum.android.cafe.activity.cafe.search.j)t0.b).requestResultViewInnerSearch();
    }

    public static final f access$getBridge$p(t t0) {
        return t0.b;
    }

    public static final RecyclerView access$getListView$p(t t0) {
        return t0.m;
    }

    public final void b() {
        g g0 = this.d;
        if(this.f.isBoardArticle()) {
            g0.clickArticleItem();
            return;
        }
        if(this.f.isBoardComment()) {
            g0.clickCommentItem();
            return;
        }
        if(this.f.isMemoArticle()) {
            g0.clickMemoArticleItem();
            return;
        }
        if(this.f.isMemoComment()) {
            g0.clickMemoCommentItem();
        }
    }

    public final ArrayList c(SearchType searchType0) {
        ArrayList arrayList0 = new ArrayList();
        if(searchType0 == SearchType.BOARD_ARTICLE) {
            String s = this.getResources().getString(Z0.SearchContent_item_select_search_area_all);
            A.checkNotNullExpressionValue(s, "getString(...)");
            arrayList0.add(s);
            String s1 = this.getResources().getString(Z0.SearchContent_item_select_search_area_title);
            A.checkNotNullExpressionValue(s1, "getString(...)");
            arrayList0.add(s1);
            String s2 = this.getResources().getString(Z0.SearchContent_item_select_search_area_writer);
            A.checkNotNullExpressionValue(s2, "getString(...)");
            arrayList0.add(s2);
        }
        else if(searchType0 == SearchType.BOARD_COMMENT || searchType0 == SearchType.MEMO_COMMENT) {
            String s5 = this.getResources().getString(Z0.SearchContent_item_select_comment_search_area_contents);
            A.checkNotNullExpressionValue(s5, "getString(...)");
            arrayList0.add(s5);
            String s6 = this.getResources().getString(Z0.SearchContent_item_select_comment_search_area_writer);
            A.checkNotNullExpressionValue(s6, "getString(...)");
            arrayList0.add(s6);
        }
        else if(searchType0 == SearchType.MEMO_ARTICLE) {
            String s3 = this.getResources().getString(Z0.SearchContent_item_select_memo_search_area_contents);
            A.checkNotNullExpressionValue(s3, "getString(...)");
            arrayList0.add(s3);
            String s4 = this.getResources().getString(Z0.SearchContent_item_select_memo_search_area_writer);
            A.checkNotNullExpressionValue(s4, "getString(...)");
            arrayList0.add(s4);
        }
        this.o = arrayList0;
        return arrayList0;
    }

    public final String d(int v) {
        SearchType searchType0 = this.f;
        if(searchType0 == SearchType.BOARD_ARTICLE) {
            String[] arr_s = this.p;
            if(v < arr_s.length) {
                return arr_s[v];
            }
        }
        if(searchType0 == SearchType.BOARD_COMMENT) {
            String[] arr_s1 = this.r;
            if(v < arr_s1.length) {
                return arr_s1[v];
            }
        }
        if(searchType0 == SearchType.MEMO_COMMENT || searchType0 == SearchType.MEMO_ARTICLE) {
            return v >= this.q.length ? "" : this.q[v];
        }
        return "";
    }

    public final ArrayList e(SearchType searchType0) {
        ArrayList arrayList0 = new ArrayList();
        if(searchType0 == SearchType.BOARD_ARTICLE) {
            String s = this.getResources().getString(Z0.SearchContent_item_select_sorttype_newest);
            A.checkNotNullExpressionValue(s, "getString(...)");
            arrayList0.add(s);
            String s1 = this.getResources().getString(Z0.SearchContent_item_select_sorttype_accuracy);
            A.checkNotNullExpressionValue(s1, "getString(...)");
            arrayList0.add(s1);
            String s2 = this.getResources().getString(Z0.SearchContent_item_select_sorttype_comments);
            A.checkNotNullExpressionValue(s2, "getString(...)");
            arrayList0.add(s2);
            return arrayList0;
        }
        if(searchType0 == SearchType.BOARD_COMMENT) {
            String s3 = this.getResources().getString(Z0.SearchContent_item_select_sorttype_newest);
            A.checkNotNullExpressionValue(s3, "getString(...)");
            arrayList0.add(s3);
            String s4 = this.getResources().getString(Z0.SearchContent_item_select_sorttype_accuracy);
            A.checkNotNullExpressionValue(s4, "getString(...)");
            arrayList0.add(s4);
        }
        return arrayList0;
    }

    public final void f() {
        this.v = "";
        this.i(this.getContext().getString(Z0.SearchContent_title_select_head_cont));
    }

    public final void g() {
        SearchArticleEntity searchArticleEntity0 = new SearchArticleEntity(null, null, null, null, 0, 0, null, null, null, 0, null, 0, 0xFFF, null);
        searchArticleEntity0.setPageNum(1);
        searchArticleEntity0.setLastmemoid(-1);
        searchArticleEntity0.setLastnick("");
        searchArticleEntity0.setLastid(-1);
        searchArticleEntity0.setListNum(20);
        this.e = searchArticleEntity0;
    }

    @Override  // E9.b
    public SearchArticleEntity getSearchArticleEntity() {
        String s;
        SearchArticleEntity searchArticleEntity0 = this.e;
        if(searchArticleEntity0 != null) {
            if(this.v.length() == 0) {
                Object object0 = this.i.getTag();
                A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
                searchArticleEntity0.setSearchType(this.d(((int)(((Integer)object0)))));
            }
            else {
                searchArticleEntity0.setHeadContent(this.v);
            }
            Object object1 = this.j.getTag();
            A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Int");
            int v = (int)(((Integer)object1));
            SearchType searchType0 = this.f;
            if(searchType0 == SearchType.BOARD_ARTICLE) {
                String[] arr_s = this.s;
                if(v < arr_s.length) {
                    s = arr_s[v];
                    searchArticleEntity0.setSortType(s);
                    return searchArticleEntity0;
                }
                goto label_17;
            }
            else {
            label_17:
                if(searchType0 == SearchType.BOARD_COMMENT) {
                    String[] arr_s1 = this.t;
                    s = v < arr_s1.length ? arr_s1[v] : "";
                }
                else {
                    s = "";
                }
            }
            searchArticleEntity0.setSortType(s);
            return searchArticleEntity0;
        }
        return null;
    }

    public final void h(String s, boolean z) {
        int v = 8;
        this.m.setVisibility((z ? 8 : 0));
        if(z) {
            v = 0;
        }
        this.k.setVisibility(v);
        if(z) {
            ((net.daum.android.cafe.activity.cafe.search.j)this.b).expandHeaderView();
            Spanned spanned0 = z.getTemplateMessage(this.getContext(), Z0.SearchContent_text_result_empty, new String[]{x.toHexColor(h.getColor(this.getContext(), Q0.type_red)), z.cutStringUpperCase2Byte(s, 42)});
            this.l.setText(spanned0);
        }
    }

    @Override  // E9.b
    public boolean hasResult(String s, v v0) {
        A.checkNotNullParameter(s, "currentQuery");
        A.checkNotNullParameter(v0, "uiState");
        if(A.areEqual(s, this.w) && A.areEqual(this.x, v0)) {
            l l0 = this.n;
            if(l0 == null) {
                A.throwUninitializedPropertyAccessException("adapter");
                l0 = null;
            }
            return l0.getItemCount() > 0;
        }
        return false;
    }

    public final void i(String s) {
        TextView textView0 = this.h;
        if(s != null) {
            textView0.setText(s);
        }
        textView0.setContentDescription(textView0.getContext().getString(Z0.acc_select_head_cont, new Object[]{textView0.getText()}));
    }

    public final void j(String s, Integer integer0) {
        TextView textView0 = this.i;
        if(s != null) {
            textView0.setText(s);
        }
        if(integer0 != null) {
            textView0.setTag(integer0.intValue());
        }
        textView0.setContentDescription(textView0.getContext().getString(Z0.acc_search_range, new Object[]{textView0.getText()}));
    }

    public final void k(Articles articles0) {
        List list0 = articles0.getArticle();
        if(list0.isEmpty()) {
            return;
        }
        if(this.f.isNormalBoard()) {
            SearchArticleEntity searchArticleEntity0 = this.e;
            if(searchArticleEntity0 != null) {
                searchArticleEntity0.setPageNum(searchArticleEntity0.getPageNum() + 1);
            }
        }
        else {
            Article article0 = (Article)j0.l(1, list0);
            SearchArticleEntity searchArticleEntity1 = this.e;
            if(searchArticleEntity1 != null) {
                searchArticleEntity1.setLastmemoid((this.f.isMemoArticle() ? article0.getDataid() : article0.getParid()));
                searchArticleEntity1.setLastnick(article0.getUsername());
                searchArticleEntity1.setLastid(article0.getDataid());
            }
        }
    }

    public final void l(String s, Integer integer0) {
        TextView textView0 = this.j;
        if(s != null) {
            textView0.setText(s);
        }
        if(integer0 != null) {
            textView0.setTag(integer0.intValue());
        }
        textView0.setContentDescription(textView0.getContext().getString(Z0.acc_sort_criteria, new Object[]{textView0.getText()}));
    }

    @Override  // E9.b
    public void resultEmptyViewBottomPadding(int v) {
        this.k.setPadding(0, 0, 0, v);
    }

    @Override  // E9.b
    public void setDefaultParamsWith(SearchType searchType0, v v0) {
        A.checkNotNullParameter(searchType0, "searchType");
        A.checkNotNullParameter(v0, "uiState");
        this.x = v0;
        Board board0 = v0.getSelectedBoard();
        int v1 = 8;
        TextView textView0 = this.h;
        if(board0 == null || board0.getHeadConts() == null || board0.getHeadConts().getHeadCont().size() <= 0 || !searchType0.isBoardArticle()) {
            ArrayList arrayList1 = new ArrayList();
            arrayList1.add(0, this.getResources().getString(Z0.SearchContent_item_emtpy_head_cont));
            this.u = arrayList1;
            this.f();
            textView0.setVisibility(8);
        }
        else {
            ArrayList arrayList0 = new ArrayList();
            List list0 = board0.getHeadConts().getHeadCont();
            A.checkNotNullExpressionValue(list0, "getHeadCont(...)");
            arrayList0.addAll(list0);
            String s = this.getResources().getString(Z0.SearchContent_item_emtpy_head_cont);
            A.checkNotNullExpressionValue(s, "getString(...)");
            arrayList0.add(0, s);
            this.u = arrayList0;
            textView0.setVisibility(0);
            if(this.v.length() <= 0 || !this.u.contains(this.v)) {
                this.f();
            }
            else {
                this.i(this.v);
            }
        }
        Object object0 = this.i.getTag();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
        int v2 = (int)(((Integer)object0));
        if(this.c) {
            SearchType searchType1 = SearchType.BOARD_ARTICLE;
            SearchType searchType2 = this.f;
            if(searchType1 == searchType2 && SearchType.MEMO_ARTICLE == searchType0) {
                if(v2 > 0) {
                    --v2;
                }
                this.j(((String)this.c(searchType0).get(v2)), v2);
            }
            else if(SearchType.MEMO_ARTICLE == searchType2 && searchType1 == searchType0) {
                this.j(((String)this.c(searchType0).get(v2 + 1)), ((int)(v2 + 1)));
            }
        }
        else {
            this.j(((String)this.c(searchType0).get(v2)), null);
        }
        this.g();
        this.f = searchType0;
        if(searchType0 != SearchType.MEMO_ARTICLE && searchType0 != SearchType.MEMO_COMMENT) {
            v1 = 0;
        }
        this.j.setVisibility(v1);
    }

    private final void setHeadContFromDialog(String s) {
        if(A.areEqual(this.getResources().getString(Z0.SearchContent_item_emtpy_head_cont), s)) {
            this.f();
            return;
        }
        this.i(s);
        this.v = s;
    }

    @Override  // E9.b
    public void setHeadContOnce(SearchType searchType0, String s, String s1) {
        A.checkNotNullParameter(searchType0, "searchType");
        A.checkNotNullParameter(s, "selectedHeadCont");
        A.checkNotNullParameter(s1, "selectedSortOption");
        this.v = s;
        if(s1.length() > 0) {
            int v = Integer.parseInt(s1);
            this.l(((String)this.e(searchType0).get(v)), v);
        }
    }

    @Override  // E9.b
    public void setMoreItemRetryMode() {
        l l0 = this.n;
        l l1 = null;
        if(l0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            l0 = null;
        }
        int v = l0.getItemCount();
        l l2 = this.n;
        if(l2 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            l2 = null;
        }
        l2.setMoreItemRetryMode(true);
        l l3 = this.n;
        if(l3 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        else {
            l1 = l3;
        }
        l1.notifyItemChanged(v - 1);
        f1 f10 = this.m.getLayoutManager();
        A.checkNotNull(f10, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        n n0 = new n(((LinearLayoutManager)f10), v - 1, this, 0);
        this.m.post(n0);
    }

    @Override  // E9.b
    public void showEmptyResultLayout(String s) {
        A.checkNotNullParameter(s, "query");
        this.h(s, true);
    }

    @Override  // E9.b
    public void updateData(Articles articles0, String s) {
        A.checkNotNullParameter(articles0, "articles");
        A.checkNotNullParameter(s, "query");
        TextView textView0 = this.g;
        l l0 = null;
        if(this.f == SearchType.BOARD_ARTICLE || this.f == SearchType.BOARD_COMMENT) {
            String s1 = C.getFormattedCount(articles0.getTotalSize());
            String s2 = this.getContext().getString(Z0.SearchContent_text_result_count, new Object[]{s1});
            A.checkNotNullExpressionValue(s2, "getString(...)");
            textView0.setText(U.fromHtml$default(U.setFontColor(s2, s1, h.getColor(this.getContext(), Q0.type_red)), null, 1, null));
        }
        else {
            textView0.setText(Z0.SearchContent_text_result);
        }
        this.w = s;
        this.m.scrollToPosition(0);
        l l1 = this.n;
        if(l1 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            l1 = null;
        }
        SearchType searchType0 = this.f;
        Object object0 = this.i.getTag();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
        l1.initConditions(searchType0, this.d(((int)(((Integer)object0)))), this.x.isAllBoard());
        l l2 = this.n;
        if(l2 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        else {
            l0 = l2;
        }
        l0.setData(articles0);
        this.h(s, articles0.getArticle().isEmpty());
        this.k(articles0);
    }

    @Override  // E9.b
    public void updateMoreData(Articles articles0) {
        A.checkNotNullParameter(articles0, "articles");
        l l0 = this.n;
        if(l0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            l0 = null;
        }
        List list0 = articles0.getArticle();
        A.checkNotNullExpressionValue(list0, "getArticle(...)");
        l0.addData(list0);
        this.k(articles0);
    }
}


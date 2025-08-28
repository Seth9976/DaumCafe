package e9;

import Kd.c;
import Pd.f;
import a9.a;
import android.view.View;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AbsListView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.Toast;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.glance.session.m;
import androidx.lifecycle.N0;
import java.util.List;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.admin.ManagementArticleFragment;
import net.daum.android.cafe.activity.cafe.articlelist.read.n;
import net.daum.android.cafe.activity.cafe.i0;
import net.daum.android.cafe.activity.cafe.p0;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import net.daum.android.cafe.widget.list.MoreListView;
import net.daum.android.cafe.widget.list.PullDownRefreshWrapper;
import wd.d;
import wd.e;

public final class g implements AbsListView.OnScrollListener, AdapterView.OnItemClickListener, d, e {
    public final O b;
    public final h c;
    public final net.daum.android.cafe.activity.cafe.O d;
    public CafeLayout e;
    public PullDownRefreshWrapper f;
    public c g;
    public MoreListView h;
    public ErrorLayout i;
    public final a j;
    public ErrorLayoutType k;
    public f l;
    public ManagementArticleFragment m;
    public final e9.c n;
    public final e9.e o;

    public g(J j0, n n0) {
        super();
        this.k = ErrorLayoutType.NONE;
        this.n = new e9.c(this);
        this.o = new e9.e(this);
        O o0 = j0.requireActivity();
        this.b = o0;
        this.d = (net.daum.android.cafe.activity.cafe.O)new N0(o0).get(net.daum.android.cafe.activity.cafe.O.class);
        this.c = (h)new N0(j0).get(h.class);
        a a0 = new a();
        this.j = a0;
        a0.setReadUnreadExecutorManager(n0);
    }

    public void afterSetContentView(View view0) {
        if(view0 == null) {
            return;
        }
        this.h = (MoreListView)view0.findViewById(T0.fragment_manage_article_list);
        this.e = (CafeLayout)view0.findViewById(T0.cafe_layout);
        this.i = (ErrorLayout)view0.findViewById(T0.fragment_manage_article_error_layout);
        this.f = (PullDownRefreshWrapper)view0.findViewById(T0.fragment_manage_article_layout_refresh_list);
        c c0 = c.getInstance(this.b);
        this.g = c0;
        c0.afterSetContentView();
    }

    public void collapseLastOpen() {
        this.l.collapseLastOpen();
    }

    public void doAfterViews(ManagementArticleFragment managementArticleFragment0) {
        this.m = managementArticleFragment0;
        this.afterSetContentView(managementArticleFragment0.getView());
        this.e.setOnClickNavigationBarMenuListener(this.n);
        this.f.setPullDownRefreshListListener(this.m);
        m m0 = new m(9);
        this.j.initialize(this.b, m0);
        f f0 = new f(this.j);
        this.l = f0;
        this.h.setAdapter(f0);
        this.h.setOnScrollListener(this);
        this.h.setOnItemClickListener(this);
        this.i.setOnButtonClickListener(new e9.d(this));
        this.c.getManageArticleEvent().observe(this.m, new com.kakao.keditor.plugin.pluginspec.html.editor.a(this, 2));
    }

    public void endLoading() {
        this.f.endLoading();
    }

    public void hideErrorLayout() {
        this.k = ErrorLayoutType.NONE;
        this.i.hide();
        this.f.setVisibility(0);
    }

    public boolean isEmptyData() {
        return this.j.isEmpty();
    }

    public void moveArticle(Article article0) {
        this.collapseLastOpen();
        int v = this.j.getPosition(article0);
        this.j.replace(article0, v);
    }

    public void onDestroy() {
        c c0 = this.g;
        if(c0 != null) {
            c0.dismiss();
            this.g = null;
        }
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        Article article0 = (Article)view0.getTag();
        if(article0 == null) {
            return;
        }
        int v2 = view0.getId();
        net.daum.android.cafe.activity.cafe.O o0 = this.d;
        if(v2 == T0.item_article_comment_layout) {
            o0.cafeGoAction(new p0(article0));
            return;
        }
        if(v2 == T0.item_manage_article_layout_manage_siren) {
            this.m.goSpamReport(article0);
            return;
        }
        if(v2 == T0.item_manage_article_layout_manage_delete) {
            this.m.deleteArticle(article0);
            return;
        }
        if(v2 == T0.item_manage_article_layout_manage_move) {
            this.m.moveArticle(article0);
            return;
        }
        article0.setMode("M");
        o0.cafeGoAction(new i0(article0));
    }

    @Override  // android.widget.AbsListView$OnScrollListener
    public void onScroll(AbsListView absListView0, int v, int v1, int v2) {
    }

    @Override  // android.widget.AbsListView$OnScrollListener
    public void onScrollStateChanged(AbsListView absListView0, int v) {
    }

    @Override  // wd.d
    public void onUpdateData(Object object0) {
        this.onUpdateData(((List)object0));
    }

    public void onUpdateData(List list0) {
        a a0 = this.j;
        if(a0.isEmpty() && list0.isEmpty()) {
            this.showErrorLayout(ErrorLayoutType.EMPTY_MANAGE_ARTICLE);
            return;
        }
        this.hideErrorLayout();
        this.collapseLastOpen();
        a0.clear();
        a0.addAll(list0);
    }

    @Override  // wd.e
    public void onUpdateMoreData(Object object0) {
        this.onUpdateMoreData(((List)object0));
    }

    public void onUpdateMoreData(List list0) {
        this.h.endLoading();
        this.j.addAll(list0);
    }

    public void removeArticle(Article article0) {
        this.collapseLastOpen();
        this.j.remove(article0);
        if(this.j.getCount() == 0) {
            this.m.refresh();
        }
    }

    public void restoreErrorLayout() {
        ErrorLayoutType errorLayoutType0 = this.k;
        if(errorLayoutType0 != ErrorLayoutType.NONE) {
            this.showErrorLayout(errorLayoutType0);
            return;
        }
        this.hideErrorLayout();
    }

    public void setMoreListviewListener(Gd.c c0) {
        this.h.setMoreListListener(c0);
    }

    public void showBoardSelectDialog(List list0) {
        if(!list0.isEmpty()) {
            String[] arr_s = new String[list0.size()];
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                arr_s[v1] = ((Board)list0.get(v1)).getName();
            }
            new xd.m(this.b).setTitle(Z0.select_board).setItems(arr_s, new Bb.m(7, this, list0)).setCancelable(true).create().show();
            return;
        }
        this.showToast(Z0.toast_no_correct_move_board);
    }

    public void showErrorLayout(ErrorLayoutType errorLayoutType0) {
        this.k = errorLayoutType0;
        this.i.show(errorLayoutType0);
        this.f.setVisibility(8);
    }

    public void showToast(int v) {
        Toast.makeText(this.b, v, 0).show();
    }

    public void startProgress() {
        this.g.show();
    }

    public void stopProgress() {
        this.g.hide();
    }
}


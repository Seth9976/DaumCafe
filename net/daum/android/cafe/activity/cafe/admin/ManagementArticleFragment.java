package net.daum.android.cafe.activity.cafe.admin;

import Ab.b;
import Ab.f;
import Gd.h;
import Q8.d;
import Q8.q;
import Z8.a;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import b9.e;
import e9.g;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.util.d0;
import xd.m;

public class ManagementArticleFragment extends a implements h {
    public static final String TAG = "ManagementArticleFragment";
    public String q;
    public String r;
    public g s;
    public e t;
    public ReadStateManager u;

    public ManagementArticleFragment() {
        super();
    }

    public void deleteArticle(Article article0) {
        if(d0.INSTANCE.hasAdminOrAdminViewPerm(article0.getMember())) {
            return;
        }
        new d().deleteArticle(this.requireActivity(), this.getArticle(article0), new Bd.g(this, 10));
    }

    public Article getArticle(Article article0) {
        CafeInfo cafeInfo0 = new CafeInfo();
        cafeInfo0.setGrpcode(this.r);
        article0.setCafeInfo(cafeInfo0);
        return article0;
    }

    public void goSpamReport(Article article0) {
        new q().doActionWithGrpId(this.requireActivity(), article0, this.q);
    }

    public void loadArticle() {
        this.t.loadManagementArticles();
    }

    public void moveArticle(String s) {
        this.t.moveArticle(s);
    }

    public void moveArticle(Article article0) {
        if(d0.INSTANCE.hasAdminOrAdminViewPerm(article0.getMember())) {
            return;
        }
        this.t.setMoveArticle(article0);
        new m(this.getContext()).setTitle(Z0.article_move_dialog_title).setPositiveButton(Z0.confirmation, new b(this, 5)).setNegativeButton(Z0.cancel, new f(24)).show();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        if(this.s.isEmptyData()) {
            this.t.loadManagementArticles();
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        Bundle bundle1 = this.getArguments();
        if(bundle1 != null) {
            this.r = bundle1.getString("GRPCODE");
            this.q = bundle1.getString("GRPID");
        }
        g g0 = new g(this, this.u.getReadUnreadExecutorManager());
        this.s = g0;
        this.t = new e(this.r, this.q, g0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        return layoutInflater0.inflate(V0.fragment_manage_article, viewGroup0, false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroy() {
        this.s.onDestroy();
        super.onDestroy();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.s.restoreErrorLayout();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        this.s.doAfterViews(this);
        this.t.initMoreListListener();
    }

    @Override  // Gd.h
    public void refresh() {
        this.t.loadManagementArticles();
    }
}


package net.daum.android.cafe.activity.setting.interest;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import ib.e;
import java.util.List;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.model.interest.InterestArticleList;
import net.daum.android.cafe.model.interest.InterestArticleResult;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import xd.m;

public class f extends a implements jb.a {
    public static final String TAG = "f";
    public e q;
    public boolean r;
    public d s;

    public f() {
        super();
    }

    public static f newInstance(boolean z) {
        Bundle bundle0 = new Bundle();
        bundle0.putBoolean("IS_DISABLED_PUSH", z);
        f f0 = new f();
        f0.setArguments(bundle0);
        return f0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        this.r = this.getArguments().getBoolean("IS_DISABLED_PUSH");
        super.onCreate(bundle0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        View view0 = layoutInflater0.inflate(V0.fragment_interest_article_setting, viewGroup0, false);
        this.q = new e(this.getActivity(), view0, this);
        return view0;
    }

    @Override  // jb.a
    public void onDeleteInterestArticle(InterestArticleResult interestArticleResult0) {
        this.q.onDeleteInterestArticle(interestArticleResult0.getGrpcode(), interestArticleResult0.getFldid(), interestArticleResult0.getDataid());
    }

    @Override  // jb.a
    public void onFailed(ErrorLayoutType errorLayoutType0) {
        this.q.onFailed(errorLayoutType0);
    }

    @Override  // jb.a
    public void onGetCafeList(List list0) {
        this.q.onGetCafeList(list0);
    }

    @Override  // jb.a
    public void onGetInterestArticleList(InterestArticleList interestArticleList0) {
        this.q.onGetInterestArticleList(interestArticleList0);
    }

    @Override  // jb.a
    public void onGetMoreInterestArticleList(InterestArticleList interestArticleList0) {
        this.q.onGetMoreInterestArticleList(interestArticleList0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        d.launchWithLifecycle(this.s, this, new o(this, 24));
        if(this.r) {
            Context context0 = this.getContext();
            if(C0.isEnableToShowDialog(context0)) {
                new m(context0).setTitle(Z0.InterestArticleSettingFragment_disabled_push_dialog_message).setPositiveButton(Z0.ok, new net.daum.android.cafe.activity.setting.interest.e(this)).setCancelable(false).show();
            }
        }
        else {
            this.q.loadInterestArticleList();
        }
    }
}


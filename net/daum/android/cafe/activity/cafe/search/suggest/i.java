package net.daum.android.cafe.activity.cafe.search.suggest;

import H9.a;
import Ib.X0;
import J7.m;
import android.content.Context;
import android.view.ViewGroup.LayoutParams;
import android.widget.RelativeLayout;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.activity.cafe.search.f;
import net.daum.android.cafe.activity.cafe.search.g;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.util.x0;

public final class i implements c {
    public static final int $stable = 8;
    public final X0 a;
    public final f b;
    public b c;
    public final a d;
    public final g e;

    public i(X0 x00, f f0) {
        A.checkNotNullParameter(x00, "binding");
        A.checkNotNullParameter(f0, "bridge");
        super();
        this.a = x00;
        this.b = f0;
        this.e = new g();
        x00.rvSearchHistory.setHasFixedSize(true);
        m m0 = new m();
        x00.rvSearchHistory.setItemAnimator(m0);
        A.checkNotNullExpressionValue(x00.tvSearchHistoryReset, "tvSearchHistoryReset");
        net.daum.android.cafe.activity.cafe.search.suggest.g g0 = new net.daum.android.cafe.activity.cafe.search.suggest.g(this, 0);
        ViewKt.onClick$default(x00.tvSearchHistoryReset, 0L, 0, false, false, false, g0, 0x1F, null);
        a a0 = new a(new h(this));
        this.d = a0;
        x00.rvSearchHistory.setAdapter(a0);
    }

    public final void a() {
        this.a.tvSearchHistoryDesc.setText(Z0.SearchContent_text_empty_recent_history);
        A.checkNotNullExpressionValue(this.a.llSearchHistoryDesc, "llSearchHistoryDesc");
        this.a.llSearchHistoryDesc.setVisibility(0);
        A.checkNotNullExpressionValue(this.a.rvSearchHistory, "rvSearchHistory");
        this.a.rvSearchHistory.setVisibility(8);
        A.checkNotNullExpressionValue(this.a.tvSearchHistoryReset, "tvSearchHistoryReset");
        this.a.tvSearchHistoryReset.setVisibility(8);
    }

    public static final f access$getBridge$p(i i0) {
        return i0.b;
    }

    public static final b access$getPresenter$p(i i0) {
        return i0.c;
    }

    public static final g access$getSearchContentsClickCode$p(i i0) {
        return i0.e;
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.c
    public void displayHistoryLayout(boolean z) {
        X0 x00 = this.a;
        A.checkNotNullExpressionValue(x00.rlSearchHistory, "rlSearchHistory");
        x00.rlSearchHistory.setVisibility((z ? 0 : 8));
        A.checkNotNullExpressionValue(x00.rlSearchHistorySetting, "rlSearchHistorySetting");
        x00.rlSearchHistorySetting.setVisibility((z ? 0 : 8));
        if(!z) {
            A.checkNotNullExpressionValue(x00.llSearchHistoryDesc, "llSearchHistoryDesc");
            x00.llSearchHistoryDesc.setVisibility(8);
            return;
        }
        if(!x00.cbSearchHistorySetting.getChecked()) {
            this.showSearchHistoryOff();
            return;
        }
        x00.rvSearchHistory.scrollToPosition(0);
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.c
    public void displayHistoryResetButton(boolean z) {
        A.checkNotNullExpressionValue(this.a.tvSearchHistoryReset, "tvSearchHistoryReset");
        this.a.tvSearchHistoryReset.setVisibility((z ? 0 : 8));
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.c
    public boolean historyLayoutIsShowing() {
        A.checkNotNullExpressionValue(this.a.rlSearchHistory, "rlSearchHistory");
        return this.a.rlSearchHistory.getVisibility() == 0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.c
    public void initHistoryView(boolean z) {
        this.a.cbSearchHistorySetting.setChecked(z);
        o o0 = new o(this, 1);
        this.a.cbSearchHistorySetting.setListener(o0);
        if(!z) {
            this.showSearchHistoryOff();
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.c
    public void removeHistoryItem(String s) {
        A.checkNotNullParameter(s, "query");
        a a0 = this.d;
        a a1 = null;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            a0 = null;
        }
        a0.removeItem(s);
        a a2 = this.d;
        if(a2 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        else {
            a1 = a2;
        }
        if(a1.getItemCount() == 0) {
            this.a();
            this.displayHistoryResetButton(false);
            return;
        }
        A.checkNotNullExpressionValue(this.a.rvSearchHistory, "rvSearchHistory");
        this.a.rvSearchHistory.setVisibility(0);
        A.checkNotNullExpressionValue(this.a.llSearchHistoryDesc, "llSearchHistoryDesc");
        this.a.llSearchHistoryDesc.setVisibility(8);
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.c
    public void resetHistory() {
        this.a();
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.c
    public void setHistories(List list0) {
        A.checkNotNullParameter(list0, "searchHistories");
        if(list0.isEmpty()) {
            this.a();
            this.displayHistoryResetButton(false);
            return;
        }
        A.checkNotNullExpressionValue(this.a.rvSearchHistory, "rvSearchHistory");
        this.a.rvSearchHistory.setVisibility(0);
        A.checkNotNullExpressionValue(this.a.llSearchHistoryDesc, "llSearchHistoryDesc");
        this.a.llSearchHistoryDesc.setVisibility(8);
        this.displayHistoryResetButton(true);
        a a0 = this.d;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            a0 = null;
        }
        a0.updateData(list0);
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.c
    public void setPresenter(b b0) {
        A.checkNotNullParameter(b0, "presenter");
        this.c = b0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.c
    public void setlayoutTopMargin(int v) {
        RelativeLayout relativeLayout0 = this.a.rlSearchHistory;
        A.checkNotNullExpressionValue(relativeLayout0, "rlSearchHistory");
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = relativeLayout0.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        }
        ((q0.f)viewGroup$LayoutParams0).topMargin = v;
        relativeLayout0.setLayoutParams(((q0.f)viewGroup$LayoutParams0));
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.c
    public void showSearchHistoryOff() {
        this.a.tvSearchHistoryDesc.setText(Z0.SearchContent_text_not_use_recent_history);
        A.checkNotNullExpressionValue(this.a.llSearchHistoryDesc, "llSearchHistoryDesc");
        this.a.llSearchHistoryDesc.setVisibility(0);
        A.checkNotNullExpressionValue(this.a.rvSearchHistory, "rvSearchHistory");
        this.a.rvSearchHistory.setVisibility(8);
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.c
    public void showToast(String s) {
        A.checkNotNullParameter(s, "query");
        Context context0 = this.a.getRoot().getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        x0.showToast(context0, s);
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.c
    public void startSearch(String s) {
        A.checkNotNullParameter(s, "query");
    }
}


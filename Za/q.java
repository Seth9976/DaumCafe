package za;

import Ib.i0;
import Md.c;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.daimajia.swipe.SwipeLayout;
import com.kakao.adfit.ads.media.NativeAdBinder;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myhome.E;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.FollowingUser;
import net.daum.android.cafe.util.o0;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import ua.k;
import ua.n;
import v5.a;

public final class q {
    public static final int $stable;
    public static final o Companion;
    public final Context a;
    public final E b;
    public final k c;
    public i0 d;
    public LinearLayoutManager e;
    public s f;
    public n g;
    public final ua.o h;

    static {
        q.Companion = new o(null);
        q.$stable = 8;
    }

    public q(Context context0, E e0, k k0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(e0, "fragment");
        A.checkNotNullParameter(k0, "listener");
        super();
        this.a = context0;
        this.b = e0;
        this.c = k0;
        this.h = new ua.o(new net.daum.android.cafe.external.tiara.n(Section.top, Page.my_cafe, null, false, false, 28, null));
    }

    public final int a(String s, String s1) {
        n n0 = this.g;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("myFriendAdapter");
            n0 = null;
        }
        List list0 = n0.getData();
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            FollowingUser followingUser0 = (FollowingUser)list0.get(v1);
            if(A.areEqual(followingUser0.getGrpcode(), s) && A.areEqual(followingUser0.getUserid(), s1)) {
                return v1;
            }
        }
        return -1;
    }

    public static final i0 access$getBinding$p(q q0) {
        return q0.d;
    }

    public static final LinearLayoutManager access$getLayoutManager$p(q q0) {
        return q0.e;
    }

    public final void afterSetContentView(i0 i00) {
        A.checkNotNullParameter(i00, "binding");
        this.d = i00;
        this.doAfterViews();
    }

    public final void doAfterViews() {
        i0 i00 = this.d;
        i0 i01 = null;
        if(i00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i00 = null;
        }
        d d0 = new d(this, 15);
        i00.myFriendLayoutRefreshList.setOnRefreshListener(d0);
        n n0 = new n(this.c);
        this.g = n0;
        this.f = new s(new Q0[]{this.h, n0});
        Context context0 = this.a;
        this.e = new LinearLayoutManager(context0);
        i0 i02 = this.d;
        if(i02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i02 = null;
        }
        RecyclerView recyclerView0 = i02.myFriendList;
        s s0 = this.f;
        if(s0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            s0 = null;
        }
        recyclerView0.setAdapter(s0);
        i0 i03 = this.d;
        if(i03 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i03 = null;
        }
        Md.d d1 = new Md.d(0, 0);
        i03.myFriendList.addItemDecoration(d1);
        c c0 = new c(context0);
        c0.addIgnorePosition(n.Companion.getHEADER_POSITION());
        i0 i04 = this.d;
        if(i04 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i04 = null;
        }
        i04.myFriendList.addItemDecoration(c0);
        i0 i05 = this.d;
        if(i05 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i05 = null;
        }
        RecyclerView recyclerView1 = i05.myFriendList;
        LinearLayoutManager linearLayoutManager0 = this.e;
        if(linearLayoutManager0 == null) {
            A.throwUninitializedPropertyAccessException("layoutManager");
            linearLayoutManager0 = null;
        }
        recyclerView1.setLayoutManager(linearLayoutManager0);
        i0 i06 = this.d;
        if(i06 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i06 = null;
        }
        i06.myFriendList.clearOnScrollListeners();
        i0 i07 = this.d;
        if(i07 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i07 = null;
        }
        p p0 = new p(this);
        i07.myFriendList.addOnScrollListener(p0);
        i0 i08 = this.d;
        if(i08 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            i01 = i08;
        }
        a a0 = new a(this, 13);
        i01.myFriendErrorLayout.setOnButtonClickListener(a0);
    }

    public final void hideBizBoard() {
        this.h.clear();
    }

    public final void hideEmptyLayout() {
        i0 i00 = this.d;
        i0 i01 = null;
        if(i00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i00 = null;
        }
        i00.myFriendLayoutRefreshList.setVisibility(0);
        i0 i02 = this.d;
        if(i02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i02 = null;
        }
        i02.myFriendLayoutEmpty.getRoot().setVisibility(8);
        i0 i03 = this.d;
        if(i03 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            i01 = i03;
        }
        i01.myFriendErrorLayout.hide();
    }

    public final void hideErrorLayout() {
        i0 i00 = this.d;
        i0 i01 = null;
        if(i00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i00 = null;
        }
        i00.myFriendLayoutRefreshList.setVisibility(0);
        i0 i02 = this.d;
        if(i02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i02 = null;
        }
        i02.myFriendLayoutEmpty.getRoot().setVisibility(8);
        i0 i03 = this.d;
        if(i03 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            i01 = i03;
        }
        i01.myFriendErrorLayout.hide();
    }

    public final void onUpdateData(List list0) {
        A.checkNotNullParameter(list0, "data");
        if(list0.isEmpty()) {
            this.showEmptyLayout();
            return;
        }
        this.hideEmptyLayout();
        n n0 = this.g;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("myFriendAdapter");
            n0 = null;
        }
        n0.setDataList(list0);
    }

    public final void openSwipeItem(FollowingUser followingUser0) {
        A.checkNotNullParameter(followingUser0, "followingUser");
        String s = followingUser0.getGrpcode();
        A.checkNotNullExpressionValue(s, "getGrpcode(...)");
        String s1 = followingUser0.getUserid();
        A.checkNotNullExpressionValue(s1, "getUserid(...)");
        int v = this.a(s, s1);
        if(v == -1) {
            return;
        }
        n n0 = this.g;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("myFriendAdapter");
            n0 = null;
        }
        int v1 = n0.getItemCount();
        for(int v2 = 0; v2 < v1; ++v2) {
            LinearLayoutManager linearLayoutManager0 = this.e;
            if(linearLayoutManager0 == null) {
                A.throwUninitializedPropertyAccessException("layoutManager");
                linearLayoutManager0 = null;
            }
            View view0 = linearLayoutManager0.findViewByPosition(v2);
            if(view0 instanceof SwipeLayout && v2 != v + 1) {
                ((SwipeLayout)view0).close(true);
            }
        }
    }

    public final void removeItem(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "userId");
        int v = this.a(s, s1);
        if(v == -1) {
            return;
        }
        n n0 = this.g;
        n n1 = null;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("myFriendAdapter");
            n0 = null;
        }
        n0.removeItem(v);
        n n2 = this.g;
        if(n2 == null) {
            A.throwUninitializedPropertyAccessException("myFriendAdapter");
        }
        else {
            n1 = n2;
        }
        if(n1.getItemCount() == 1) {
            this.b.loadData();
        }
    }

    public final void scrollTop() {
        i0 i00 = this.d;
        if(i00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i00 = null;
        }
        o0.jumpScroll(i00.myFriendList);
    }

    public final void setRefresh(boolean z) {
        i0 i00 = this.d;
        i0 i01 = null;
        if(i00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i00 = null;
        }
        i00.myFriendLayoutRefreshList.setRefreshing(z);
        if(!z) {
            i0 i02 = this.d;
            if(i02 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                i01 = i02;
            }
            i01.myFriendInitProgress.hide();
        }
    }

    public final void showBizBoard(NativeAdBinder nativeAdBinder0) {
        A.checkNotNullParameter(nativeAdBinder0, "nativeAdBinder");
        this.h.setData(nativeAdBinder0);
    }

    public final void showEmptyLayout() {
        i0 i00 = this.d;
        i0 i01 = null;
        if(i00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i00 = null;
        }
        i00.myFriendLayoutRefreshList.setVisibility(0);
        i0 i02 = this.d;
        if(i02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i02 = null;
        }
        i02.myFriendLayoutEmpty.getRoot().setVisibility(0);
        i0 i03 = this.d;
        if(i03 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            i01 = i03;
        }
        i01.myFriendErrorLayout.hide();
    }

    public final void showErrorLayout(ErrorLayoutType errorLayoutType0) {
        i0 i00 = this.d;
        i0 i01 = null;
        if(i00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i00 = null;
        }
        i00.myFriendLayoutRefreshList.setVisibility(8);
        i0 i02 = this.d;
        if(i02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i02 = null;
        }
        i02.myFriendLayoutEmpty.getRoot().setVisibility(8);
        i0 i03 = this.d;
        if(i03 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            i01 = i03;
        }
        A.checkNotNull(errorLayoutType0);
        i01.myFriendErrorLayout.show(errorLayoutType0);
    }

    public final void updateItem(String s, String s1, FavoriteState favoriteState0) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "userId");
        int v = this.a(s, s1);
        if(v == -1) {
            return;
        }
        n n0 = this.g;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("myFriendAdapter");
            n0 = null;
        }
        n0.updateItem(v, favoriteState0);
    }
}


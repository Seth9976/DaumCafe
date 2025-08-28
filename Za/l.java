package za;

import Ib.f0;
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
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.FavoriteFolder;
import net.daum.android.cafe.model.FavoriteFolders;
import net.daum.android.cafe.util.o0;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import ua.b;
import ua.e;
import ua.o;
import v5.a;
import wd.d;

public final class l implements d {
    public static final int $stable = 0;
    public static final j Companion = null;
    public static final int HEADER_COUNT = 1;
    public final Context b;
    public final net.daum.android.cafe.activity.myhome.l c;
    public final b d;
    public s e;
    public e f;
    public final o g;
    public LinearLayoutManager h;
    public f0 i;

    static {
        l.Companion = new j(null);
        l.$stable = 8;
    }

    public l(Context context0, net.daum.android.cafe.activity.myhome.l l0, b b0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "fragment");
        A.checkNotNullParameter(b0, "listener");
        super();
        this.b = context0;
        this.c = l0;
        this.d = b0;
        this.g = new o(new n(Section.top, Page.my_cafe, null, false, false, 28, null));
    }

    public final int a(String s) {
        e e0 = this.f;
        if(e0 == null) {
            A.throwUninitializedPropertyAccessException("myBoardAdapter");
            e0 = null;
        }
        List list0 = e0.getData();
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(A.areEqual(((FavoriteFolder)list0.get(v1)).getFldid(), s)) {
                return v1;
            }
        }
        return 0;
    }

    public static final f0 access$getBinding$p(l l0) {
        return l0.i;
    }

    public static final LinearLayoutManager access$getLayoutManager$p(l l0) {
        return l0.h;
    }

    public final void afterSetContentView(f0 f00) {
        A.checkNotNullParameter(f00, "binding");
        this.i = f00;
        f0 f01 = null;
        if(f00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d d0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d(this, 14);
        f00.myBoardLayoutRefreshList.setOnRefreshListener(d0);
        e e0 = new e(this.d);
        this.f = e0;
        this.e = new s(new Q0[]{this.g, e0});
        f0 f02 = this.i;
        if(f02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f02 = null;
        }
        RecyclerView recyclerView0 = f02.myBoardList;
        s s0 = this.e;
        if(s0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            s0 = null;
        }
        recyclerView0.setAdapter(s0);
        Context context0 = this.b;
        this.h = new LinearLayoutManager(context0);
        f0 f03 = this.i;
        if(f03 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f03 = null;
        }
        RecyclerView recyclerView1 = f03.myBoardList;
        LinearLayoutManager linearLayoutManager0 = this.h;
        if(linearLayoutManager0 == null) {
            A.throwUninitializedPropertyAccessException("layoutManager");
            linearLayoutManager0 = null;
        }
        recyclerView1.setLayoutManager(linearLayoutManager0);
        f0 f04 = this.i;
        if(f04 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f04 = null;
        }
        f04.myBoardList.clearOnScrollListeners();
        f0 f05 = this.i;
        if(f05 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f05 = null;
        }
        Md.d d1 = new Md.d(0, 0);
        f05.myBoardList.addItemDecoration(d1);
        c c0 = new c(context0);
        c0.addIgnorePosition(e.Companion.getHEADER_POSITION());
        f0 f06 = this.i;
        if(f06 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f06 = null;
        }
        f06.myBoardList.addItemDecoration(c0);
        f0 f07 = this.i;
        if(f07 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f07 = null;
        }
        k k0 = new k(this);
        f07.myBoardList.addOnScrollListener(k0);
        f0 f08 = this.i;
        if(f08 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            f01 = f08;
        }
        a a0 = new a(this, 11);
        f01.myBoardErrorLayout.setOnButtonClickListener(a0);
    }

    public final void hideBizBoard() {
        this.g.clear();
    }

    public final void hideEmptyLayout() {
        f0 f00 = this.i;
        f0 f01 = null;
        if(f00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.myBoardLayoutRefreshList.setVisibility(0);
        f0 f02 = this.i;
        if(f02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f02 = null;
        }
        f02.myBoardLayoutEmpty.getRoot().setVisibility(8);
        f0 f03 = this.i;
        if(f03 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            f01 = f03;
        }
        f01.myBoardErrorLayout.hide();
    }

    public final void hideErrorLayout() {
        f0 f00 = this.i;
        f0 f01 = null;
        if(f00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.myBoardLayoutRefreshList.setVisibility(0);
        f0 f02 = this.i;
        if(f02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f02 = null;
        }
        f02.myBoardLayoutEmpty.getRoot().setVisibility(8);
        f0 f03 = this.i;
        if(f03 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            f01 = f03;
        }
        f01.myBoardErrorLayout.hide();
    }

    @Override  // wd.d
    public void onUpdateData(Object object0) {
        this.onUpdateData(((FavoriteFolders)object0));
    }

    public void onUpdateData(FavoriteFolders favoriteFolders0) {
        A.checkNotNullParameter(favoriteFolders0, "data");
        this.setRefresh(false);
        List list0 = favoriteFolders0.getList();
        if(list0.isEmpty()) {
            this.showEmptyLayout();
            return;
        }
        this.hideEmptyLayout();
        e e0 = this.f;
        if(e0 == null) {
            A.throwUninitializedPropertyAccessException("myBoardAdapter");
            e0 = null;
        }
        A.checkNotNull(list0);
        e0.setDataList(list0);
    }

    public final void openSwipeItem(FavoriteFolder favoriteFolder0) {
        A.checkNotNullParameter(favoriteFolder0, "favoriteFolder");
        String s = favoriteFolder0.getFldid();
        A.checkNotNullExpressionValue(s, "getFldid(...)");
        int v = this.a(s);
        e e0 = this.f;
        if(e0 == null) {
            A.throwUninitializedPropertyAccessException("myBoardAdapter");
            e0 = null;
        }
        int v1 = e0.getItemCount();
        for(int v2 = 0; v2 < v1; ++v2) {
            LinearLayoutManager linearLayoutManager0 = this.h;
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

    public final void removeItem(String s) {
        A.checkNotNullParameter(s, "fldid");
        e e0 = this.f;
        e e1 = null;
        if(e0 == null) {
            A.throwUninitializedPropertyAccessException("myBoardAdapter");
            e0 = null;
        }
        e0.removeItem(this.a(s));
        e e2 = this.f;
        if(e2 == null) {
            A.throwUninitializedPropertyAccessException("myBoardAdapter");
        }
        else {
            e1 = e2;
        }
        if(e1.getItemCount() == 1) {
            this.c.loadData();
        }
    }

    public final void scrollTop() {
        f0 f00 = this.i;
        if(f00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        o0.jumpScroll(f00.myBoardList);
    }

    public final void setRefresh(boolean z) {
        f0 f00 = this.i;
        f0 f01 = null;
        if(f00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.myBoardLayoutRefreshList.setRefreshing(z);
        if(!z) {
            f0 f02 = this.i;
            if(f02 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                f01 = f02;
            }
            f01.myBoardInitProgress.hide();
        }
    }

    public final void showBizBoard(NativeAdBinder nativeAdBinder0) {
        A.checkNotNullParameter(nativeAdBinder0, "nativeAdBinder");
        this.g.setData(nativeAdBinder0);
    }

    public final void showEmptyLayout() {
        f0 f00 = this.i;
        f0 f01 = null;
        if(f00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.myBoardLayoutRefreshList.setVisibility(8);
        f0 f02 = this.i;
        if(f02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f02 = null;
        }
        f02.myBoardLayoutEmpty.getRoot().setVisibility(0);
        f0 f03 = this.i;
        if(f03 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            f01 = f03;
        }
        f01.myBoardErrorLayout.hide();
    }

    public final void showErrorLayout(ErrorLayoutType errorLayoutType0) {
        f0 f00 = this.i;
        f0 f01 = null;
        if(f00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f00 = null;
        }
        f00.myBoardLayoutRefreshList.setVisibility(8);
        f0 f02 = this.i;
        if(f02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f02 = null;
        }
        f02.myBoardLayoutEmpty.getRoot().setVisibility(8);
        f0 f03 = this.i;
        if(f03 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            f01 = f03;
        }
        A.checkNotNull(errorLayoutType0);
        f01.myBoardErrorLayout.show(errorLayoutType0);
    }

    public final void updateItem(String s, FavoriteState favoriteState0) {
        A.checkNotNullParameter(s, "fldid");
        e e0 = this.f;
        if(e0 == null) {
            A.throwUninitializedPropertyAccessException("myBoardAdapter");
            e0 = null;
        }
        e0.updateItem(this.a(s), favoriteState0);
    }
}


package za;

import G1.o;
import Ib.g0;
import Md.d;
import Md.e;
import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.kakao.adfit.ads.media.NativeAdBinder;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.m0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.util.o0;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import ua.f;
import ua.i;
import v5.a;

public final class n {
    public static final int $stable = 8;
    public final Context a;
    public final f b;
    public final o c;
    public g0 d;
    public s e;
    public i f;
    public final net.daum.android.cafe.external.tiara.n g;
    public final ua.o h;
    public e i;
    public ErrorLayoutType j;

    public n(Context context0, f f0, o o0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(f0, "listener");
        A.checkNotNullParameter(o0, "onRefreshListener");
        super();
        this.a = context0;
        this.b = f0;
        this.c = o0;
        net.daum.android.cafe.external.tiara.n n0 = new net.daum.android.cafe.external.tiara.n(Section.top, Page.my_cafe, null, false, false, 28, null);
        this.g = n0;
        this.h = new ua.o(n0);
        this.j = ErrorLayoutType.NONE;
    }

    public final void a(int v) {
        e e0 = this.i;
        i i0 = null;
        if(e0 == null) {
            A.throwUninitializedPropertyAccessException("decoration");
            e0 = null;
        }
        i i1 = this.f;
        if(i1 == null) {
            A.throwUninitializedPropertyAccessException("myCafeAdapter");
        }
        else {
            i0 = i1;
        }
        e0.setSecondaryDividerPosition(h0.arrayListOf(new Integer[]{((int)(i0.getGroupDividerPosition() + v))}));
    }

    public static final g0 access$getBinding$p(n n0) {
        return n0.d;
    }

    public final void afterSetContentView(g0 g00) {
        A.checkNotNullParameter(g00, "binding");
        this.d = g00;
        this.doAfterViews();
    }

    public final void doAfterViews() {
        g0 g00 = this.d;
        g0 g01 = null;
        if(g00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g00 = null;
        }
        g00.myCafeLayoutRefreshList.setOnRefreshListener(this.c);
        i i0 = new i(this.b);
        this.f = i0;
        this.e = new s(new Q0[]{this.h, i0});
        g0 g02 = this.d;
        if(g02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g02 = null;
        }
        RecyclerView recyclerView0 = g02.myCafeList;
        s s0 = this.e;
        if(s0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            s0 = null;
        }
        recyclerView0.setAdapter(s0);
        Context context0 = this.a;
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(context0);
        g0 g03 = this.d;
        if(g03 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g03 = null;
        }
        g03.myCafeList.setLayoutManager(linearLayoutManager0);
        g0 g04 = this.d;
        if(g04 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g04 = null;
        }
        d d0 = new d(0, 9);
        g04.myCafeList.addItemDecoration(d0);
        e e0 = new e(context0);
        e0.setSecondaryDivider(S0.line_divider_8);
        this.i = e0;
        g0 g05 = this.d;
        if(g05 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g05 = null;
        }
        RecyclerView recyclerView1 = g05.myCafeList;
        e e1 = this.i;
        if(e1 == null) {
            A.throwUninitializedPropertyAccessException("decoration");
            e1 = null;
        }
        recyclerView1.addItemDecoration(e1);
        g0 g06 = this.d;
        if(g06 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g06 = null;
        }
        g06.myCafeList.clearOnScrollListeners();
        g0 g07 = this.d;
        if(g07 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g07 = null;
        }
        m m0 = new m(this, linearLayoutManager0);
        g07.myCafeList.addOnScrollListener(m0);
        g0 g08 = this.d;
        if(g08 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            g01 = g08;
        }
        a a0 = new a(this, 12);
        g01.myCafeErrorLayout.setOnButtonClickListener(a0);
        ErrorLayoutType errorLayoutType0 = this.j;
        if(errorLayoutType0 != ErrorLayoutType.NONE) {
            this.showErrorLayout(errorLayoutType0);
        }
    }

    public final void hideBizBoard() {
        this.h.clear();
        this.a(0);
    }

    public final void hideErrorLayout() {
        g0 g00 = this.d;
        if(g00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g00 = null;
        }
        g00.myCafeErrorLayout.hide();
        this.j = ErrorLayoutType.NONE;
    }

    public final boolean isErrorLayoutVisible() {
        return ErrorLayoutType.NONE != this.j;
    }

    public final void onUpdateData(List list0) {
        A.checkNotNullParameter(list0, "data");
        g0 g00 = this.d;
        i i0 = null;
        if(g00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g00 = null;
        }
        g00.myCafeLayoutRefreshList.setRefreshing(false);
        if(list0.isEmpty()) {
            this.showErrorLayout(ErrorLayoutType.EMPTY_MY_CAFE);
            return;
        }
        this.hideErrorLayout();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            Cafe cafe0 = (Cafe)object0;
            if(cafe0.isFavorite()) {
                arrayList0.add(cafe0);
            }
        }
        m0.sortWith(arrayList0, new I3.e(new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable.f(17), 5));
        i i1 = this.f;
        if(i1 == null) {
            A.throwUninitializedPropertyAccessException("myCafeAdapter");
        }
        else {
            i0 = i1;
        }
        i0.setDataList(arrayList0, s0.toMutableList(list0));
        this.a(0);
    }

    public final void scrollTop() {
        g0 g00 = this.d;
        if(g00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g00 = null;
        }
        o0.jumpScroll(g00.myCafeList);
    }

    public final void setRefresh(boolean z) {
        g0 g00 = this.d;
        g0 g01 = null;
        if(g00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g00 = null;
        }
        g00.myCafeLayoutRefreshList.setRefreshing(z);
        if(!z) {
            g0 g02 = this.d;
            if(g02 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                g01 = g02;
            }
            g01.myCafeInitProgress.hide();
        }
    }

    public final void showBizBoard(NativeAdBinder nativeAdBinder0) {
        A.checkNotNullParameter(nativeAdBinder0, "nativeAdBinder");
        this.h.setData(nativeAdBinder0);
        this.a(1);
    }

    public final void showErrorLayout(ErrorLayoutType errorLayoutType0) {
        A.checkNotNullParameter(errorLayoutType0, "type");
        this.j = errorLayoutType0;
        g0 g00 = this.d;
        if(g00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g00 = null;
        }
        g00.myCafeErrorLayout.show(errorLayoutType0);
    }
}


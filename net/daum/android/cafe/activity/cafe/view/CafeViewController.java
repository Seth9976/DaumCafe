package net.daum.android.cafe.activity.cafe.view;

import Ea.d;
import Ib.a;
import U7.l;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import l.w;
import n1.c;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.activity.cafe.menu.MenuViewModel;
import net.daum.android.cafe.extension.r;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.model.CafeInfo;

public final class CafeViewController {
    public static final int $stable = 8;
    public final w a;
    public final a b;
    public final ViewModelLazy c;
    public l d;

    public CafeViewController(w w0, a a0) {
        A.checkNotNullParameter(w0, "activity");
        A.checkNotNullParameter(a0, "binding");
        super();
        this.a = w0;
        this.b = a0;
        net.daum.android.cafe.activity.cafe.view.CafeViewController.special..inlined.viewModels.default.1 cafeViewController$special$$inlined$viewModels$default$10 = new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        ViewModelLazy viewModelLazy0 = new ViewModelLazy(G.getOrCreateKotlinClass(MenuViewModel.class), new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_viewModels.getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, cafeViewController$special$$inlined$viewModels$default$10, new U7.a(w0) {
            final U7.a $extrasProducer;
            final ComponentActivity $this_viewModels;

            {
                this.$extrasProducer = a0;
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        this.c = viewModelLazy0;
        MenuViewModel menuViewModel0 = (MenuViewModel)viewModelLazy0.getValue();
        menuViewModel0.getBoardsLiveData().observe(w0, new e(new b(this, 0)));
        menuViewModel0.getMenuItemListLiveData().observe(w0, new e(new b(this, 1)));
        menuViewModel0.getShowSuggestDialogEvent().observe(w0, new e(new b(this, 2)));
        menuViewModel0.getToastEvent().observe(w0, new e(new b(this, 3)));
        menuViewModel0.getErrorEvent().observe(w0, new e(new b(this, 4)));
        menuViewModel0.getEmptyEvent().observe(w0, new e(new b(this, 5)));
        a0.drawerLayout.setDrawerLockMode(1);
        A.checkNotNullExpressionValue(a0.drawerLayout, "drawerLayout");
        d d0 = new d(this, 8);
        r.doOnDrawerStateChanged$default(a0.drawerLayout, false, d0, 1, null);
        net.daum.android.cafe.activity.cafe.view.c c0 = new net.daum.android.cafe.activity.cafe.view.c(this);
        a0.drawerLayout.addDrawerListener(c0);
        int v = w0.getColor(Q0.dim_page_50);
        a0.drawerLayout.setScrimColor(v);
        net.daum.android.cafe.activity.cafe.view.d d1 = new net.daum.android.cafe.activity.cafe.view.d(this);
        a0.menuLayout.init(d1);
    }

    public static final MenuViewModel access$getViewModel(CafeViewController cafeViewController0) {
        return (MenuViewModel)cafeViewController0.c.getValue();
    }

    public final void closeDrawer() {
        net.daum.android.cafe.activity.cafe.view.a a0 = new net.daum.android.cafe.activity.cafe.view.a(this, 0);
        this.b.drawerLayout.postDelayed(a0, 100L);
    }

    public final void getBoardList(String s) {
        A.checkNotNullParameter(s, "grpcode");
        ((MenuViewModel)this.c.getValue()).getBoardList(s);
    }

    public final l getOnDrawerStateChanged() {
        return this.d;
    }

    public final void getRecentBoardList(String s) {
        A.checkNotNullParameter(s, "grpcode");
        ((MenuViewModel)this.c.getValue()).getRecentBoardList(s);
    }

    public final boolean isDrawerClosed() {
        return !this.b.drawerLayout.isDrawerOpen(0x800005);
    }

    public final void onDestroy() {
        ((MenuViewModel)this.c.getValue()).unbind(this.a);
    }

    public final void openDrawer() {
        net.daum.android.cafe.activity.cafe.view.a a0 = new net.daum.android.cafe.activity.cafe.view.a(this, 1);
        this.b.drawerLayout.postDelayed(a0, 100L);
        t.click$default(Section.cafe, Page.cafe_home, Layer.menu_btn, null, null, null, 56, null);
    }

    public final void setMenuLayoutPaddingTop(int v) {
        a a0 = this.b;
        if(a0.menuLayout.getPaddingTop() != v) {
            a0.menuLayout.setPadding(0, v, 0, 0);
        }
    }

    public final void setOnDrawerStateChanged(l l0) {
        this.d = l0;
    }

    public final void updateCafeInfo(CafeDataModel cafeDataModel0) {
        A.checkNotNullParameter(cafeDataModel0, "cafeDataModel");
        CafeInfo cafeInfo0 = cafeDataModel0.getCafeInfo();
        String s = cafeInfo0.getGrpcode();
        A.checkNotNullExpressionValue(s, "getGrpcode(...)");
        String s1 = cafeInfo0.getGrpid();
        A.checkNotNullExpressionValue(s1, "getGrpid(...)");
        this.b.menuLayout.updateCafeInfo(s, s1);
        boolean z = cafeDataModel0.isGuest();
        boolean z1 = cafeDataModel0.isUseChat();
        this.b.menuLayout.updateCafeOpenChatInfo(cafeDataModel0.getMember(), z, z1);
    }

    public final void updateProfile(String s, String s1) {
        A.checkNotNullParameter(s, "myName");
        A.checkNotNullParameter(s1, "myProfileImage");
        this.b.menuLayout.updateProfile(s, s1);
    }
}


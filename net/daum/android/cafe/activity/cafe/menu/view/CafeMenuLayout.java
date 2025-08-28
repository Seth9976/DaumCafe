package net.daum.android.cafe.activity.cafe.menu.view;

import Ib.c3;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import androidx.recyclerview.widget.C1;
import androidx.recyclerview.widget.Y0;
import g9.e;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import l9.f;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.k0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.favorite.FavoriteToggleType;
import net.daum.android.cafe.favorite.k;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.FolderType;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import xd.m;
import z9.d;

@Metadata(d1 = {"\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006*\u0001O\b\u0007\u0018\u00002\u00020\u0001:\u0001SB\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\u0004\b\b\u0010\tJ\u000E\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u0018J\b\u0010 \u001A\u00020\u001EH\u0002J\b\u0010!\u001A\u00020\u001EH\u0002J\b\u0010\"\u001A\u00020\u001EH\u0002J\b\u0010#\u001A\u00020\u001EH\u0002J\b\u0010$\u001A\u00020\u001EH\u0002J\b\u0010%\u001A\u00020\u001EH\u0002J\u0018\u0010&\u001A\u00020\u001E2\u0006\u0010\'\u001A\u00020(2\u0006\u0010)\u001A\u00020\u0015H\u0002J\u0010\u0010*\u001A\u00020\u001E2\u0006\u0010+\u001A\u00020,H\u0002J \u0010-\u001A\u00020\u001E2\u0006\u0010.\u001A\u00020/2\u0006\u00100\u001A\u0002012\u0006\u0010)\u001A\u00020\u0015H\u0002J\u0010\u00102\u001A\u00020\u001E2\u0006\u00103\u001A\u000204H\u0002J\u0006\u00105\u001A\u00020\u001EJ\u0016\u00106\u001A\u00020\u001E2\u0006\u00107\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u0015J\u001E\u00108\u001A\u00020\u001E2\u0006\u00109\u001A\u00020:2\u0006\u0010;\u001A\u00020<2\u0006\u0010=\u001A\u00020<J\u000E\u0010>\u001A\u00020\u001E2\u0006\u00109\u001A\u00020:J\u0016\u0010?\u001A\u00020\u001E2\u0006\u0010@\u001A\u00020\u00152\u0006\u0010A\u001A\u00020\u0015J\u0006\u0010B\u001A\u00020\u001EJ\u0014\u0010C\u001A\u00020\u001E2\f\u0010D\u001A\b\u0012\u0004\u0012\u00020F0EJ\u0010\u0010G\u001A\u00020\u001E2\b\b\u0001\u0010H\u001A\u00020\u0007J\u000E\u0010I\u001A\u00020\u001E2\u0006\u0010J\u001A\u00020KJ\u0006\u0010L\u001A\u00020\u001EJ\u000E\u0010M\u001A\u00020\u001E2\u0006\u00103\u001A\u000204J\b\u0010Q\u001A\u00020\u001EH\u0014J\b\u0010R\u001A\u00020\u001EH\u0014R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0013X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0014\u001A\u00020\u0015X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\u0015X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001C\u0010\u0017\u001A\u0004\u0018\u00010\u0018X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR\u0010\u0010N\u001A\u00020OX\u0082\u0004\u00A2\u0006\u0004\n\u0002\u0010P\u00A8\u0006T"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/menu/view/CafeMenuLayout;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "cafeActivityViewModel", "Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "getCafeActivityViewModel", "()Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "cafeActivityViewModel$delegate", "Lkotlin/Lazy;", "binding", "Lnet/daum/android/cafe/databinding/ViewCafeMenuBinding;", "adapter", "Lnet/daum/android/cafe/activity/cafe/menu/adapter/MenuListAdapter;", "grpcode", "", "grpId", "listener", "Lnet/daum/android/cafe/activity/cafe/menu/view/CafeMenuLayout$OnRequestListener;", "getListener", "()Lnet/daum/android/cafe/activity/cafe/menu/view/CafeMenuLayout$OnRequestListener;", "setListener", "(Lnet/daum/android/cafe/activity/cafe/menu/view/CafeMenuLayout$OnRequestListener;)V", "init", "", "onRequestListener", "initTitleBar", "initSwipeRefreshLayout", "onRefresh", "initErrorLayout", "initRecyclerView", "scrollTop", "onMenuFolderClick", "type", "Lnet/daum/android/cafe/model/FolderType;", "fldid", "onMenuBoardClick", "board", "Lnet/daum/android/cafe/model/Board;", "onFavoriteStateChange", "beforeState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "toggleType", "Lnet/daum/android/cafe/favorite/FavoriteToggleType;", "requestFavoriteAction", "info", "Lnet/daum/android/cafe/favorite/FavoriteActionInfo$Board;", "sendAccessibilityEventOnCloseButton", "updateCafeInfo", "grpCode", "updateCafeOpenChatInfo", "member", "Lnet/daum/android/cafe/model/Member;", "isGuest", "", "isUseChat", "updateMember", "updateProfile", "userName", "profileImage", "replayProfileGif", "updateMenuItemList", "menuItemList", "", "Lnet/daum/android/cafe/model/MenuItem;", "showToast", "resId", "showErrorLayout", "errorLayoutType", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "showEmptyLayout", "showSuggestDialogThenAction", "adapterDataObserver", "net/daum/android/cafe/activity/cafe/menu/view/CafeMenuLayout$adapterDataObserver$1", "Lnet/daum/android/cafe/activity/cafe/menu/view/CafeMenuLayout$adapterDataObserver$1;", "onAttachedToWindow", "onDetachedFromWindow", "OnRequestListener", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeMenuLayout extends RelativeLayout {
    public static final int $stable = 8;
    public final ViewModelLazy b;
    public final c3 c;
    public final d d;
    public String e;
    public String f;
    public b g;
    public final c h;

    public CafeMenuLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public CafeMenuLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public CafeMenuLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        net.daum.android.cafe.activity.cafe.menu.view.CafeMenuLayout.special..inlined.viewModels.default.1 cafeMenuLayout$special$$inlined$viewModels$default$10 = new a() {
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
        this.b = new ViewModelLazy(G.getOrCreateKotlinClass(O.class), new a() {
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
        }, cafeMenuLayout$special$$inlined$viewModels$default$10, new a(((ComponentActivity)context0)) {
            final a $extrasProducer;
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

            public final n1.c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        c3 c30 = c3.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(c30, "inflate(...)");
        this.c = c30;
        this.d = new d(new p() {
            {
                super(2, object0, CafeMenuLayout.class, "onMenuFolderClick", "onMenuFolderClick(Lnet/daum/android/cafe/model/FolderType;Ljava/lang/String;)V", 0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((FolderType)object0), ((String)object1));
                return L.INSTANCE;
            }

            public final void invoke(FolderType folderType0, String s) {
                A.checkNotNullParameter(folderType0, "p0");
                A.checkNotNullParameter(s, "p1");
                CafeMenuLayout.access$onMenuFolderClick(((CafeMenuLayout)this.receiver), folderType0, s);
            }
        }, new l() {
            {
                super(1, object0, CafeMenuLayout.class, "onMenuBoardClick", "onMenuBoardClick(Lnet/daum/android/cafe/model/Board;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Board)object0));
                return L.INSTANCE;
            }

            public final void invoke(Board board0) {
                A.checkNotNullParameter(board0, "p0");
                CafeMenuLayout.access$onMenuBoardClick(((CafeMenuLayout)this.receiver), board0);
            }
        }, new q() {
            {
                super(3, object0, CafeMenuLayout.class, "onFavoriteStateChange", "onFavoriteStateChange(Lnet/daum/android/cafe/favorite/FavoriteState;Lnet/daum/android/cafe/favorite/FavoriteToggleType;Ljava/lang/String;)V", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((FavoriteState)object0), ((FavoriteToggleType)object1), ((String)object2));
                return L.INSTANCE;
            }

            public final void invoke(FavoriteState favoriteState0, FavoriteToggleType favoriteToggleType0, String s) {
                A.checkNotNullParameter(favoriteState0, "p0");
                A.checkNotNullParameter(favoriteToggleType0, "p1");
                A.checkNotNullParameter(s, "p2");
                CafeMenuLayout.access$onFavoriteStateChange(((CafeMenuLayout)this.receiver), favoriteState0, favoriteToggleType0, s);
            }
        });
        this.e = "";
        this.f = "";
        this.h = new c(this);
    }

    public CafeMenuLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public static final void access$onFavoriteStateChange(CafeMenuLayout cafeMenuLayout0, FavoriteState favoriteState0, FavoriteToggleType favoriteToggleType0, String s) {
        if(cafeMenuLayout0.e.length() != 0 && cafeMenuLayout0.f.length() != 0) {
            net.daum.android.cafe.favorite.a a0 = new net.daum.android.cafe.favorite.a(favoriteState0, favoriteToggleType0, cafeMenuLayout0.e, cafeMenuLayout0.f, s);
            k k0 = new k(a0);
            Context context0 = cafeMenuLayout0.getContext();
            A.checkNotNullExpressionValue(context0, "getContext(...)");
            k0.checkThenAction(context0, new Aa.b(25, cafeMenuLayout0, a0));
            k0.sendTiara();
        }
    }

    public static final void access$onMenuBoardClick(CafeMenuLayout cafeMenuLayout0, Board board0) {
        cafeMenuLayout0.getCafeActivityViewModel().cafeGoAction(new k0(board0));
    }

    public static final void access$onMenuFolderClick(CafeMenuLayout cafeMenuLayout0, FolderType folderType0, String s) {
        b b0 = cafeMenuLayout0.g;
        if(b0 != null) {
            ((net.daum.android.cafe.activity.cafe.view.d)b0).toggleMenuFolder(folderType0, s);
        }
    }

    public static final void access$scrollTop(CafeMenuLayout cafeMenuLayout0) {
        cafeMenuLayout0.c.recyclerView.scrollToPosition(0);
        cafeMenuLayout0.c.profileLayout.setElevation(0.0f);
    }

    private final O getCafeActivityViewModel() {
        return (O)this.b.getValue();
    }

    public final b getListener() {
        return this.g;
    }

    public final void init(b b0) {
        A.checkNotNullParameter(b0, "onRequestListener");
        this.g = b0;
        c3 c30 = this.c;
        net.daum.android.cafe.activity.cafe.menu.view.a a0 = new net.daum.android.cafe.activity.cafe.menu.view.a(this, 0);
        c30.titleBarLayout.setOnClickClose(a0);
        m3.k k0 = new m3.k(this, 13);
        c30.swipeRefreshLayout.setOnRefreshListener(k0);
        f f0 = new f(this, 10);
        c30.errorLayout.setOnButtonClickListener(f0);
        c30.recyclerView.setAdapter(this.d);
        net.daum.android.cafe.activity.cafe.menu.view.d d0 = new net.daum.android.cafe.activity.cafe.menu.view.d(this);
        c30.recyclerView.addOnScrollListener(d0);
        Y0 y00 = c30.recyclerView.getItemAnimator();
        if(y00 instanceof C1) {
            ((C1)y00).setAddDuration(60L);
            ((C1)y00).setRemoveDuration(60L);
            ((C1)y00).setSupportsChangeAnimations(false);
        }
        c30.getRoot().setOnClickListener(new O8.f(1));
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.registerAdapterDataObserver(this.h);
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        this.d.unregisterAdapterDataObserver(this.h);
        super.onDetachedFromWindow();
    }

    public final void replayProfileGif() {
        this.c.profileLayout.replayProfileGif();
    }

    public final void sendAccessibilityEventOnCloseButton() {
        this.c.titleBarLayout.sendAccessibilityEventOnCloseButton();
    }

    public final void setListener(b b0) {
        this.g = b0;
    }

    public final void showEmptyLayout() {
        this.c.swipeRefreshLayout.setRefreshing(false);
        this.c.errorLayout.hide();
        ViewKt.setGone(this.c.swipeRefreshLayout);
        ViewKt.setVisible(this.c.emptyLayout);
    }

    public final void showErrorLayout(ErrorLayoutType errorLayoutType0) {
        A.checkNotNullParameter(errorLayoutType0, "errorLayoutType");
        this.c.swipeRefreshLayout.setRefreshing(false);
        ViewKt.setGone(this.c.emptyLayout);
        ViewKt.setGone(this.c.swipeRefreshLayout);
        this.c.errorLayout.show(errorLayoutType0);
    }

    public final void showSuggestDialogThenAction(net.daum.android.cafe.favorite.a a0) {
        A.checkNotNullParameter(a0, "info");
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        new m(context0, 0, 2, null).setTitle(Z0.FavoriteActionTemplateForBoard_suggest_not_follow_to_follow).setPositiveButton(Z0.AlertDialog_select_button_subscribe, new Bb.m(12, a0, this)).setNegativeButton(Z0.close, new e(16)).show();
    }

    public final void showToast(int v) {
        this.c.swipeRefreshLayout.setRefreshing(false);
        x0.showToast(this.getContext(), v);
    }

    public final void updateCafeInfo(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "grpId");
        this.e = s;
        this.f = s1;
    }

    public final void updateCafeOpenChatInfo(Member member0, boolean z, boolean z1) {
        A.checkNotNullParameter(member0, "member");
        this.c.titleBarLayout.updateCafeOpenChatInfo(member0, z, z1);
    }

    public final void updateMember(Member member0) {
        A.checkNotNullParameter(member0, "member");
        this.c.titleBarLayout.updateMember(member0);
        this.c.profileLayout.updateMember(member0);
    }

    public final void updateMenuItemList(List list0) {
        A.checkNotNullParameter(list0, "menuItemList");
        this.c.swipeRefreshLayout.setRefreshing(false);
        this.c.errorLayout.hide();
        ViewKt.setGone(this.c.emptyLayout);
        ViewKt.setVisible(this.c.swipeRefreshLayout);
        this.d.submitList(list0);
    }

    public final void updateProfile(String s, String s1) {
        A.checkNotNullParameter(s, "userName");
        A.checkNotNullParameter(s1, "profileImage");
        this.c.profileLayout.updateMember(s, s1);
    }
}


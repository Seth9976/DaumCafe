package net.daum.android.cafe.activity.myfeed.bookmark;

import A7.a;
import Ib.V;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.f;
import androidx.fragment.app.O;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.C1;
import androidx.recyclerview.widget.ConcatAdapter.Config.StableIdMode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.Y0;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.r;
import hd.o;
import j.p;
import java.util.List;
import java.util.Set;
import ka.b;
import ka.c;
import ka.h;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.myfeed.event.TabBar;
import net.daum.android.cafe.activity.myhome.g;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.bookmark.Bookmark;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import xd.m;
import ya.n;

@Metadata(d1 = {"\u0000\u009D\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002*\u0003=@C\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010,\u001A\u00020-H\u0016J$\u0010.\u001A\u00020/2\u0006\u00100\u001A\u0002012\b\u00102\u001A\u0004\u0018\u0001032\b\u00104\u001A\u0004\u0018\u000105H\u0016J\u001A\u00106\u001A\u00020-2\u0006\u00107\u001A\u00020/2\b\u00104\u001A\u0004\u0018\u000105H\u0016J\b\u00108\u001A\u00020-H\u0002J\u0010\u00109\u001A\u00020-2\u0006\u0010\u001D\u001A\u00020\u001EH\u0002J\b\u0010:\u001A\u00020-H\u0002J\u0010\u0010;\u001A\u00020-2\u0006\u0010\u001D\u001A\u00020\u001EH\u0002J\r\u0010<\u001A\u00020=H\u0002\u00A2\u0006\u0002\u0010>J\r\u0010?\u001A\u00020@H\u0002\u00A2\u0006\u0002\u0010AJ\r\u0010B\u001A\u00020CH\u0002\u00A2\u0006\u0002\u0010DJ\u0012\u0010E\u001A\u00020-2\b\u0010F\u001A\u0004\u0018\u00010GH\u0002J \u0010H\u001A\u00020-2\u0006\u0010I\u001A\u00020J2\u0006\u0010K\u001A\u00020J2\u0006\u0010L\u001A\u00020MH\u0002J\b\u0010N\u001A\u00020-H\u0002J\u0012\u0010O\u001A\u00020-2\b\u0010F\u001A\u0004\u0018\u00010GH\u0002J\u0012\u0010P\u001A\u00020-2\b\u0010F\u001A\u0004\u0018\u00010GH\u0002J \u0010Q\u001A\u00020-2\u0006\u0010R\u001A\u00020S2\u0006\u0010T\u001A\u00020S2\u0006\u0010U\u001A\u00020SH\u0002R$\u0010\u0004\u001A\u00020\u00058\u0006@\u0006X\u0087.\u00A2\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001B\u0010\u000B\u001A\u00020\f8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\r\u0010\u000ER\u001E\u0010\u0011\u001A\u00020\u00128\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001E\u0010\u0017\u001A\u00020\u00188\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR\u001A\u0010\u001D\u001A\u00020\u001EX\u0086.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"R\u001C\u0010#\u001A\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010%0%0$X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001C\u0010\'\u001A\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010%0%0$X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010(\u001A\u00020)X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+\u00A8\u0006V\u00B2\u0006\n\u0010W\u001A\u00020XX\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "viewModelStoreOwner", "Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainViewModelStoreOwner;", "getViewModelStoreOwner$annotations", "getViewModelStoreOwner", "()Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainViewModelStoreOwner;", "setViewModelStoreOwner", "(Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainViewModelStoreOwner;)V", "viewModel", "Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "bookmarkEventBus", "Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkEventBus;", "getBookmarkEventBus", "()Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkEventBus;", "setBookmarkEventBus", "(Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkEventBus;)V", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "binding", "Lnet/daum/android/cafe/databinding/FragmentBookmarkBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentBookmarkBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentBookmarkBinding;)V", "editResult", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "openResult", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onPause", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "syncViewModel", "initFeedViewModel", "initFragmentResultListener", "updateSelectedCount", "createItemListener", "net/daum/android/cafe/activity/myfeed/bookmark/BookmarkFragment$createItemListener$1", "()Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkFragment$createItemListener$1;", "createHeaderItemListener", "net/daum/android/cafe/activity/myfeed/bookmark/BookmarkFragment$createHeaderItemListener$1", "()Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkFragment$createHeaderItemListener$1;", "createPinedItemListener", "net/daum/android/cafe/activity/myfeed/bookmark/BookmarkFragment$createPinedItemListener$1", "()Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkFragment$createPinedItemListener$1;", "editBookmarkTag", "bookmark", "Lnet/daum/android/cafe/model/bookmark/Bookmark;", "showConfirm", "titleResStringId", "", "confirmBtnResStringId", "callback", "Lio/reactivex/functions/Action;", "showGuideTagFilterLayout", "remove", "release", "openArticle", "grpCode", "", "fldId", "dataId", "app_prodRelease", "state", "Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkBottomBarState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class BookmarkFragment extends G {
    public static final int $stable;
    public V binding;
    public d bookmarkEventBus;
    public MainTabBarController mainTabBarController;
    public final BookmarkFragment.special..inlined.homeMainViewModel.default.1 q;
    public final f r;
    public final f s;
    public final s t;
    public static final z[] u;
    public net.daum.android.cafe.v5.di.components.homemain.d viewModelStoreOwner;

    static {
        BookmarkFragment.u = new z[]{com.google.common.base.z.t(BookmarkFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/myfeed/bookmark/BookmarkViewModel;", 0)};
        BookmarkFragment.$stable = 8;
    }

    public BookmarkFragment() {
        super();
        e e0 = new e(this, 3);
        net.daum.android.cafe.v5.di.components.homemain.e e1 = new net.daum.android.cafe.v5.di.components.homemain.e(this);
        this.q = new BookmarkFragment.special..inlined.homeMainViewModel.default.1(new Ref.ObjectRef(), this, e0, e1, null, null);
        f f0 = this.registerForActivityResult(new p(), new i(this, 1));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.r = f0;
        f f1 = this.registerForActivityResult(new p(), new i(this, 2));
        A.checkNotNullExpressionValue(f1, "registerForActivityResult(...)");
        this.s = f1;
        this.t = new s(this);
    }

    public static final void access$editBookmarkTag(BookmarkFragment bookmarkFragment0, Bookmark bookmark0) {
        List list0 = (List)bookmarkFragment0.m().getTags().getValue();
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        Context context0 = bookmarkFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new g(context0).bookmark(bookmark0).tags(list0).resultLaunch(bookmarkFragment0.r);
        t.click$default(Section.top, Page.my_feed, Layer.tag_add_btn, null, null, null, 56, null);
    }

    public static final void access$showGuideTagFilterLayout(BookmarkFragment bookmarkFragment0) {
        O o0 = bookmarkFragment0.getActivity();
        if(o0 != null) {
            new n().show(o0.getSupportFragmentManager(), n.TAG);
        }
    }

    public final V getBinding() {
        V v0 = this.binding;
        if(v0 != null) {
            return v0;
        }
        A.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final d getBookmarkEventBus() {
        d d0 = this.bookmarkEventBus;
        if(d0 != null) {
            return d0;
        }
        A.throwUninitializedPropertyAccessException("bookmarkEventBus");
        return null;
    }

    public final MainTabBarController getMainTabBarController() {
        MainTabBarController mainTabBarController0 = this.mainTabBarController;
        if(mainTabBarController0 != null) {
            return mainTabBarController0;
        }
        A.throwUninitializedPropertyAccessException("mainTabBarController");
        return null;
    }

    public final net.daum.android.cafe.v5.di.components.homemain.d getViewModelStoreOwner() {
        net.daum.android.cafe.v5.di.components.homemain.d d0 = this.viewModelStoreOwner;
        if(d0 != null) {
            return d0;
        }
        A.throwUninitializedPropertyAccessException("viewModelStoreOwner");
        return null;
    }

    public static void getViewModelStoreOwner$annotations() {
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final androidx.activity.G h() {
        return this.t;
    }

    public final BookmarkViewModel m() {
        return (BookmarkViewModel)this.q.getValue(this, BookmarkFragment.u[0]);
    }

    public final void n(int v, int v1, a a0) {
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new m(context0, 0, 2, null).setTitle(v).setPositiveButton(v1, new net.daum.android.cafe.activity.myfeed.bookmark.m(a0)).setNegativeButton(Z0.cancel, new g9.e(23)).setCancelable(true).show();
    }

    public final void o(V v0) {
        TextView textView0 = v0.bookmarksHeaderEditModeSelectedCountText;
        Context context0 = this.getContext();
        int v1 = Z0.bookmark_selected_and_total_count_format;
        Set set0 = (Set)this.m().getSelectedIds().getValue();
        String s = "";
        Integer integer0 = set0 == null ? "" : set0.size();
        String s1 = integer0.toString();
        Integer integer1 = (Integer)this.m().getTotalCount().getValue();
        if(integer1 != null) {
            s = integer1;
        }
        textView0.setText(net.daum.android.cafe.util.z.getTemplateMessage(context0, v1, new String[]{s1, s.toString()}));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        V v0 = V.inflate(layoutInflater0);
        A.checkNotNullExpressionValue(v0, "inflate(...)");
        this.setBinding(v0);
        View view0 = this.getBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        this.m().changeListMode();
        f1 f10 = this.getBinding().bookmarksList.getLayoutManager();
        if(f10 != null) {
            Parcelable parcelable0 = f10.onSaveInstanceState();
            if(parcelable0 != null) {
                this.m().saveScrollState(parcelable0);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        V v0 = V.bind(view0);
        A.checkNotNullExpressionValue(v0, "bind(...)");
        this.setBinding(v0);
        r r0 = new q().setIsolateViewTypes(true).setStableIdMode(ConcatAdapter.Config.StableIdMode.ISOLATED_STABLE_IDS).build();
        A.checkNotNullExpressionValue(r0, "build(...)");
        c c0 = new c(new net.daum.android.cafe.activity.myfeed.bookmark.p(this));
        ka.f f0 = new ka.f(new net.daum.android.cafe.activity.myfeed.bookmark.r(this));
        h h0 = new h();
        b b0 = new b(new net.daum.android.cafe.activity.myfeed.bookmark.q(this), new e(this, 0));
        Ld.e e0 = new Ld.e(false, new e(this, 1), 1, null);
        androidx.recyclerview.widget.s s0 = new androidx.recyclerview.widget.s(r0, new Q0[]{c0, f0, h0, b0, e0});
        V v1 = this.getBinding();
        net.daum.android.cafe.activity.myfeed.bookmark.t t0 = new net.daum.android.cafe.activity.myfeed.bookmark.t(this, v1.bookmarksList);
        v1.bookmarksList.addOnScrollListener(t0);
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(v1.bookmarksList.getContext());
        v1.bookmarksList.setLayoutManager(linearLayoutManager0);
        v1.bookmarksList.setAdapter(s0);
        Y0 y00 = v1.bookmarksList.getItemAnimator();
        A.checkNotNull(y00, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((C1)y00).setSupportsChangeAnimations(false);
        V v2 = this.getBinding();
        net.daum.android.cafe.activity.myfeed.bookmark.h h1 = new net.daum.android.cafe.activity.myfeed.bookmark.h(this, 0);
        t9.f.newInstance(v2.bookmarksLayout, v1.bookmarksList, h1).noUseAutoHide().attach();
        V v3 = this.getBinding();
        i i0 = new i(this, 0);
        v3.bookmarksSwipeRefreshLayout.setOnRefreshListener(i0);
        V v4 = this.getBinding();
        net.daum.android.cafe.activity.myfeed.bookmark.h h2 = new net.daum.android.cafe.activity.myfeed.bookmark.h(this, 1);
        v4.bookmarksErrorLayout.setOnButtonClickListener(h2);
        V v5 = this.getBinding();
        A.checkNotNullExpressionValue(v5.bookmarksHeaderChangeListModeBtn, "bookmarksHeaderChangeListModeBtn");
        e e1 = new e(this, 2);
        ViewKt.onClick$default(v5.bookmarksHeaderChangeListModeBtn, 0L, 0, false, false, false, e1, 0x1F, null);
        V v6 = this.getBinding();
        kotlinx.coroutines.flow.h h3 = this.m().getEvent();
        y y0 = this.getLifecycle();
        A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(h3, y0, null, new BookmarkFragment.initFeedViewModel.1(v6, null), 2, null);
        this.getParentFragmentManager().setFragmentResultListener("REQUEST_KEY_TAG_SELECT", this.getViewLifecycleOwner(), new i(this, 3));
        this.m().getLoadingIndicatorEvent().observe(this.getViewLifecycleOwner(), new u(new Bc.c(16, this, e0)));
        this.m().getMode().observe(this.getViewLifecycleOwner(), new u(new o(this, f0, b0, c0, s0)));
        this.m().getSelectedIds().observe(this.getViewLifecycleOwner(), new u(new Nb.f(f0, 6, b0, this)));
        this.m().getBookmarks().observe(this.getViewLifecycleOwner(), new u(new Nb.f(b0, 8, e0, this)));
        this.m().getPinedBookmarks().observe(this.getViewLifecycleOwner(), new u(new Nb.f(f0, 7, h0, b0)));
        this.m().getTags().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.bookmark.f(c0, 6)));
        this.m().getTotalCount().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.bookmark.f(this, 1)));
        this.m().getSelectedTag().observe(this.getViewLifecycleOwner(), new u(new ld.e(3, c0, b0, f0, s0)));
        this.m().getMoreBtnClickedEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.myfeed.bookmark.n(this));
        this.m().getActionFailureEvent().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.bookmark.f(this, 2)));
        this.m().getPinApiSuccessEvent().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.bookmark.f(this, 3)));
        this.m().getDeleteApiSuccessEvent().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.bookmark.f(this, 4)));
        this.m().getShowArticleEvent().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.bookmark.f(this, 5)));
        this.m().getRequestUserConfirm().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.bookmark.f(this, 0)));
        FlowKt.launchWithLifecycle$default(this.m().getBottomBarState(), this, null, new U7.p(null) {
            Object L$0;
            int label;

            {
                BookmarkFragment.this = bookmarkFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.myfeed.bookmark.BookmarkFragment.onViewCreated.20(BookmarkFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((net.daum.android.cafe.activity.myfeed.bookmark.a)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(net.daum.android.cafe.activity.myfeed.bookmark.a a0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.myfeed.bookmark.BookmarkFragment.onViewCreated.20)this.create(a0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                net.daum.android.cafe.activity.myfeed.bookmark.a a0 = (net.daum.android.cafe.activity.myfeed.bookmark.a)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                BookmarkFragment.this.getMainTabBarController().setTabBarVisible(a0.getTabBar() == TabBar.DEFAULT);
                return L.INSTANCE;
            }
        }, 2, null);
        V v7 = this.getBinding();
        androidx.compose.runtime.internal.a a0 = androidx.compose.runtime.internal.b.composableLambdaInstance(0x4D77ACB2, true, new net.daum.android.cafe.activity.myfeed.bookmark.g(this));
        v7.bottomBar.setContent(a0);
        net.daum.android.cafe.v5.presentation.base.r r1 = this.getBookmarkEventBus().getEvents();
        y y1 = this.getLifecycle();
        A.checkNotNullExpressionValue(y1, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(r1, y1, null, new U7.p(null) {
            Object L$0;
            int label;

            {
                BookmarkFragment.this = bookmarkFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.myfeed.bookmark.BookmarkFragment.onViewCreated.22(BookmarkFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((net.daum.android.cafe.activity.myfeed.bookmark.c)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(net.daum.android.cafe.activity.myfeed.bookmark.c c0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.myfeed.bookmark.BookmarkFragment.onViewCreated.22)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                net.daum.android.cafe.activity.myfeed.bookmark.c c0 = (net.daum.android.cafe.activity.myfeed.bookmark.c)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(!(c0 instanceof net.daum.android.cafe.activity.myfeed.bookmark.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                BookmarkViewModel.loadInit$default(BookmarkFragment.this.m(), null, 1, null);
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.m().getScrollState(), this, null, new BookmarkFragment.syncViewModel.1(this, null), 2, null);
    }

    public final void setBinding(V v0) {
        A.checkNotNullParameter(v0, "<set-?>");
        this.binding = v0;
    }

    public final void setBookmarkEventBus(d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.bookmarkEventBus = d0;
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }

    public final void setViewModelStoreOwner(net.daum.android.cafe.v5.di.components.homemain.d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.viewModelStoreOwner = d0;
    }
}


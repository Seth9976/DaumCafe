package net.daum.android.cafe.activity.myfeed.subscribe;

import Ib.h1;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.f;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.F;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.f1;
import j.p;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.myfeed.subscribe.widget.LockableLinearLayoutManager;
import net.daum.android.cafe.activity.profile.ProfileActivity;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.di.components.homemain.d;
import net.daum.android.cafe.v5.di.components.homemain.e;
import xd.m;

@Metadata(d1 = {"\u0000\u009E\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000*\u0002\'*\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010 2\b\u0010!\u001A\u0004\u0018\u00010\"H\u0016J\u001A\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020\u001C2\b\u0010!\u001A\u0004\u0018\u00010\"H\u0016J\r\u0010&\u001A\u00020\'H\u0002\u00A2\u0006\u0002\u0010(J\r\u0010)\u001A\u00020*H\u0002\u00A2\u0006\u0002\u0010+J(\u0010,\u001A\u00020$2\u0006\u0010\u0015\u001A\u00020\u00162\u0006\u0010-\u001A\u00020.2\u0006\u0010/\u001A\u0002002\u0006\u00101\u001A\u000202H\u0002J\b\u00103\u001A\u00020$H\u0016J\b\u00104\u001A\u00020$H\u0002J@\u00105\u001A\u00020$2\u0006\u0010\u0015\u001A\u00020\u00162\u0006\u00106\u001A\u0002072\u0006\u00108\u001A\u0002092\u0006\u0010:\u001A\u00020;2\u0006\u0010/\u001A\u0002002\u0006\u0010<\u001A\u00020=2\u0006\u00101\u001A\u000202H\u0002J\b\u0010>\u001A\u00020$H\u0002J0\u0010?\u001A\u00020$2\u0006\u0010@\u001A\u00020A2\u0006\u0010B\u001A\u00020C2\u0006\u0010D\u001A\u00020C2\u0006\u0010E\u001A\u00020C2\u0006\u0010F\u001A\u00020CH\u0002J\u0018\u0010G\u001A\u00020$2\u0006\u0010B\u001A\u00020C2\u0006\u0010D\u001A\u00020CH\u0002J\u0010\u0010H\u001A\u00020$2\u0006\u0010B\u001A\u00020CH\u0002J\u0018\u0010I\u001A\u00020$2\u0006\u0010B\u001A\u00020C2\u0006\u0010J\u001A\u00020CH\u0002J\u0016\u0010K\u001A\u00020$2\f\u0010L\u001A\b\u0012\u0004\u0012\u00020$0MH\u0002R$\u0010\u0004\u001A\u00020\u00058\u0006@\u0006X\u0087.\u00A2\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001B\u0010\u000B\u001A\u00020\f8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\r\u0010\u000ER\u001C\u0010\u0011\u001A\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u00130\u0012X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001A\u0010\u0015\u001A\u00020\u0016X\u0086.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001A\u00A8\u0006N"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/subscribe/SubscribeFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "viewModelStoreOwner", "Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainViewModelStoreOwner;", "getViewModelStoreOwner$annotations", "getViewModelStoreOwner", "()Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainViewModelStoreOwner;", "setViewModelStoreOwner", "(Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainViewModelStoreOwner;)V", "viewModel", "Lnet/daum/android/cafe/activity/myfeed/subscribe/SubscribeViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/myfeed/subscribe/SubscribeViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "openResult", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "binding", "Lnet/daum/android/cafe/databinding/FragmentSubscribeBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentSubscribeBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentSubscribeBinding;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "createOnClickContentListener", "net/daum/android/cafe/activity/myfeed/subscribe/SubscribeFragment$createOnClickContentListener$1", "()Lnet/daum/android/cafe/activity/myfeed/subscribe/SubscribeFragment$createOnClickContentListener$1;", "createOnClickPopularListener", "net/daum/android/cafe/activity/myfeed/subscribe/SubscribeFragment$createOnClickPopularListener$1", "()Lnet/daum/android/cafe/activity/myfeed/subscribe/SubscribeFragment$createOnClickPopularListener$1;", "initView", "adapter", "Landroidx/recyclerview/widget/ConcatAdapter;", "decoration", "Lnet/daum/android/cafe/widget/recycler/ItemDecoration/SimpleDividerItemDecoration;", "layoutManager", "Lnet/daum/android/cafe/activity/myfeed/subscribe/widget/LockableLinearLayoutManager;", "onPause", "initFeedViewModel", "initViewModel", "headerAdapter", "Lnet/daum/android/cafe/activity/myfeed/subscribe/adapter/SubscribeHeaderAdapter;", "subscribeAdapter", "Lnet/daum/android/cafe/activity/myfeed/subscribe/adapter/SubscribeAdapter;", "loadMoreAdapter", "Lnet/daum/android/cafe/widget/recycler/LoadMoreAdapter;", "itemAnimator", "Landroidx/recyclerview/widget/DefaultItemAnimator;", "syncViewModel", "openArticle", "isArticle", "", "grpCode", "", "fldId", "dataId", "fldName", "openArticleList", "openCafeHome", "openProfile", "userId", "showUnsubscribeConfirmDialog", "onConfirm", "Lkotlin/Function0;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class w extends a {
    public static final int $stable;
    public h1 binding;
    public final SubscribeFragment.special..inlined.homeMainViewModel.default.1 q;
    public final f r;
    public static final z[] s;
    public d viewModelStoreOwner;

    static {
        w.s = new z[]{com.google.common.base.z.t(w.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/myfeed/subscribe/SubscribeViewModel;", 0)};
        w.$stable = 8;
    }

    public w() {
        super();
        b b0 = new b(this, 0);
        e e0 = new e(this);
        this.q = new SubscribeFragment.special..inlined.homeMainViewModel.default.1(new Ref.ObjectRef(), this, b0, e0, null, null);
        f f0 = this.registerForActivityResult(new p(), new c(this));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.r = f0;
    }

    public static final SubscribeViewModel access$getViewModel(w w0) {
        return w0.m();
    }

    public static final void access$openArticle(w w0, boolean z, String s, String s1, String s2, String s3) {
        Context context0 = w0.getContext();
        if(context0 != null) {
            CafeActivity.Companion.intent(context0).startFragment((z ? CafeFragmentType.ARTICLE : CafeFragmentType.MEMO_FROM_MY_FEED)).grpCode(s).fldId(s1).dataId(s2).navigationTitle(s3).resultLaunch(w0.r);
        }
    }

    public static final void access$openArticleList(w w0, String s, String s1) {
        Context context0 = w0.getContext();
        if(context0 != null) {
            CafeActivity.Companion.intent(context0).startFragment(CafeFragmentType.BOARD).grpCode(s).fldId(s1).start();
        }
    }

    public static final void access$openCafeHome(w w0, String s) {
        Context context0 = w0.getContext();
        if(context0 != null) {
            CafeActivity.Companion.intent(context0).startFragment(CafeFragmentType.CAFE_HOME).grpCode(s).start();
        }
    }

    public static final void access$openProfile(w w0, String s, String s1) {
        Context context0 = w0.getContext();
        if(context0 != null) {
            ProfileActivity.Companion.intent(context0).grpcode(s).userid(s1).start();
        }
    }

    public static final void access$showUnsubscribeConfirmDialog(w w0, U7.a a0) {
        Context context0 = w0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new m(context0, 0, 2, null).setTitle(Z0.AlertDialog_unsubscribe_title).setPositiveButton(Z0.ok, new l(a0)).setNegativeButton(Z0.cancel, new net.daum.android.cafe.activity.myfeed.subscribe.m()).show();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final h1 getBinding() {
        h1 h10 = this.binding;
        if(h10 != null) {
            return h10;
        }
        A.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final d getViewModelStoreOwner() {
        d d0 = this.viewModelStoreOwner;
        if(d0 != null) {
            return d0;
        }
        A.throwUninitializedPropertyAccessException("viewModelStoreOwner");
        return null;
    }

    public static void getViewModelStoreOwner$annotations() {
    }

    public final SubscribeViewModel m() {
        return (SubscribeViewModel)this.q.getValue(this, w.s[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        h1 h10 = h1.inflate(layoutInflater0);
        A.checkNotNullExpressionValue(h10, "inflate(...)");
        this.setBinding(h10);
        View view0 = this.getBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        f1 f10 = this.getBinding().recyclerView.getLayoutManager();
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
        h1 h10 = h1.bind(view0);
        A.checkNotNullExpressionValue(h10, "bind(...)");
        this.setBinding(h10);
        oa.f f0 = new oa.f(new n(this));
        oa.e e0 = new oa.e(new s(this), new t(this), new b(this, 1), new b(this, 2));
        Ld.e e1 = new Ld.e(false, new b(this, 3), 1, null);
        androidx.recyclerview.widget.s s0 = new androidx.recyclerview.widget.s(new Q0[]{f0, e0, e1});
        Md.c c0 = new Md.c(this.getContext(), S0.divider_subscribe);
        c0.addIgnorePosition(0);
        F f1 = new F();
        f1.setSupportsChangeAnimations(false);
        LockableLinearLayoutManager lockableLinearLayoutManager0 = new LockableLinearLayoutManager(this.getContext());
        h1 h11 = this.getBinding();
        h11.recyclerView.setAdapter(s0);
        h11.recyclerView.addItemDecoration(c0);
        h11.recyclerView.setItemAnimator(null);
        h11.recyclerView.setLayoutManager(lockableLinearLayoutManager0);
        net.daum.android.cafe.activity.myfeed.subscribe.d d0 = new net.daum.android.cafe.activity.myfeed.subscribe.d(this, 1);
        h11.errorLayout.setOnButtonClickListener(d0);
        net.daum.android.cafe.activity.myfeed.subscribe.d d1 = new net.daum.android.cafe.activity.myfeed.subscribe.d(this, 2);
        t9.f.newInstance(h11.getRoot(), h11.recyclerView, d1).noUseAutoHide().attach();
        c c1 = new c(this);
        h11.swipeRefreshLayout.setOnRefreshListener(c1);
        A.checkNotNullExpressionValue(h11.recyclerView, "recyclerView");
        h11.newArticleButton.bind(h11.recyclerView);
        net.daum.android.cafe.activity.myfeed.subscribe.d d2 = new net.daum.android.cafe.activity.myfeed.subscribe.d(this, 0);
        h11.newArticleButton.setOnClickListener(d2);
        h h0 = this.m().getEvent();
        y y0 = this.getLifecycle();
        A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(h0, y0, null, new SubscribeFragment.initFeedViewModel.1(this, null), 2, null);
        h1 h12 = this.getBinding();
        this.m().getFilterTypeLiveData().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.subscribe.e(f0, 0)));
        this.m().getKeywordLiveData().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.subscribe.e(f0, 1)));
        this.m().getKeywordArrayLiveData().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.subscribe.e(f0, 2)));
        this.m().getItemListLiveData().observe(this.getViewLifecycleOwner(), new u(new g(this, h12, f1, c0, e0, e1, 0)));
        this.m().getLoadAdEvent().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.subscribe.f(this, 1)));
        this.m().getLoadPopularEvent().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.subscribe.f(this, 2)));
        this.m().getPagingSizeLiveData().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.subscribe.h(e0, 0)));
        this.m().getLoadingEvent().observe(this.getViewLifecycleOwner(), new u(new Nb.f(h12, 9, lockableLinearLayoutManager0, e1)));
        this.m().getErrorLiveData().observe(this.getViewLifecycleOwner(), new u(new i(0, h12, lockableLinearLayoutManager0)));
        FlowKt.launchWithLifecycle$default(this.m().isNewArticleButtonVisibleFlow(), this, null, new SubscribeFragment.initViewModel.10(h12, null), 2, null);
        this.m().getScrollTopEvent().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.subscribe.h(h12, 1)));
        this.m().getShowToastEvent().observe(this.getViewLifecycleOwner(), new u(new net.daum.android.cafe.activity.myfeed.subscribe.f(this, 0)));
        FlowKt.launchWithLifecycle$default(this.m().getScrollState(), this, null, new SubscribeFragment.syncViewModel.1(this, null), 2, null);
    }

    public final void setBinding(h1 h10) {
        A.checkNotNullParameter(h10, "<set-?>");
        this.binding = h10;
    }

    public final void setViewModelStoreOwner(d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.viewModelStoreOwner = d0;
    }
}


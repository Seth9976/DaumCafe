package net.daum.android.cafe.activity.myhome;

import Ib.g0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.f;
import androidx.compose.ui.contentcapture.a;
import j.p;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.favorite.FavoriteActionInfo.Cafe;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.util.ad.CafeAdManager.Type;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;
import xa.b;
import yd.e;
import za.n;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 62\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u000256B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0017\u001A\u00020\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AH\u0016J$\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010 2\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AH\u0016J\u001A\u0010!\u001A\u00020\u00182\u0006\u0010\"\u001A\u00020\u001C2\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AH\u0016J\b\u0010#\u001A\u00020\u0018H\u0002J\u0006\u0010$\u001A\u00020\u0018J\b\u0010%\u001A\u00020\u0018H\u0016J\u0010\u0010&\u001A\u00020\u00182\u0006\u0010\'\u001A\u00020(H\u0016J\"\u0010)\u001A\u00020\u00182\u0006\u0010*\u001A\u00020+2\u0006\u0010,\u001A\u00020+2\b\u0010-\u001A\u0004\u0018\u00010.H\u0016J\b\u0010/\u001A\u00020\u0018H\u0016J\b\u00100\u001A\u00020\u0018H\u0016J\b\u00101\u001A\u00020\u0018H\u0016R\u000E\u0010\u0007\u001A\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\u000F8B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001C\u00102\u001A\u0010\u0012\f\u0012\n 4*\u0004\u0018\u00010.0.03X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lnet/daum/android/cafe/activity/myhome/MyCafeFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/myhome/listener/OnRequestCafeFavoriteActionListener;", "Lnet/daum/android/cafe/activity/myhome/Refreshable;", "Lnet/daum/android/cafe/widget/cafelayout/ScrollTop;", "<init>", "()V", "myCafeView", "Lnet/daum/android/cafe/activity/myhome/view/MyCafeView;", "myCafePresenter", "Lnet/daum/android/cafe/activity/myhome/MyCafePresenter;", "favoriteCallback", "Lnet/daum/android/cafe/command/base/BasicCallback;", "Lnet/daum/android/cafe/model/RequestResult;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentMyCafeBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentMyCafeBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentMyCafeBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "init", "loadData", "refresh", "onRequestCafeFavoriteAction", "cafe", "Lnet/daum/android/cafe/model/Cafe;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onDestroy", "onDestroyView", "scrollTop", "editMyCafeResult", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "FavoriteCallback", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class u extends CafeNewBaseFragment implements K, b, e {
    public static final int $stable;
    public static final r Companion;
    public n l;
    public y m;
    public final s n;
    public final i o;
    public final f p;
    public static final z[] q;
    public static final String r;

    static {
        u.q = new z[]{a.z(u.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentMyCafeBinding;", 0)};
        u.Companion = new r(null);
        u.$stable = 8;
        u.r = u.class.getSimpleName();
    }

    public u() {
        super();
        this.n = new s(this);
        this.o = k.autoCleared(this);
        f f0 = this.registerForActivityResult(new p(), new q(this));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.p = f0;
    }

    public static final f access$getEditMyCafeResult$p(u u0) {
        return u0.p;
    }

    public static final String access$getTAG$cp() {
        return u.r;
    }

    public final void loadData() {
        if(this.getContext() == null) {
            return;
        }
        n n0 = this.l;
        y y0 = null;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("myCafeView");
            n0 = null;
        }
        if(!n0.isErrorLayoutVisible()) {
            y y1 = this.m;
            if(y1 == null) {
                A.throwUninitializedPropertyAccessException("myCafePresenter");
            }
            else {
                y0 = y1;
            }
            y0.loadCafes();
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onActivityResult(int v, int v1, Intent intent0) {
        Context context0 = this.getContext();
        if(context0 == null) {
            return;
        }
        if(v == RequestCode.UNLOCK_REST_USER.getCode()) {
            switch(v1) {
                case -1: {
                    A.checkNotNull(intent0);
                    FavoriteActionInfo.Cafe favoriteActionInfo$Cafe0 = (FavoriteActionInfo.Cafe)net.daum.android.cafe.extension.y.getParcelableExtraCompat(intent0, "CAFE", FavoriteActionInfo.Cafe.class);
                    if(favoriteActionInfo$Cafe0 == null) {
                        return;
                    }
                    new net.daum.android.cafe.favorite.n(context0, favoriteActionInfo$Cafe0, this.n).setFragment(this).execute();
                    break;
                }
                case 0: {
                    x0.showToast(context0, Z0.MCAFE_RESTRICTED_BECAUSE_FAILED_UNREST);
                }
            }
        }
        super.onActivityResult(v, v1, intent0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        n n0 = new n(context0, new t(this), new q(this));
        this.l = n0;
        this.m = new y(n0, v.getCafeApi(), qc.a.INSTANCE.get(this, CafeAdManager.Type.MY_HOME_CAFE));
        super.onCreate(bundle0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        g0 g00 = g0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(g00, "inflate(...)");
        this.o.setValue(this, u.q[0], g00);
        View view0 = ((g0)this.o.getValue(this, u.q[0])).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        y y0 = this.m;
        if(y0 == null) {
            A.throwUninitializedPropertyAccessException("myCafePresenter");
            y0 = null;
        }
        y0.unsubscribe();
        super.onDestroyView();
    }

    @Override  // xa.b
    public void onRequestCafeFavoriteAction(Cafe cafe0) {
        A.checkNotNullParameter(cafe0, "cafe");
        Context context0 = this.getContext();
        if(context0 == null) {
            return;
        }
        new net.daum.android.cafe.favorite.n(context0, FavoriteActionInfo.Cafe.Companion.createFromMyCafe(cafe0), this.n).setFragment(this).execute();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        y y0 = this.m;
        n n0 = null;
        if(y0 == null) {
            A.throwUninitializedPropertyAccessException("myCafePresenter");
            y0 = null;
        }
        y0.afterSetContentView();
        n n1 = this.l;
        if(n1 == null) {
            A.throwUninitializedPropertyAccessException("myCafeView");
        }
        else {
            n0 = n1;
        }
        n0.afterSetContentView(((g0)this.o.getValue(this, u.q[0])));
        this.loadData();
    }

    @Override  // net.daum.android.cafe.activity.myhome.K
    public void refresh() {
        y y0 = this.m;
        if(y0 == null) {
            A.throwUninitializedPropertyAccessException("myCafePresenter");
            y0 = null;
        }
        y0.loadCafes();
    }

    @Override  // yd.e
    public void scrollTop() {
        n n0 = this.l;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("myCafeView");
            n0 = null;
        }
        n0.scrollTop();
    }
}


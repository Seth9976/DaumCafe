package net.daum.android.cafe.activity.myhome;

import Ib.f0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.f;
import androidx.compose.ui.contentcapture.a;
import androidx.fragment.app.O;
import j.p;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.favorite.v;
import net.daum.android.cafe.schedule.list.ScheduleListActivity;
import net.daum.android.cafe.util.ad.CafeAdManager.Type;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import yd.e;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 @2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001@B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001D\u001A\u00020\u001EH\u0002J\b\u0010\u001F\u001A\u00020\u001EH\u0002J\u0012\u0010 \u001A\u00020\u001E2\b\u0010!\u001A\u0004\u0018\u00010\"H\u0016J\u0010\u0010#\u001A\u00020\u001E2\u0006\u0010\u0016\u001A\u00020\u0015H\u0002J$\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\'2\b\u0010(\u001A\u0004\u0018\u00010)2\b\u0010!\u001A\u0004\u0018\u00010\"H\u0016J\u001A\u0010*\u001A\u00020\u001E2\u0006\u0010\u0006\u001A\u00020%2\b\u0010!\u001A\u0004\u0018\u00010\"H\u0016J\b\u0010+\u001A\u00020\u001EH\u0016J\u0006\u0010,\u001A\u00020\u001EJ\u0006\u0010-\u001A\u00020\u001EJ\u0006\u0010.\u001A\u00020\u001EJ\u0010\u0010/\u001A\u00020\u001E2\u0006\u00100\u001A\u000201H\u0002J\b\u00102\u001A\u00020\u001EH\u0016J\b\u00103\u001A\u00020\u001EH\u0016J\u001C\u00104\u001A\u00020\u001E2\b\u00105\u001A\u0004\u0018\u0001062\b\u00107\u001A\u0004\u0018\u000106H\u0002J&\u00108\u001A\u00020\u001E2\b\u00109\u001A\u0004\u0018\u0001062\b\u0010:\u001A\u0004\u0018\u0001062\b\u0010;\u001A\u0004\u0018\u000106H\u0002R\u001A\u0010\u0006\u001A\u00020\u0007X\u0086.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000BR\u001A\u0010\f\u001A\u00020\rX\u0086.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011R\u000E\u0010\u0012\u001A\u00020\u0013X\u0082\u0004\u00A2\u0006\u0002\n\u0000R+\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0014\u001A\u00020\u00158B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001AR\u001C\u0010<\u001A\u0010\u0012\f\u0012\n ?*\u0004\u0018\u00010>0>0=X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006A"}, d2 = {"Lnet/daum/android/cafe/activity/myhome/MyBoardFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "Lnet/daum/android/cafe/activity/myhome/Refreshable;", "Lnet/daum/android/cafe/widget/cafelayout/ScrollTop;", "<init>", "()V", "view", "Lnet/daum/android/cafe/activity/myhome/view/MyBoardView;", "getView", "()Lnet/daum/android/cafe/activity/myhome/view/MyBoardView;", "setView", "(Lnet/daum/android/cafe/activity/myhome/view/MyBoardView;)V", "myBoardPresenter", "Lnet/daum/android/cafe/activity/myhome/MyBoardPresenter;", "getMyBoardPresenter", "()Lnet/daum/android/cafe/activity/myhome/MyBoardPresenter;", "setMyBoardPresenter", "(Lnet/daum/android/cafe/activity/myhome/MyBoardPresenter;)V", "errorLayoutType", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentMyBoardBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentMyBoardBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentMyBoardBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "init", "", "showEditOverMaxMessage", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "afterSetContentView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "refresh", "doAfterViews", "loadData", "load", "onRequestBoardFavoriteAction", "info", "Lnet/daum/android/cafe/favorite/FavoriteActionInfo$Board;", "onDestroyView", "scrollTop", "startCafeBoardActivity", "grpCode", "", "fldId", "startScheduleActivity", "grpcode", "fldid", "name", "editMyBoardResult", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class l extends CafeBaseFragment implements K, e {
    public static final int $stable;
    public static final i Companion;
    public final ErrorLayoutType h;
    public final net.daum.android.cafe.util.i i;
    public final f j;
    public static final z[] k;
    public static final String l;
    public m myBoardPresenter;
    public za.l view;

    static {
        l.k = new z[]{a.z(l.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentMyBoardBinding;", 0)};
        l.Companion = new i(null);
        l.$stable = 8;
        l.l = l.class.getSimpleName();
    }

    public l() {
        super();
        this.h = ErrorLayoutType.NONE;
        this.i = k.autoCleared(this);
        f f0 = this.registerForActivityResult(new p(), new m3.k(this, 19));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.j = f0;
    }

    public static final f access$getEditMyBoardResult$p(l l0) {
        return l0.j;
    }

    public static final String access$getTAG$cp() {
        return l.l;
    }

    public static final void access$onRequestBoardFavoriteAction(l l0, net.daum.android.cafe.favorite.a a0) {
        O o0 = l0.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        new v(o0, a0, new net.daum.android.cafe.activity.myhome.k(l0, a0)).request();
    }

    public static final void access$showEditOverMaxMessage(l l0) {
        O o0 = l0.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        new xd.m(o0, 0, 2, null).setTitle(Z0.favorite_board_edit_over_max_message).setPositiveButton(Z0.ok, new g9.e(24)).show();
    }

    public static final void access$startCafeBoardActivity(l l0, String s, String s1) {
        l0.getClass();
        Context context0 = l0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        CafeActivity.Companion.intent(context0).startFragment(CafeFragmentType.BOARD).grpCode(s).fldId(s1).start();
    }

    public static final void access$startScheduleActivity(l l0, String s, String s1, String s2) {
        l0.getClass();
        Intent intent0 = new Intent(l0.getActivity(), ScheduleListActivity.class);
        intent0.putExtra("grpcode", s);
        intent0.putExtra("fldid", s1);
        intent0.putExtra("fldname", s2);
        intent0.putExtra("fromShortcut", true);
        l0.startActivity(intent0);
        O o0 = l0.getActivity();
        if(o0 != null) {
            o0.overridePendingTransition(N0.slide_up, N0.hold);
        }
    }

    public final void doAfterViews() {
        this.loadData();
    }

    public final m getMyBoardPresenter() {
        m m0 = this.myBoardPresenter;
        if(m0 != null) {
            return m0;
        }
        A.throwUninitializedPropertyAccessException("myBoardPresenter");
        return null;
    }

    public final za.l getView() {
        za.l l0 = this.view;
        if(l0 != null) {
            return l0;
        }
        A.throwUninitializedPropertyAccessException("view");
        return null;
    }

    public final void load() {
        ((net.daum.android.cafe.activity.myhome.p)this.getMyBoardPresenter()).loadBoards();
    }

    public final void loadData() {
        ErrorLayoutType errorLayoutType0 = this.h;
        if(ErrorLayoutType.NONE == errorLayoutType0) {
            this.load();
            return;
        }
        this.getView().showErrorLayout(errorLayoutType0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        O o0 = this.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        this.setView(new za.l(o0, this, new j(this)));
        this.setMyBoardPresenter(new net.daum.android.cafe.activity.myhome.p(this.getView(), net.daum.android.cafe.external.retrofit.v.getCafeApi(), qc.a.INSTANCE.get(this, CafeAdManager.Type.MY_HOME_BOARD)));
        super.onCreate(bundle0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        f0 f00 = f0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(f00, "inflate(...)");
        this.i.setValue(this, l.k[0], f00);
        View view0 = ((f0)this.i.getValue(this, l.k[0])).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        ((net.daum.android.cafe.activity.myhome.p)this.getMyBoardPresenter()).unsubscribe();
        super.onDestroyView();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        f0 f00 = (f0)this.i.getValue(this, l.k[0]);
        this.getView().afterSetContentView(f00);
        this.doAfterViews();
    }

    @Override  // net.daum.android.cafe.activity.myhome.K
    public void refresh() {
        ((net.daum.android.cafe.activity.myhome.p)this.getMyBoardPresenter()).loadBoards();
    }

    @Override  // yd.e
    public void scrollTop() {
        this.getView().scrollTop();
    }

    public final void setMyBoardPresenter(m m0) {
        A.checkNotNullParameter(m0, "<set-?>");
        this.myBoardPresenter = m0;
    }

    public final void setView(za.l l0) {
        A.checkNotNullParameter(l0, "<set-?>");
        this.view = l0;
    }
}


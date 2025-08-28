package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import Ib.B0;
import U7.l;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.f;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import j.p;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.reflect.z;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.util.ad.CafeAdManager.Type;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.screen.ocafe.y;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import qc.a;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010 \u001A\u00020!H\u0017¢\u0006\u0002\u0010\"J\u001A\u0010#\u001A\u00020!2\u0006\u0010$\u001A\u00020%2\b\u0010&\u001A\u0004\u0018\u00010\'H\u0016J\u0010\u0010(\u001A\u00020!2\u0006\u0010)\u001A\u00020*H\u0016J\b\u0010+\u001A\u00020!H\u0002J\b\u00100\u001A\u00020!H\u0002J\u000E\u00101\u001A\u00020!2\u0006\u00102\u001A\u000203J\u000E\u00104\u001A\u00020!2\u0006\u00102\u001A\u000203J\u0010\u00105\u001A\u00020!2\u0006\u00102\u001A\u000203H\u0002J\u0010\u00106\u001A\u00020!2\u0006\u00102\u001A\u000203H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001E\u0010\n\u001A\u00020\u000B8\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000FR\u001E\u0010\u0010\u001A\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001E\u0010\u0016\u001A\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0018\u0010\u0019\"\u0004\b\u001A\u0010\u001BR\u0014\u0010\u001C\u001A\u00020\u001DX\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u001C\u0010,\u001A\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010.0.0-X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067²\u0006\n\u00108\u001A\u000209X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/latest/OcafeLatestPostFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseComposeFragment;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/latest/OcafeLatestPostListViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/latest/OcafeLatestPostListViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "otablePostUpdateEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "getOtablePostUpdateEventBus", "()Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "setOtablePostUpdateEventBus", "(Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;)V", "userStatusEventCollector", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;", "getUserStatusEventCollector", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;", "setUserStatusEventCollector", "(Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;)V", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "getOcafeUserStatusController", "()Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "setOcafeUserStatusController", "(Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;)V", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "ComposeView", "", "(Landroidx/compose/runtime/Composer;I)V", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onAttach", "context", "Landroid/content/Context;", "observeEventBus", "onResultForWrite", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "initView", "onClickCommentList", "latestPost", "Lnet/daum/android/cafe/v5/presentation/model/LatestPost;", "onClickPost", "onClickPostTitle", "onClickRecommendPost", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/latest/LatestPostResultUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeLatestPostFragment extends e {
    public static final int $stable;
    public OcafeUserStatusController ocafeUserStatusController;
    public Qc.e otablePostUpdateEventBus;
    public final OcafeLatestPostFragment.special..inlined.cafeViewModels.default.1 u;
    public y userStatusEventCollector;
    public final n v;
    public final f w;
    public static final z[] x;

    static {
        OcafeLatestPostFragment.x = new z[]{com.google.common.base.z.t(OcafeLatestPostFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/latest/OcafeLatestPostListViewModel;", 0)};
        OcafeLatestPostFragment.$stable = 8;
    }

    public OcafeLatestPostFragment() {
        super();
        O o0 = new O(this);
        this.u = new OcafeLatestPostFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.v = new n(Section.top, Page.table_recent, Page.all_table_recent_feed, true, false, 16, null);
        f f0 = this.registerForActivityResult(new p(), new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.n(this));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.w = f0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.n
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x9B4D6CCF);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            a2 a20 = L.collectAsStateWithLifecycle(this.p(), null, null, o1, 0, 3);
            OcafeLatestPostListViewModel ocafeLatestPostListViewModel0 = this.p();
            s s0 = (s)o1;
            boolean z = s0.changedInstance(this);
            Object object0 = s0.rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new U7.p(null) {
                    Object L$0;
                    int label;

                    {
                        OcafeLatestPostFragment.this = ocafeLatestPostFragment0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostFragment.ComposeView.1.1(OcafeLatestPostFragment.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((g)object0), ((d)object1));
                    }

                    public final Object invoke(g g0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostFragment.ComposeView.1.1)this.create(g0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        g g0 = (g)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        if(!(g0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.latest.f)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        OcafeLatestPostFragment.this.p().loadAd(a.INSTANCE.get(OcafeLatestPostFragment.this, CafeAdManager.Type.OCAFE_LATEST_LIST), ((net.daum.android.cafe.v5.presentation.screen.ocafe.latest.f)g0).getAdItems());
                        return kotlin.L.INSTANCE;
                    }
                };
                s0.updateRememberedValue(object0);
            }
            L.collectAsEventWithLifecycle(ocafeLatestPostListViewModel0, null, null, ((U7.p)object0), s0, 0, 3);
            Object object1 = a20.getValue();
            OcafeLatestPostListViewModel ocafeLatestPostListViewModel1 = this.p();
            boolean z1 = s0.changedInstance(ocafeLatestPostListViewModel1);
            Object object2 = s0.rememberedValue();
            if(z1 || object2 == o.Companion.getEmpty()) {
                object2 = new l() {
                    {
                        super(1, object0, OcafeLatestPostListViewModel.class, "contains", "contains(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;)Lkotlinx/coroutines/flow/Flow;", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((ReadUnreadCheckable)object0));
                    }

                    public final h invoke(ReadUnreadCheckable readUnreadCheckable0) {
                        A.checkNotNullParameter(readUnreadCheckable0, "p0");
                        return ((OcafeLatestPostListViewModel)this.receiver).contains(readUnreadCheckable0);
                    }
                };
                s0.updateRememberedValue(object2);
            }
            OcafeLatestPostListViewModel ocafeLatestPostListViewModel2 = this.p();
            boolean z2 = s0.changedInstance(ocafeLatestPostListViewModel2);
            Object object3 = s0.rememberedValue();
            if(z2 || object3 == o.Companion.getEmpty()) {
                object3 = new l() {
                    {
                        super(1, object0, OcafeLatestPostListViewModel.class, "getPostLastCommentIdAsFlow", "getPostLastCommentIdAsFlow(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;)Lkotlinx/coroutines/flow/Flow;", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((ReadUnreadCheckable)object0));
                    }

                    public final h invoke(ReadUnreadCheckable readUnreadCheckable0) {
                        A.checkNotNullParameter(readUnreadCheckable0, "p0");
                        return ((OcafeLatestPostListViewModel)this.receiver).getPostLastCommentIdAsFlow(readUnreadCheckable0);
                    }
                };
                s0.updateRememberedValue(object3);
            }
            b b0 = new b(((l)object2), ((l)object3));
            boolean z3 = s0.changedInstance(this);
            Object object4 = s0.rememberedValue();
            if(z3 || object4 == o.Companion.getEmpty()) {
                object4 = new k(this, 0);
                s0.updateRememberedValue(object4);
            }
            boolean z4 = s0.changedInstance(this);
            Object object5 = s0.rememberedValue();
            if(z4 || object5 == o.Companion.getEmpty()) {
                object5 = new k(this, 1);
                s0.updateRememberedValue(object5);
            }
            boolean z5 = s0.changedInstance(this);
            Object object6 = s0.rememberedValue();
            if(z5 || object6 == o.Companion.getEmpty()) {
                object6 = new k(this, 2);
                s0.updateRememberedValue(object6);
            }
            boolean z6 = s0.changedInstance(this);
            Object object7 = s0.rememberedValue();
            if(z6 || object7 == o.Companion.getEmpty()) {
                object7 = new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.l(this, 1);
                s0.updateRememberedValue(object7);
            }
            boolean z7 = s0.changedInstance(this);
            Object object8 = s0.rememberedValue();
            if(z7 || object8 == o.Companion.getEmpty()) {
                object8 = new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.l(this, 2);
                s0.updateRememberedValue(object8);
            }
            boolean z8 = s0.changedInstance(this);
            Object object9 = s0.rememberedValue();
            if(z8 || object9 == o.Companion.getEmpty()) {
                object9 = new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.l(this, 3);
                s0.updateRememberedValue(object9);
            }
            boolean z9 = s0.changedInstance(this);
            Object object10 = s0.rememberedValue();
            if(z9 || object10 == o.Companion.getEmpty()) {
                object10 = new net.daum.android.cafe.v5.presentation.screen.ocafe.latest.l(this, 4);
                s0.updateRememberedValue(object10);
            }
            C.OcafeLatestPostScreen(((net.daum.android.cafe.v5.presentation.screen.ocafe.latest.h)object1), b0, ((U7.a)object4), ((U7.a)object5), ((U7.a)object6), ((l)object7), ((l)object8), ((l)object9), ((l)object10), s0, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 19));
        }
    }

    public final OcafeUserStatusController getOcafeUserStatusController() {
        OcafeUserStatusController ocafeUserStatusController0 = this.ocafeUserStatusController;
        if(ocafeUserStatusController0 != null) {
            return ocafeUserStatusController0;
        }
        A.throwUninitializedPropertyAccessException("ocafeUserStatusController");
        return null;
    }

    public final Qc.e getOtablePostUpdateEventBus() {
        Qc.e e0 = this.otablePostUpdateEventBus;
        if(e0 != null) {
            return e0;
        }
        A.throwUninitializedPropertyAccessException("otablePostUpdateEventBus");
        return null;
    }

    public final y getUserStatusEventCollector() {
        y y0 = this.userStatusEventCollector;
        if(y0 != null) {
            return y0;
        }
        A.throwUninitializedPropertyAccessException("userStatusEventCollector");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.v;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.latest.e
    public void onAttach(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super.onAttach(context0);
        net.daum.android.cafe.v5.presentation.base.r r0 = this.getOtablePostUpdateEventBus().getEvents();
        androidx.lifecycle.y y0 = this.getLifecycle();
        A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(r0, y0, null, new OcafeLatestPostFragment.observeEventBus.1(this, null), 2, null);
    }

    public final void onClickCommentList(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "latestPost");
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        if(OtableActivity.Companion.startActivityByLatestPost(context0, latestPost0)) {
            CafeBaseFragment.clickCode$default(this, Layer.comment_view_btn, null, null, null, 14, null);
        }
    }

    public final void onClickPost(LatestPost latestPost0) {
        A.checkNotNullParameter(latestPost0, "latestPost");
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        this.startActivity(net.daum.android.cafe.v5.presentation.screen.otable.p.newIntentForPost$default(OtableActivity.Companion, context0, latestPost0.getTableId(), latestPost0.getPostId(), null, null, 24, null));
        CafeBaseFragment.clickCode$default(this, Layer.recent_feed, null, null, null, 14, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        B0 b00 = this.n();
        b00.navigationBar.setTemplate(NavigationBarTemplate.OCAFE_LATEST_POST);
        m m0 = new m(this);
        b00.navigationBar.setMenuClickListener(m0);
        this.p().fetchInitLatestItems();
    }

    public final OcafeLatestPostListViewModel p() {
        return (OcafeLatestPostListViewModel)this.u.getValue(this, OcafeLatestPostFragment.x[0]);
    }

    public final void setOcafeUserStatusController(OcafeUserStatusController ocafeUserStatusController0) {
        A.checkNotNullParameter(ocafeUserStatusController0, "<set-?>");
        this.ocafeUserStatusController = ocafeUserStatusController0;
    }

    public final void setOtablePostUpdateEventBus(Qc.e e0) {
        A.checkNotNullParameter(e0, "<set-?>");
        this.otablePostUpdateEventBus = e0;
    }

    public final void setUserStatusEventCollector(y y0) {
        A.checkNotNullParameter(y0, "<set-?>");
        this.userStatusEventCollector = y0;
    }
}


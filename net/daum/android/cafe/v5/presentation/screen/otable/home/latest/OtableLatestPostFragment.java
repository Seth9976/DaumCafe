package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import Qc.c;
import Qc.e;
import U7.a;
import U7.p;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.y;
import androidx.navigation.fragment.g;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.cafe.home.L;
import net.daum.android.cafe.activity.myhome.K;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.util.ad.CafeAdManager.Type;
import net.daum.android.cafe.v5.presentation.base.P;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;
import net.daum.android.cafe.v5.presentation.screen.composable.util.q;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment;

@Metadata(d1 = {"\u0000\u008A\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\r\u0010)\u001A\u00020*H\u0017\u00A2\u0006\u0002\u0010+J\u001A\u0010,\u001A\u00020*2\u0006\u0010-\u001A\u00020.2\b\u0010/\u001A\u0004\u0018\u000100H\u0016J\u0010\u00101\u001A\u00020*2\u0006\u00102\u001A\u000203H\u0016J\b\u00104\u001A\u00020*H\u0002J\b\u00105\u001A\u00020*H\u0002J\b\u00106\u001A\u00020*H\u0016J\u0010\u00107\u001A\u00020*2\u0006\u00108\u001A\u000209H\u0002J\u0010\u0010:\u001A\u00020*2\u0006\u0010;\u001A\u000209H\u0002J\u0010\u0010<\u001A\u00020*2\u0006\u0010=\u001A\u000209H\u0002J\u0010\u0010>\u001A\u00020*2\u0006\u0010?\u001A\u00020@H\u0002J\b\u0010A\u001A\u00020BH\u0016J\b\u0010C\u001A\u00020*H\u0016J\b\u0010D\u001A\u00020*H\u0016J\u0010\u0010E\u001A\u00020*2\u0006\u0010F\u001A\u000209H\u0002J\u0010\u0010G\u001A\u00020*2\u0006\u0010F\u001A\u000209H\u0002J\u0010\u0010H\u001A\u00020*2\u0006\u0010I\u001A\u00020JH\u0002R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\tR\u001B\u0010\f\u001A\u00020\r8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001A\u0004\b\u000E\u0010\u000FR\u001B\u0010\u0012\u001A\u00020\u00138BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0016\u0010\u000B\u001A\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001A\u00020\u0018X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0010\u0010\u001B\u001A\u0004\u0018\u00010\u001CX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001E\u0010\u001D\u001A\u00020\u001E8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"R\u001E\u0010#\u001A\u00020$8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b%\u0010&\"\u0004\b\'\u0010(\u00A8\u0006K\u00B2\u0006\n\u0010L\u001A\u00020MX\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/home/latest/OtableLatestPostFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableBaseComposeFragment;", "Lnet/daum/android/cafe/activity/cafe/home/TopScrollableView;", "Lnet/daum/android/cafe/activity/myhome/Refreshable;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/home/latest/OtableLatestPostViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/home/latest/OtableLatestPostViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "parentFragmentViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/home/OtableHomeViewModel;", "getParentFragmentViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/home/OtableHomeViewModel;", "parentFragmentViewModel$delegate", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "scrollState", "Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeScrollableState;", "postUpdateEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "getPostUpdateEventBus", "()Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "setPostUpdateEventBus", "(Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;)V", "otableEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtableEventBus;", "getOtableEventBus", "()Lnet/daum/android/cafe/v5/presentation/screen/OtableEventBus;", "setOtableEventBus", "(Lnet/daum/android/cafe/v5/presentation/screen/OtableEventBus;)V", "ComposeView", "", "(Landroidx/compose/runtime/Composer;I)V", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onAttach", "context", "Landroid/content/Context;", "observeEventBus", "observeViewModel", "onResume", "onClickUnBlock", "profileId", "", "onClickBanner", "openUrl", "onClickNotice", "noticePostId", "onClickPeekBlind", "post", "Lnet/daum/android/cafe/v5/presentation/model/LatestPost;", "scrollTop", "", "stopScroll", "refresh", "moveToPost", "postId", "moveToPostComment", "moveToComment", "commentShort", "Lnet/daum/android/cafe/v5/presentation/model/CommentShort;", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/v5/presentation/screen/otable/home/latest/OtableLatestPostUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableLatestPostFragment extends d implements L, K {
    public static final int $stable;
    public static final z[] A;
    public c otableEventBus;
    public e postUpdateEventBus;
    public final l v;
    public final OtableLatestPostFragment.special..inlined.cafeViewModels.default.1 w;
    public final l x;
    public final n y;
    public CafeScrollableState z;

    static {
        OtableLatestPostFragment.A = new z[]{com.google.common.base.z.t(OtableLatestPostFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/home/latest/OtableLatestPostViewModel;", 0)};
        OtableLatestPostFragment.$stable = 8;
    }

    public OtableLatestPostFragment() {
        super();
        this.v = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(OtableViewModel.class), new a() {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_activityViewModels.requireActivity().getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new a(this) {
            final a $extrasProducer;
            final J $this_activityViewModels;

            {
                this.$extrasProducer = a0;
                this.$this_activityViewModels = j0;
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
                    return c0 == null ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new a() {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        r r0 = new r(this, 2);
        P p0 = new P(this);
        this.w = new OtableLatestPostFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, r0, null);
        net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostFragment.special..inlined.viewModels.default.1 otableLatestPostFragment$special$$inlined$viewModels$default$10 = new a() {
            final a $ownerProducer;

            {
                this.$ownerProducer = a0;
                super(0);
            }

            public final P0 invoke() {
                return (P0)this.$ownerProducer.invoke();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        l l0 = kotlin.n.lazy(LazyThreadSafetyMode.NONE, otableLatestPostFragment$special$$inlined$viewModels$default$10);
        this.x = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(OtableHomeViewModel.class), new a() {
            final l $owner$delegate;

            {
                this.$owner$delegate = l0;
                super(0);
            }

            public final O0 invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate).getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new a(l0) {
            final a $extrasProducer;
            final l $owner$delegate;

            {
                this.$extrasProducer = a0;
                this.$owner$delegate = l0;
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
                    if(c0 != null) {
                        return c0;
                    }
                }
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                androidx.lifecycle.r r0 = p00 instanceof androidx.lifecycle.r ? ((androidx.lifecycle.r)p00) : null;
                return r0 != null ? r0.getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
            }
        }, new a(l0) {
            final l $owner$delegate;
            final J $this_viewModels;

            {
                this.$this_viewModels = j0;
                this.$owner$delegate = l0;
                super(0);
            }

            public final J0 invoke() {
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                androidx.lifecycle.r r0 = p00 instanceof androidx.lifecycle.r ? ((androidx.lifecycle.r)p00) : null;
                if(r0 != null) {
                    J0 j00 = r0.getDefaultViewModelProviderFactory();
                    return j00 == null ? this.$this_viewModels.getDefaultViewModelProviderFactory() : j00;
                }
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.y = new n(Section.table, Page.recent_post, Page.table_recent_post, false, false, 24, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.y
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xF9028AC9);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            a2 a20 = net.daum.android.cafe.v5.presentation.base.L.collectAsStateWithLifecycle(this.o(), null, null, o1, 0, 3);
            CafeScrollableState cafeScrollableState0 = q.rememberCafeScrollableState(null, null, null, o1, 0, 7);
            this.z = cafeScrollableState0;
            OtableLatestPostViewModel otableLatestPostViewModel0 = this.o();
            s s0 = (s)o1;
            boolean z = s0.changedInstance(this);
            Object object0 = s0.rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new p(null) {
                    Object L$0;
                    int label;

                    {
                        OtableLatestPostFragment.this = otableLatestPostFragment0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostFragment.ComposeView.1.1(OtableLatestPostFragment.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((F)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(F f0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostFragment.ComposeView.1.1)this.create(f0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        F f0 = (F)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        if(!(f0 instanceof E)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        OtableLatestPostFragment.this.o().loadAd(qc.a.INSTANCE.get(OtableLatestPostFragment.this, CafeAdManager.Type.OTABLE_HOME_LATEST), ((E)f0).getAdItems());
                        return kotlin.L.INSTANCE;
                    }
                };
                s0.updateRememberedValue(object0);
            }
            net.daum.android.cafe.v5.presentation.base.L.collectAsEventWithLifecycle(otableLatestPostViewModel0, null, null, ((p)object0), s0, 0, 3);
            Object object1 = a20.getValue();
            OtableLatestPostViewModel otableLatestPostViewModel1 = this.o();
            boolean z1 = s0.changedInstance(otableLatestPostViewModel1);
            Object object2 = s0.rememberedValue();
            if(z1 || object2 == o.Companion.getEmpty()) {
                object2 = new U7.l() {
                    {
                        super(1, object0, OtableLatestPostViewModel.class, "contains", "contains(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;)Lkotlinx/coroutines/flow/Flow;", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((ReadUnreadCheckable)object0));
                    }

                    public final h invoke(ReadUnreadCheckable readUnreadCheckable0) {
                        A.checkNotNullParameter(readUnreadCheckable0, "p0");
                        return ((OtableLatestPostViewModel)this.receiver).contains(readUnreadCheckable0);
                    }
                };
                s0.updateRememberedValue(object2);
            }
            OtableLatestPostViewModel otableLatestPostViewModel2 = this.o();
            boolean z2 = s0.changedInstance(otableLatestPostViewModel2);
            Object object3 = s0.rememberedValue();
            if(z2 || object3 == o.Companion.getEmpty()) {
                object3 = new U7.l() {
                    {
                        super(1, object0, OtableLatestPostViewModel.class, "getPostLastCommentIdAsFlow", "getPostLastCommentIdAsFlow(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;)Lkotlinx/coroutines/flow/Flow;", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((ReadUnreadCheckable)object0));
                    }

                    public final h invoke(ReadUnreadCheckable readUnreadCheckable0) {
                        A.checkNotNullParameter(readUnreadCheckable0, "p0");
                        return ((OtableLatestPostViewModel)this.receiver).getPostLastCommentIdAsFlow(readUnreadCheckable0);
                    }
                };
                s0.updateRememberedValue(object3);
            }
            b b0 = new b(((U7.l)object2), ((U7.l)object3));
            OtableLatestPostViewModel otableLatestPostViewModel3 = this.o();
            boolean z3 = s0.changedInstance(otableLatestPostViewModel3);
            Object object4 = s0.rememberedValue();
            if(z3 || object4 == o.Companion.getEmpty()) {
                object4 = new a() {
                    {
                        super(0, object0, OtableLatestPostViewModel.class, "fetchInit", "fetchInit()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke() {
                        ((OtableLatestPostViewModel)this.receiver).fetchInit();
                    }
                };
                s0.updateRememberedValue(object4);
            }
            OtableLatestPostViewModel otableLatestPostViewModel4 = this.o();
            boolean z4 = s0.changedInstance(otableLatestPostViewModel4);
            Object object5 = s0.rememberedValue();
            if(z4 || object5 == o.Companion.getEmpty()) {
                object5 = new a() {
                    {
                        super(0, object0, OtableLatestPostViewModel.class, "fetchMoreLatestPosts", "fetchMoreLatestPosts()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke() {
                        ((OtableLatestPostViewModel)this.receiver).fetchMoreLatestPosts();
                    }
                };
                s0.updateRememberedValue(object5);
            }
            boolean z5 = s0.changedInstance(this);
            Object object6 = s0.rememberedValue();
            if(z5 || object6 == o.Companion.getEmpty()) {
                object6 = new r(this, 1);
                s0.updateRememberedValue(object6);
            }
            D.OtableLatestPostScreen(((net.daum.android.cafe.v5.presentation.screen.otable.home.latest.G)object1), cafeScrollableState0, b0, ((a)object4), ((a)object5), ((U7.l)object6), s0, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.o(this, v, 0));
        }
    }

    public final c getOtableEventBus() {
        c c0 = this.otableEventBus;
        if(c0 != null) {
            return c0;
        }
        A.throwUninitializedPropertyAccessException("otableEventBus");
        return null;
    }

    public final e getPostUpdateEventBus() {
        e e0 = this.postUpdateEventBus;
        if(e0 != null) {
            return e0;
        }
        A.throwUninitializedPropertyAccessException("postUpdateEventBus");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.y;
    }

    public final OtableLatestPostViewModel o() {
        return (OtableLatestPostViewModel)this.w.getValue(this, OtableLatestPostFragment.A[0]);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.home.latest.d
    public void onAttach(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super.onAttach(context0);
        net.daum.android.cafe.v5.presentation.base.r r0 = this.getPostUpdateEventBus().getEvents();
        y y0 = this.getLifecycle();
        A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(r0, y0, null, new OtableLatestPostFragment.observeEventBus.1(this, null), 2, null);
        U u0 = this.getOtableEventBus().getEvents();
        y y1 = this.getLifecycle();
        A.checkNotNullExpressionValue(y1, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(u0, y1, null, new OtableLatestPostFragment.observeEventBus.2(this, null), 2, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.o().updateProfileBlockedIds();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        net.daum.android.cafe.v5.presentation.base.r r0 = ((OtableHomeViewModel)this.x.getValue()).getViewPagerEvent();
        OtableLatestPostFragment.observeViewModel.1 otableLatestPostFragment$observeViewModel$10 = new OtableLatestPostFragment.observeViewModel.1(this, null);
        FlowKt.launchWithLifecycle(r0, this, Lifecycle.State.RESUMED, otableLatestPostFragment$observeViewModel$10);
        FlowKt.launchWithLifecycle$default(((OtableHomeViewModel)this.x.getValue()).getRefreshLatestPostsEvent(), this, null, new OtableLatestPostFragment.observeViewModel.2(this, null), 2, null);
        this.o().withState(new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.q(0, this, bundle0));
    }

    public final void p(String s) {
        net.daum.android.cafe.extension.K.navigateSafely$default(g.findNavController(this), T0.action_otableHomeFragment_to_otablePostFragment, net.daum.android.cafe.v5.presentation.screen.otable.post.E.bundle$default(OtablePostFragment.Companion, s, null, null, 6, null), null, 4, null);
    }

    @Override  // net.daum.android.cafe.activity.myhome.K
    public void refresh() {
        this.o().fetchInit();
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public boolean scrollTop() {
        if(this.z != null && this.z.isScrollToTop()) {
            return false;
        }
        CafeScrollableState cafeScrollableState0 = this.z;
        if(cafeScrollableState0 != null) {
            cafeScrollableState0.scrollTop();
        }
        return true;
    }

    public final void setOtableEventBus(c c0) {
        A.checkNotNullParameter(c0, "<set-?>");
        this.otableEventBus = c0;
    }

    public final void setPostUpdateEventBus(e e0) {
        A.checkNotNullParameter(e0, "<set-?>");
        this.postUpdateEventBus = e0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public void stopScroll() {
        CafeScrollableState cafeScrollableState0 = this.z;
        if(cafeScrollableState0 != null) {
            cafeScrollableState0.stopScroll();
        }
    }
}


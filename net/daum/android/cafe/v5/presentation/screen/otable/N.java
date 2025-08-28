package net.daum.android.cafe.v5.presentation.screen.otable;

import Ib.q;
import U7.l;
import android.os.Bundle;
import android.view.Window;
import androidx.fragment.app.J;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.navigation.fragment.g;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.X0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.OtableHome;
import net.daum.android.cafe.v5.presentation.model.TableRestrictedType;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.TableNotFound;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode;
import net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.M;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewType;
import net.daum.android.cafe.v5.presentation.screen.otable.restricted.OtableRestrictedHomeFragment;

public final class n implements l {
    public final int b;
    public final Object c;

    public n(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Bundle bundle0;
        int v;
        NavController navController0 = null;
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((K)object0), "it");
                net.daum.android.cafe.v5.presentation.base.l.setDefaultStatusBar(((OtableActivity)object1));
                Window window0 = ((OtableActivity)object1).getWindow();
                if(window0 != null) {
                    window0.setBackgroundDrawableResource(Q0.bg_1_white);
                }
                q q0 = ((OtableActivity)object1).getBinding();
                q0.drawerLayout.setDrawerLockMode(1, 0x800005);
                r r0 = new r(((OtableActivity)object1));
                q0.drawerLayout.addDrawerListener(r0);
                FlowKt.launchWithLifecycle$default(((OtableActivity)object1).i().getGoToProfileSelectEvent(), ((OtableActivity)object1), null, new OtableActivity.observeViewModel.1(((OtableActivity)object1), null), 2, null);
                FlowKt.launchWithLifecycle$default(((OtableActivity)object1).i().getReloadProfileDataEvent(), ((OtableActivity)object1), null, new OtableActivity.observeViewModel.2(((OtableActivity)object1), null), 2, null);
                FlowKt.launchWithLifecycle$default(((OtableActivity)object1).i().getSetDrawerLockModeEvent(), ((OtableActivity)object1), null, new OtableActivity.observeViewModel.3(((OtableActivity)object1), null), 2, null);
                FlowKt.launchWithLifecycle$default(((OtableActivity)object1).i().getRequestIdentityVerificationEvent(), ((OtableActivity)object1), null, new OtableActivity.observeViewModel.4(((OtableActivity)object1), null), 2, null);
                L.launchWithLifecycle$default(((OcafeDrawerViewModel)((OtableActivity)object1).y.getValue()), ((OtableActivity)object1), null, new OtableActivity.observeViewModel.5(((OtableActivity)object1), null), 2, null);
                if(((K)object0) instanceof I) {
                    J j0 = ((OtableActivity)object1).getSupportFragmentManager().findFragmentById(T0.content_view);
                    if(j0 != null) {
                        navController0 = g.findNavController(j0);
                    }
                    if(navController0 == null) {
                        return kotlin.L.INSTANCE;
                    }
                    OtableHome otableHome0 = ((I)(((K)object0))).getOtableHome();
                    F f0 = ((OtableActivity)object1).i().getStartFragmentData();
                    NavGraph navGraph0 = navController0.getNavInflater().inflate(X0.nav_graph_otable_activity);
                    if(f0 instanceof OtableFragmentType.Home) {
                        v = T0.otableHomeFragment;
                    }
                    else if(f0 instanceof OtableFragmentType.Post) {
                        v = T0.otablePostFragment;
                    }
                    else if(f0 instanceof OtableFragmentType.Comments) {
                        v = T0.otableCommentsFragment;
                    }
                    else {
                        throw new NoWhenBranchMatchedException();
                    }
                    navGraph0.setStartDestination(v);
                    if(f0 instanceof OtableFragmentType.Home) {
                        bundle0 = OtableHomeFragment.Companion.bundle(otableHome0);
                    }
                    else if(f0 instanceof OtableFragmentType.Post) {
                        String s = ((OtableFragmentType.Post)f0).getPostId();
                        OtablePostViewType otablePostViewType0 = ((OtableFragmentType.Post)f0).getViewType();
                        String s1 = ((OtableFragmentType.Post)f0).getSearchCtx();
                        bundle0 = OtablePostFragment.Companion.bundle(s, otablePostViewType0, s1);
                    }
                    else if(f0 instanceof OtableFragmentType.Comments) {
                        String s2 = ((OtableFragmentType.Comments)f0).getPostId();
                        String s3 = ((OtableFragmentType.Comments)f0).getTargetCommentId();
                        bundle0 = M.bundle$default(OtableCommentsFragment.Companion, s2, s3, null, null, 12, null);
                    }
                    else {
                        throw new NoWhenBranchMatchedException();
                    }
                    navController0.setGraph(navGraph0, bundle0);
                    return kotlin.L.INSTANCE;
                }
                if(!(((K)object0) instanceof net.daum.android.cafe.v5.presentation.screen.otable.J)) {
                    throw new NoWhenBranchMatchedException();
                }
                J j1 = ((OtableActivity)object1).getSupportFragmentManager().findFragmentById(T0.content_view);
                if(j1 != null) {
                    navController0 = g.findNavController(j1);
                }
                if(navController0 != null) {
                    TableRestrictedType tableRestrictedType0 = ((net.daum.android.cafe.v5.presentation.screen.otable.J)(((K)object0))).getRestrictedType();
                    NavGraph navGraph1 = navController0.getNavInflater().inflate(X0.nav_graph_otable_activity);
                    navGraph1.setStartDestination(T0.otableRestrictedHomeFragment);
                    navController0.setGraph(navGraph1, OtableRestrictedHomeFragment.Companion.bundle(tableRestrictedType0));
                }
                return kotlin.L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                if(!((OtableActivity)object1).i().isOtableHomeFetched()) {
                    OtableViewModel.fetchOtableHome$default(((OtableActivity)object1).i(), false, 1, null);
                }
                return kotlin.L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((H)object0), "it");
                if(!(((H)object0) instanceof G)) {
                    throw new NoWhenBranchMatchedException();
                }
                ((OtableActivity)object1).h();
                return kotlin.L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                ((OtableActivity)object1).i().requestProfileData();
                return kotlin.L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((OcafeErrorCode)object0), "errorCode");
                return A.areEqual(((OcafeErrorCode)object0), TableNotFound.INSTANCE) ? Boolean.valueOf(((OcafeFavoriteViewModel)object1).tryEmit(((OcafeFavoriteViewModel)object1).getShowAlertMessageEvent(), new E(new Api(((OcafeErrorCode)object0), null, null, 6, null), net.daum.android.cafe.v5.presentation.base.H.INSTANCE, null, false, 0, 0, 60, null))) : Boolean.valueOf(((OcafeFavoriteViewModel)object1).tryEmit(((OcafeFavoriteViewModel)object1).getShowAlertMessageEvent(), new E(OcafeError.Companion.message(Z0.OcafeActivity_sidemenu_restricted_unfollow_error, new Object[0]), net.daum.android.cafe.v5.presentation.base.H.INSTANCE, null, false, 0, 0, 60, null)));
            }
        }
    }
}


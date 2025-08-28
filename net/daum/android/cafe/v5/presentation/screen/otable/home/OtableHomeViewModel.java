package net.daum.android.cafe.v5.presentation.screen.otable.home;

import Fc.a;
import U7.p;
import U7.q;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.v5.data.repository.V;
import net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.OtableBlackModel;
import net.daum.android.cafe.v5.domain.model.OtableBlackTypeModel;
import net.daum.android.cafe.v5.domain.model.request.OtableBlackRequestModel;
import net.daum.android.cafe.v5.domain.usecase.home.b;
import net.daum.android.cafe.v5.domain.usecase.user.u;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.event.ViewPagerEvent;
import net.daum.android.cafe.v5.presentation.model.JoinedProfileType.Certified;
import net.daum.android.cafe.v5.presentation.model.OtableBlackType;
import net.daum.android.cafe.v5.presentation.model.OtableHome;
import net.daum.android.cafe.v5.presentation.model.OtableSimplified;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.model.UserTableSettings;

@Metadata(d1 = {"\u0000\u00B0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u0001WBK\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\b\b\u0001\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0006\u0010=\u001A\u00020>J\u000E\u0010?\u001A\u00020\u001D2\u0006\u0010@\u001A\u00020%J\u0010\u0010A\u001A\u00020>2\b\u0010B\u001A\u0004\u0018\u00010!J\u000E\u0010C\u001A\u00020>2\u0006\u0010D\u001A\u00020!J\u0016\u0010E\u001A\u00020\u001D2\u0006\u0010\u0013\u001A\u00020\u00142\u0006\u0010B\u001A\u00020!J\u0006\u0010F\u001A\u00020>J\u0006\u0010G\u001A\u00020\u001DJ\u000E\u0010H\u001A\u00020\u001D2\u0006\u0010I\u001A\u00020JJ\u0006\u0010K\u001A\u00020\u001DJ\u0006\u0010L\u001A\u00020>J\u0006\u0010M\u001A\u00020>J\u0006\u0010N\u001A\u00020>J\u0006\u0010O\u001A\u00020>J\u0006\u0010P\u001A\u00020>J\u0006\u0010Q\u001A\u00020>J\u0006\u0010R\u001A\u00020>J\u0006\u0010S\u001A\u00020>J\u000E\u0010T\u001A\u00020>2\u0006\u0010U\u001A\u00020VR\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u000EX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0010X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0012X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0014X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00190\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0017\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u001D0\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001BR\u0017\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020!0 \u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0014\u0010$\u001A\u00020%8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b&\u0010\'R\u0011\u0010(\u001A\u00020)8F\u00A2\u0006\u0006\u001A\u0004\b*\u0010+R\u0017\u0010,\u001A\b\u0012\u0004\u0012\u00020%0-\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010/R\u0017\u00100\u001A\b\u0012\u0004\u0012\u0002010\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u0010\u001BR\u0017\u00103\u001A\b\u0012\u0004\u0012\u0002010\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u0010\u001BR\u0017\u00105\u001A\b\u0012\u0004\u0012\u0002060\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b7\u0010\u001BR\u0017\u00108\u001A\b\u0012\u0004\u0012\u00020\u001D0\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b9\u0010\u001BR\u0017\u0010:\u001A\b\u0012\u0004\u0012\u00020;0 \u00A2\u0006\b\n\u0000\u001A\u0004\b<\u0010#\u00A8\u0006X"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/home/OtableHomeViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "cancelJoinTableUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/CancelJoinTableUseCase;", "setIsTableEnteredUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/SetIsTableEnteredUseCase;", "getBlackTableTypeUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/black/GetBlackTableTypeUseCase;", "setBlackTableTypeUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/black/SetBlackTableTypeUseCase;", "cancelAgreeAccTermsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/CancelAgreeAccTermsUseCase;", "visitLogRepository", "Lnet/daum/android/cafe/v5/data/repository/VisitLogRepository;", "tableId", "", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/v5/domain/usecase/home/CancelJoinTableUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/SetIsTableEnteredUseCase;Lnet/daum/android/cafe/v5/domain/usecase/black/GetBlackTableTypeUseCase;Lnet/daum/android/cafe/v5/domain/usecase/black/SetBlackTableTypeUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/CancelAgreeAccTermsUseCase;Lnet/daum/android/cafe/v5/data/repository/VisitLogRepository;J)V", "viewPagerEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/v5/presentation/event/ViewPagerEvent;", "getViewPagerEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "refreshLatestPostsEvent", "", "getRefreshLatestPostsEvent", "favoriteStateFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/favorite/FavoriteState;", "getFavoriteStateFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "tableHome", "Lnet/daum/android/cafe/v5/presentation/model/OtableHome;", "getTableHome", "()Lnet/daum/android/cafe/v5/presentation/model/OtableHome;", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "getTableType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "otableHomeLiveData", "Landroidx/lifecycle/MutableLiveData;", "getOtableHomeLiveData", "()Landroidx/lifecycle/MutableLiveData;", "sendToKakaoLinkEvent", "Lnet/daum/android/cafe/v5/presentation/model/OtableSimplified;", "getSendToKakaoLinkEvent", "shareTableUrlEvent", "getShareTableUrlEvent", "reportEvent", "Lnet/daum/android/cafe/v5/presentation/report/OcafeReportData;", "getReportEvent", "tryWriteEvent", "getTryWriteEvent", "bottomTabBarState", "Lnet/daum/android/cafe/v5/presentation/screen/otable/home/OtableHomeBottomTabBarState;", "getBottomTabBarState", "visitOcafeHome", "Lkotlinx/coroutines/Job;", "setOtableHome", "otableHome", "setFavoriteState", "favoriteState", "onFavoriteStateChanged", "resultState", "onDrawerFavoriteStateChanged", "cancelJoinTable", "getBlackTableType", "setBlackTableType", "type", "Lnet/daum/android/cafe/v5/presentation/model/OtableBlackType;", "cancelAgreeAccTerms", "refreshLatestPostList", "otableHomeTabRefreshed", "otableHomeTabReselected", "inviteTableViaKakaoTalk", "shareTableUrl", "reportTable", "reportTestNotAllowedUser", "requestWrite", "setBottomTabBarMoreEnabled", "moreEnabled", "", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableHomeViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final t A;
    public final X B;
    public final r C;
    public final r D;
    public final r E;
    public final r F;
    public final t G;
    public final b r;
    public final u s;
    public final a t;
    public final Fc.b u;
    public final net.daum.android.cafe.v5.domain.usecase.home.a v;
    public final V w;
    public final long x;
    public final r y;
    public final r z;

    public OtableHomeViewModel(r0 r00, b b0, u u0, a a0, Fc.b b1, net.daum.android.cafe.v5.domain.usecase.home.a a1, V v0, long v1) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(b0, "cancelJoinTableUseCase");
        A.checkNotNullParameter(u0, "setIsTableEnteredUseCase");
        A.checkNotNullParameter(a0, "getBlackTableTypeUseCase");
        A.checkNotNullParameter(b1, "setBlackTableTypeUseCase");
        A.checkNotNullParameter(a1, "cancelAgreeAccTermsUseCase");
        A.checkNotNullParameter(v0, "visitLogRepository");
        FavoriteState favoriteState0 = null;
        super(null, 1, null);
        this.r = b0;
        this.s = u0;
        this.t = a0;
        this.u = b1;
        this.v = a1;
        this.w = v0;
        this.x = v1;
        this.y = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.z = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.A = CafeFlow.Companion.stateFlow(None.INSTANCE);
        X x0 = r00.getLiveData("TABLE_HOME");
        this.B = x0;
        this.C = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.D = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.E = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.F = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        net.daum.android.cafe.v5.presentation.screen.otable.home.b b2 = new net.daum.android.cafe.v5.presentation.screen.otable.home.b(false, false, false, false, 15, null);
        this.G = CafeFlow.Companion.stateFlow(b2);
        Object object0 = x0.getValue();
        A.checkNotNull(object0);
        UserTableSettings userTableSettings0 = ((OtableHome)object0).getUserTableSettings();
        if(userTableSettings0 != null) {
            favoriteState0 = userTableSettings0.getFavoriteState();
        }
        this.setFavoriteState(favoriteState0);
    }

    public static final OtableHome access$getTableHome(OtableHomeViewModel otableHomeViewModel0) {
        Object object0 = otableHomeViewModel0.B.getValue();
        A.checkNotNull(object0);
        return (OtableHome)object0;
    }

    public final void cancelAgreeAccTerms() {
        CafeStateViewModel.launchInScopeWithState$default(this, this.v.invoke(), null, 1, null);
    }

    public final N0 cancelJoinTable() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int I$0;
            Object L$0;
            Object L$1;
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.cancelJoinTable.1(OtableHomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.cancelJoinTable.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                int v;
                OtableHomeViewModel otableHomeViewModel0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        if(OtableHomeViewModel.access$getTableHome(OtableHomeViewModel.this).asJoinedCertProfileType() != null) {
                            otableHomeViewModel0 = OtableHomeViewModel.this;
                            String s = LoginFacade.INSTANCE.getUserId();
                            this.L$0 = otableHomeViewModel0;
                            this.L$1 = null;
                            v = 0;
                            this.I$0 = 0;
                            this.label = 1;
                            if(otableHomeViewModel0.s.invoke(s, otableHomeViewModel0.x, false, this) == object1) {
                                return object1;
                            }
                            goto label_21;
                        }
                        break;
                    }
                    case 1: {
                        v = this.I$0;
                        Certified joinedProfileType$Certified1 = (Certified)this.L$1;
                        otableHomeViewModel0 = (OtableHomeViewModel)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                    label_21:
                        h h0 = j.onCompletion(otableHomeViewModel0.r.invoke(OtableHomeViewModel.access$getTableHome(otableHomeViewModel0).getTable().getTableId()), new q(null) {
                            int label;

                            {
                                OtableHomeViewModel.this = otableHomeViewModel0;
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((i)object0), ((Throwable)object1), ((d)object2));
                            }

                            public final Object invoke(i i0, Throwable throwable0, d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.cancelJoinTable.1.1.1(OtableHomeViewModel.this, d0).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                OtableHomeViewModel.this.tryEmit(OtableHomeViewModel.this.getFinishActivityEvent(), L.INSTANCE);
                                return L.INSTANCE;
                            }
                        });
                        this.L$0 = null;
                        this.L$1 = null;
                        this.I$0 = v;
                        this.label = 2;
                        if(CafeAsyncStateFlow.collectWithState$default(otableHomeViewModel0, h0, null, this, 1, null) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 2: {
                        Certified joinedProfileType$Certified0 = (Certified)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void getBlackTableType() {
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.t.invoke(this.x), new p(null) {
            Object L$0;
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.getBlackTableType.1(OtableHomeViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtableBlackModel)object0), ((d)object1));
            }

            public final Object invoke(OtableBlackModel otableBlackModel0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.getBlackTableType.1)this.create(otableBlackModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtableBlackModel otableBlackModel0 = (OtableBlackModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                OtableBlackTypeModel otableBlackTypeModel0 = otableBlackModel0.getType();
                Integer integer0 = O7.a.boxInt(OtableBlackType.Companion.from(otableBlackTypeModel0).toGetBlackTableTypeMessage());
                OtableHomeViewModel.this.tryEmit(OtableHomeViewModel.this.getShowToastMessageIdEvent(), integer0);
                return L.INSTANCE;
            }
        }), null, 1, null);
    }

    public final t getBottomTabBarState() {
        return this.G;
    }

    public final t getFavoriteStateFlow() {
        return this.A;
    }

    public final X getOtableHomeLiveData() {
        return this.B;
    }

    public final r getRefreshLatestPostsEvent() {
        return this.z;
    }

    public final r getReportEvent() {
        return this.E;
    }

    public final r getSendToKakaoLinkEvent() {
        return this.C;
    }

    public final r getShareTableUrlEvent() {
        return this.D;
    }

    public final TableType getTableType() {
        Object object0 = this.B.getValue();
        A.checkNotNull(object0);
        return ((OtableHome)object0).getTable().getTableType();
    }

    public final r getTryWriteEvent() {
        return this.F;
    }

    public final r getViewPagerEvent() {
        return this.y;
    }

    public final N0 inviteTableViaKakaoTalk() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.inviteTableViaKakaoTalk.1(OtableHomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.inviteTableViaKakaoTalk.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        OtableSimplified otableSimplified0 = OtableHomeViewModel.access$getTableHome(OtableHomeViewModel.this).getTable();
                        this.label = 1;
                        return OtableHomeViewModel.this.emit(OtableHomeViewModel.this.getSendToKakaoLinkEvent(), otableSimplified0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final void onDrawerFavoriteStateChanged(long v, FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        if(v == this.x) {
            this.onFavoriteStateChanged(favoriteState0);
        }
    }

    public final N0 onFavoriteStateChanged(FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "resultState");
        return CafeStateViewModel.launch$default(this, null, new p(favoriteState0, null) {
            final FavoriteState $resultState;
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                this.$resultState = favoriteState0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.onFavoriteStateChanged.1(OtableHomeViewModel.this, this.$resultState, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.onFavoriteStateChanged.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtableHomeViewModel.this.emit(OtableHomeViewModel.this.getFavoriteStateFlow(), this.$resultState, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 otableHomeTabRefreshed() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.otableHomeTabRefreshed.1(OtableHomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.otableHomeTabRefreshed.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtableHomeViewModel.this.emit(OtableHomeViewModel.this.getViewPagerEvent(), ViewPagerEvent.RefreshCurrentTab, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 otableHomeTabReselected() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.otableHomeTabReselected.1(OtableHomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.otableHomeTabReselected.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtableHomeViewModel.this.emit(OtableHomeViewModel.this.getViewPagerEvent(), ViewPagerEvent.TabReselected, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 refreshLatestPostList() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.refreshLatestPostList.1(OtableHomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.refreshLatestPostList.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtableHomeViewModel.this.emit(OtableHomeViewModel.this.getRefreshLatestPostsEvent(), L.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 reportTable() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.reportTable.1(OtableHomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.reportTable.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Oc.d d0 = new Oc.d(OtableHomeViewModel.this.x, false, 2, null);
                        this.label = 1;
                        return OtableHomeViewModel.this.emit(OtableHomeViewModel.this.getReportEvent(), d0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 reportTestNotAllowedUser() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.reportTestNotAllowedUser.1(OtableHomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.reportTestNotAllowedUser.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Oc.d d0 = new Oc.d(OtableHomeViewModel.this.x, true);
                        this.label = 1;
                        return OtableHomeViewModel.this.emit(OtableHomeViewModel.this.getReportEvent(), d0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 requestWrite() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.requestWrite.1(OtableHomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.requestWrite.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtableHomeViewModel.this.emit(OtableHomeViewModel.this.getTryWriteEvent(), L.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final void setBlackTableType(OtableBlackType otableBlackType0) {
        A.checkNotNullParameter(otableBlackType0, "type");
        OtableBlackRequestModel otableBlackRequestModel0 = otableBlackType0.toRequestModel();
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.u.invoke(this.x, otableBlackRequestModel0), new p(null) {
            Object L$0;
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.setBlackTableType.1(OtableHomeViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtableBlackModel)object0), ((d)object1));
            }

            public final Object invoke(OtableBlackModel otableBlackModel0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.setBlackTableType.1)this.create(otableBlackModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtableBlackModel otableBlackModel0 = (OtableBlackModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                Integer integer0 = O7.a.boxInt(OtableBlackType.Companion.from(otableBlackModel0.getType()).toSetBlackTableTypeMessage());
                OtableHomeViewModel.this.tryEmit(OtableHomeViewModel.this.getShowToastMessageIdEvent(), integer0);
                return L.INSTANCE;
            }
        }), null, 1, null);
    }

    public final N0 setBottomTabBarMoreEnabled(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $moreEnabled;
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                this.$moreEnabled = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.setBottomTabBarMoreEnabled.1(OtableHomeViewModel.this, this.$moreEnabled, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.setBottomTabBarMoreEnabled.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.home.b b0 = net.daum.android.cafe.v5.presentation.screen.otable.home.b.copy$default(((net.daum.android.cafe.v5.presentation.screen.otable.home.b)((net.daum.android.cafe.v5.presentation.base.i)OtableHomeViewModel.this.getBottomTabBarState()).getValue()), false, false, false, this.$moreEnabled, 7, null);
                        this.label = 1;
                        return OtableHomeViewModel.this.emit(OtableHomeViewModel.this.getBottomTabBarState(), b0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 setFavoriteState(FavoriteState favoriteState0) {
        return CafeStateViewModel.launch$default(this, null, new p(favoriteState0, null) {
            final FavoriteState $favoriteState;
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                this.$favoriteState = favoriteState0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.setFavoriteState.1(OtableHomeViewModel.this, this.$favoriteState, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.setFavoriteState.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        OtableHomeViewModel otableHomeViewModel0 = OtableHomeViewModel.this;
                        t t0 = otableHomeViewModel0.getFavoriteStateFlow();
                        FavoriteState favoriteState0 = this.$favoriteState;
                        if(favoriteState0 == null) {
                            favoriteState0 = None.INSTANCE;
                        }
                        this.label = 1;
                        return otableHomeViewModel0.emit(t0, favoriteState0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final void setOtableHome(OtableHome otableHome0) {
        A.checkNotNullParameter(otableHome0, "otableHome");
        this.B.setValue(otableHome0);
    }

    public final N0 shareTableUrl() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.shareTableUrl.1(OtableHomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.shareTableUrl.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        OtableSimplified otableSimplified0 = OtableHomeViewModel.access$getTableHome(OtableHomeViewModel.this).getTable();
                        this.label = 1;
                        return OtableHomeViewModel.this.emit(OtableHomeViewModel.this.getShareTableUrlEvent(), otableSimplified0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 visitOcafeHome() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableHomeViewModel.this = otableHomeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.visitOcafeHome.1(OtableHomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel.visitOcafeHome.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return ((VisitLogRepositoryImpl)OtableHomeViewModel.this.w).visitOcafeHome(OtableHomeViewModel.this.x, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }
}


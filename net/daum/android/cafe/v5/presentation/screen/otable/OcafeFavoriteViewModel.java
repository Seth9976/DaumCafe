package net.daum.android.cafe.v5.presentation.screen.otable;

import Jc.a;
import Jc.c;
import Qc.d;
import U7.l;
import U7.p;
import Uc.b;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.domain.feature.i;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.usecase.user.GetUserSideMenuUseCase;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;

@Metadata(d1 = {"\u0000\u007F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\t*\u00010\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B;\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\b\b\u0001\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u000E\u00102\u001A\u00020%2\u0006\u00103\u001A\u00020\u001FJ \u00104\u001A\u0002052\u0006\u00106\u001A\u0002072\u0006\u00108\u001A\u0002092\b\b\u0002\u0010:\u001A\u00020;J\u0016\u0010<\u001A\u0002052\u0006\u00106\u001A\u0002072\u0006\u00108\u001A\u000209J0\u0010=\u001A\u00020%2\u0006\u00106\u001A\u0002072\u0006\u00108\u001A\u0002092\u0006\u0010>\u001A\u00020;2\b\b\u0002\u0010:\u001A\u00020;H\u0082@\u00A2\u0006\u0002\u0010?J \u0010@\u001A\u0002052\u0006\u00106\u001A\u0002072\u0006\u00108\u001A\u0002092\u0006\u0010A\u001A\u00020;H\u0002J\u001E\u0010B\u001A\u0002052\u0006\u00106\u001A\u0002072\u0006\u00108\u001A\u0002092\u0006\u0010C\u001A\u00020;R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u000E\u0010\u000F\u001A\u00020\u0010X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u001F0\u001E\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0017\u0010\"\u001A\b\u0012\u0004\u0012\u00020\u001F0\u001E\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010!R\u0017\u0010$\u001A\b\u0012\u0004\u0012\u00020%0\u001E\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010!R\u001E\u0010\'\u001A\u00020(8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b)\u0010*\"\u0004\b+\u0010,R\u000E\u0010-\u001A\u00020.X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u0010/\u001A\u000200X\u0082\u0004\u00A2\u0006\u0004\n\u0002\u00101\u00A8\u0006D"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "addOtableFavoriteUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/favorite/AddOtableFavoriteUseCase;", "deleteOtableFavoriteUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/favorite/DeleteOtableFavoriteUseCase;", "addOtableNewPostAlimUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/favorite/AddOtableNewPostAlimUseCase;", "deleteOtableNewPostAlimUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/favorite/DeleteOtableNewPostAlimUseCase;", "getFavoriteTableListUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetUserSideMenuUseCase;", "ocafeFavoriteGuideRepository", "Lnet/daum/android/cafe/v5/domain/feature/OcafeFavoriteGuideRepository;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/favorite/AddOtableFavoriteUseCase;Lnet/daum/android/cafe/v5/domain/usecase/favorite/DeleteOtableFavoriteUseCase;Lnet/daum/android/cafe/v5/domain/usecase/favorite/AddOtableNewPostAlimUseCase;Lnet/daum/android/cafe/v5/domain/usecase/favorite/DeleteOtableNewPostAlimUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/GetUserSideMenuUseCase;Lnet/daum/android/cafe/v5/domain/feature/OcafeFavoriteGuideRepository;)V", "getAddOtableFavoriteUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/favorite/AddOtableFavoriteUseCase;", "getDeleteOtableFavoriteUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/favorite/DeleteOtableFavoriteUseCase;", "getAddOtableNewPostAlimUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/favorite/AddOtableNewPostAlimUseCase;", "getDeleteOtableNewPostAlimUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/favorite/DeleteOtableNewPostAlimUseCase;", "getGetFavoriteTableListUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/GetUserSideMenuUseCase;", "favoriteStateChangedEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/TableFavoriteStateInfo;", "getFavoriteStateChangedEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "showSuggestNewPostNoticeDialogEvent", "getShowSuggestNewPostNoticeDialogEvent", "showSuggestTurnOnNotificationEvent", "", "getShowSuggestTurnOnNotificationEvent", "favoriteStateEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtableFavoriteStateEventBus;", "getFavoriteStateEventBus", "()Lnet/daum/android/cafe/v5/presentation/screen/OtableFavoriteStateEventBus;", "setFavoriteStateEventBus", "(Lnet/daum/android/cafe/v5/presentation/screen/OtableFavoriteStateEventBus;)V", "errorHandler", "Lnet/daum/android/cafe/v5/presentation/screen/error/table/OcafeDrawerErrorHandler;", "maxCountCheckHandler", "net/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel$maxCountCheckHandler$1", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel$maxCountCheckHandler$1;", "applyFavoriteChanged", "favoriteStateInfo", "toggleFavorite", "Lkotlinx/coroutines/Job;", "tableId", "", "currentState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "ignoreSuggestNotice", "", "toggleNewPostAlim", "requestFavorite", "favorite", "(JLnet/daum/android/cafe/favorite/FavoriteState;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestNewPostNotice", "notice", "onNewPostNoticeSuggestResponse", "response", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeFavoriteViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final b A;
    public final g B;
    public d favoriteStateEventBus;
    public final a r;
    public final c s;
    public final Jc.b t;
    public final Jc.d u;
    public final GetUserSideMenuUseCase v;
    public final i w;
    public final r x;
    public final r y;
    public final r z;

    public OcafeFavoriteViewModel(a a0, c c0, Jc.b b0, Jc.d d0, GetUserSideMenuUseCase getUserSideMenuUseCase0, i i0) {
        A.checkNotNullParameter(a0, "addOtableFavoriteUseCase");
        A.checkNotNullParameter(c0, "deleteOtableFavoriteUseCase");
        A.checkNotNullParameter(b0, "addOtableNewPostAlimUseCase");
        A.checkNotNullParameter(d0, "deleteOtableNewPostAlimUseCase");
        A.checkNotNullParameter(getUserSideMenuUseCase0, "getFavoriteTableListUseCase");
        A.checkNotNullParameter(i0, "ocafeFavoriteGuideRepository");
        super(null, 1, null);
        this.r = a0;
        this.s = c0;
        this.t = b0;
        this.u = d0;
        this.v = getUserSideMenuUseCase0;
        this.w = i0;
        this.x = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.y = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.z = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.A = new b(new n(this, 4));
        this.B = new g(this);
    }

    public static final b access$getErrorHandler$p(OcafeFavoriteViewModel ocafeFavoriteViewModel0) {
        return ocafeFavoriteViewModel0.A;
    }

    public static final i access$getOcafeFavoriteGuideRepository$p(OcafeFavoriteViewModel ocafeFavoriteViewModel0) {
        return ocafeFavoriteViewModel0.w;
    }

    public static final Object access$requestFavorite(OcafeFavoriteViewModel ocafeFavoriteViewModel0, long v, FavoriteState favoriteState0, boolean z, boolean z1, kotlin.coroutines.d d0) {
        Object object0 = CafeAsyncStateFlow.collectWithState$default(ocafeFavoriteViewModel0, ocafeFavoriteViewModel0.onSuccess(ocafeFavoriteViewModel0.onError(ocafeFavoriteViewModel0.onError((z ? ocafeFavoriteViewModel0.r.invoke(v) : ocafeFavoriteViewModel0.s.invoke(v)), ocafeFavoriteViewModel0.B), ocafeFavoriteViewModel0.A), new OcafeFavoriteViewModel.requestFavorite.2(favoriteState0, v, ocafeFavoriteViewModel0, z1, null)), null, d0, 1, null);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final N0 access$requestNewPostNotice(OcafeFavoriteViewModel ocafeFavoriteViewModel0, long v, FavoriteState favoriteState0, boolean z) {
        ocafeFavoriteViewModel0.getClass();
        return CafeStateViewModel.launch$default(ocafeFavoriteViewModel0, null, new OcafeFavoriteViewModel.requestNewPostNotice.1(ocafeFavoriteViewModel0, z, v, favoriteState0, null), 1, null);
    }

    public final void applyFavoriteChanged(TableFavoriteStateInfo tableFavoriteStateInfo0) {
        A.checkNotNullParameter(tableFavoriteStateInfo0, "favoriteStateInfo");
        this.tryEmit(this.x, tableFavoriteStateInfo0);
    }

    public final a getAddOtableFavoriteUseCase() {
        return this.r;
    }

    public final Jc.b getAddOtableNewPostAlimUseCase() {
        return this.t;
    }

    public final c getDeleteOtableFavoriteUseCase() {
        return this.s;
    }

    public final Jc.d getDeleteOtableNewPostAlimUseCase() {
        return this.u;
    }

    public final r getFavoriteStateChangedEvent() {
        return this.x;
    }

    public final d getFavoriteStateEventBus() {
        d d0 = this.favoriteStateEventBus;
        if(d0 != null) {
            return d0;
        }
        A.throwUninitializedPropertyAccessException("favoriteStateEventBus");
        return null;
    }

    public final GetUserSideMenuUseCase getGetFavoriteTableListUseCase() {
        return this.v;
    }

    public final r getShowSuggestNewPostNoticeDialogEvent() {
        return this.y;
    }

    public final r getShowSuggestTurnOnNotificationEvent() {
        return this.z;
    }

    public final N0 onNewPostNoticeSuggestResponse(long v, FavoriteState favoriteState0, boolean z) {
        A.checkNotNullParameter(favoriteState0, "currentState");
        return CafeStateViewModel.launch$default(this, null, new p(this, v, favoriteState0, null) {
            final FavoriteState $currentState;
            final boolean $response;
            final long $tableId;
            int label;

            {
                this.$response = z;
                OcafeFavoriteViewModel.this = ocafeFavoriteViewModel0;
                this.$tableId = v;
                this.$currentState = favoriteState0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel.onNewPostNoticeSuggestResponse.1(this.$response, OcafeFavoriteViewModel.this, this.$tableId, this.$currentState, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel.onNewPostNoticeSuggestResponse.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(this.$response) {
                    OcafeFavoriteViewModel.access$requestNewPostNotice(OcafeFavoriteViewModel.this, this.$tableId, this.$currentState, true);
                    return L.INSTANCE;
                }
                OcafeFavoriteViewModel.this.tryEmit(OcafeFavoriteViewModel.this.getShowToastMessageIdEvent(), O7.a.boxInt(Z0.OcafeActivity_toast_not_follow_to_follow));
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void setFavoriteStateEventBus(d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.favoriteStateEventBus = d0;
    }

    public final N0 toggleFavorite(long v, FavoriteState favoriteState0, boolean z) {
        A.checkNotNullParameter(favoriteState0, "currentState");
        return CafeStateViewModel.launch$default(this, null, new p(favoriteState0, v, z, null) {
            final FavoriteState $currentState;
            final boolean $ignoreSuggestNotice;
            final long $tableId;
            int label;

            {
                OcafeFavoriteViewModel.this = ocafeFavoriteViewModel0;
                this.$currentState = favoriteState0;
                this.$tableId = v;
                this.$ignoreSuggestNotice = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel.toggleFavorite.1(OcafeFavoriteViewModel.this, this.$currentState, this.$tableId, this.$ignoreSuggestNotice, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel.toggleFavorite.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel.toggleFavorite.1.1 ocafeFavoriteViewModel$toggleFavorite$1$10 = new l(OcafeFavoriteViewModel.this, this.$tableId, this.$ignoreSuggestNotice, null) {
                            final FavoriteState $currentState;
                            final boolean $ignoreSuggestNotice;
                            final long $tableId;
                            int I$0;
                            int label;

                            {
                                this.$currentState = favoriteState0;
                                OcafeFavoriteViewModel.this = ocafeFavoriteViewModel0;
                                this.$tableId = v;
                                this.$ignoreSuggestNotice = z;
                                super(1, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel.toggleFavorite.1.1(this.$currentState, OcafeFavoriteViewModel.this, this.$tableId, this.$ignoreSuggestNotice, d0);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((kotlin.coroutines.d)object0));
                            }

                            public final Object invoke(kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel.toggleFavorite.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        boolean z = this.$currentState.isFavorite();
                                        this.I$0 = !z;
                                        this.label = 1;
                                        return OcafeFavoriteViewModel.access$requestFavorite(OcafeFavoriteViewModel.this, this.$tableId, this.$currentState, !z, this.$ignoreSuggestNotice, this) == object1 ? object1 : L.INSTANCE;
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
                        };
                        this.label = 1;
                        return CafeStateViewModel.showLoadingWith$default(OcafeFavoriteViewModel.this, 0L, ocafeFavoriteViewModel$toggleFavorite$1$10, this, 1, null) == object1 ? object1 : L.INSTANCE;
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

    public static N0 toggleFavorite$default(OcafeFavoriteViewModel ocafeFavoriteViewModel0, long v, FavoriteState favoriteState0, boolean z, int v1, Object object0) {
        if((v1 & 4) != 0) {
            z = false;
        }
        return ocafeFavoriteViewModel0.toggleFavorite(v, favoriteState0, z);
    }

    public final N0 toggleNewPostAlim(long v, FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "currentState");
        return CafeStateViewModel.launch$default(this, null, new p(favoriteState0, v, null) {
            final FavoriteState $currentState;
            final long $tableId;
            int label;

            {
                OcafeFavoriteViewModel.this = ocafeFavoriteViewModel0;
                this.$currentState = favoriteState0;
                this.$tableId = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel.toggleNewPostAlim.1(OcafeFavoriteViewModel.this, this.$currentState, this.$tableId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel.toggleNewPostAlim.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel.toggleNewPostAlim.1.1 ocafeFavoriteViewModel$toggleNewPostAlim$1$10 = new l(OcafeFavoriteViewModel.this, this.$tableId, null) {
                            final FavoriteState $currentState;
                            final long $tableId;
                            int label;

                            {
                                this.$currentState = favoriteState0;
                                OcafeFavoriteViewModel.this = ocafeFavoriteViewModel0;
                                this.$tableId = v;
                                super(1, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel.toggleNewPostAlim.1.1(this.$currentState, OcafeFavoriteViewModel.this, this.$tableId, d0);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((kotlin.coroutines.d)object0));
                            }

                            public final Object invoke(kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel.toggleNewPostAlim.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                boolean z = this.$currentState.isSubscribed();
                                OcafeFavoriteViewModel.access$requestNewPostNotice(OcafeFavoriteViewModel.this, this.$tableId, this.$currentState, !z);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return CafeStateViewModel.showLoadingWith$default(OcafeFavoriteViewModel.this, 0L, ocafeFavoriteViewModel$toggleNewPostAlim$1$10, this, 1, null) == object1 ? object1 : L.INSTANCE;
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


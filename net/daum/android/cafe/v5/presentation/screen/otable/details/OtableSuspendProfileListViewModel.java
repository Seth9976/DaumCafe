package net.daum.android.cafe.v5.presentation.screen.otable.details;

import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.domain.feature.OtableProfileSuspendFeature;
import net.daum.android.cafe.v5.domain.feature.n;
import net.daum.android.cafe.v5.domain.model.SuspendProfileListModel;
import net.daum.android.cafe.v5.domain.model.SuspendProfileModel;
import net.daum.android.cafe.v5.domain.usecase.user.m;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Companion;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.SuspendProfileList;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.i;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001CB#\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\b\u0001\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\u0006\u0010\u0015\u001A\u00020\u0016J\u0006\u0010\u0017\u001A\u00020\u0016J\u000E\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u001BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0017\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableSuspendProfileListViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableSuspendProfileListUiState;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableSuspendProfileUiEvent;", "getSuspendProfileListUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetSuspendProfileListUseCase;", "otableProfileSuspendFeature", "Lnet/daum/android/cafe/v5/domain/feature/OtableProfileSuspendFeature;", "tableId", "", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/user/GetSuspendProfileListUseCase;Lnet/daum/android/cafe/v5/domain/feature/OtableProfileSuspendFeature;J)V", "getGetSuspendProfileListUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/GetSuspendProfileListUseCase;", "getTableId", "()J", "suspendProfileListCount", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "", "getSuspendProfileListCount", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "setUp", "", "fetchSuspendProfileList", "unsuspendProfile", "Lkotlinx/coroutines/Job;", "suspendProfileModel", "Lnet/daum/android/cafe/v5/domain/model/SuspendProfileModel;", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableSuspendProfileListViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final m r;
    public final OtableProfileSuspendFeature s;
    public final long t;
    public final r u;

    public OtableSuspendProfileListViewModel(m m0, OtableProfileSuspendFeature otableProfileSuspendFeature0, long v) {
        A.checkNotNullParameter(m0, "getSuspendProfileListUseCase");
        A.checkNotNullParameter(otableProfileSuspendFeature0, "otableProfileSuspendFeature");
        super(new v(null, 1, null));
        this.r = m0;
        this.s = otableProfileSuspendFeature0;
        this.t = v;
        this.u = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        j.launchIn(j.onEach(((net.daum.android.cafe.v5.domain.feature.m)otableProfileSuspendFeature0.connectFlow(this)).getResultEvent(), new p(null) {
            int label;

            {
                OtableSuspendProfileListViewModel.this = otableSuspendProfileListViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.1.1(OtableSuspendProfileListViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((n)object0), ((d)object1));
            }

            public final Object invoke(n n0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.1.1)this.create(n0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                OtableSuspendProfileListViewModel.this.fetchSuspendProfileList();
                return L.INSTANCE;
            }
        }), this.getScope());
    }

    public final void fetchSuspendProfileList() {
        this.launchInScopeWithState(CafeStateStoreFlow.stateValueFlow$default(this, null, new w(this, 0), 1, null), new i(28));

        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel$fetchSuspendProfileList$1$1", f = "OtableSuspendProfileListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/SuspendProfileList;", "it", "Lnet/daum/android/cafe/v5/domain/model/SuspendProfileListModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.1 extends SuspendLambda implements p {
            Object L$0;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.1(d d0) {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.1(d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((SuspendProfileListModel)object0), ((d)object1));
            }

            public final Object invoke(SuspendProfileListModel suspendProfileListModel0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.1)this.create(suspendProfileListModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                SuspendProfileListModel suspendProfileListModel0 = (SuspendProfileListModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return SuspendProfileList.Companion.from(suspendProfileListModel0);
            }
        }


        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel$fetchSuspendProfileList$1$2", f = "OtableSuspendProfileListViewModel.kt", i = {0}, l = {52}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/SuspendProfileList;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.2 extends SuspendLambda implements p {
            Object L$0;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.2(OtableSuspendProfileListViewModel otableSuspendProfileListViewModel0, d d0) {
                OtableSuspendProfileListViewModel.this = otableSuspendProfileListViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.2(OtableSuspendProfileListViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((SuspendProfileList)object0), ((d)object1));
            }

            public final Object invoke(SuspendProfileList suspendProfileList0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.2)this.create(suspendProfileList0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                SuspendProfileList suspendProfileList0 = (SuspendProfileList)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.L$0 = null;
                        this.label = 1;
                        return OtableSuspendProfileListViewModel.this.emit(OtableSuspendProfileListViewModel.this.getSuspendProfileListCount(), O7.a.boxInt(suspendProfileList0.getSuspendProfiles().size()), this) == object1 ? object1 : L.INSTANCE;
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
        }


        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel$fetchSuspendProfileList$1$4", f = "OtableSuspendProfileListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.4 extends SuspendLambda implements l {
            int label;

            public net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.4(d d0) {
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.4(d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.4)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return Companion.error$default(OcafeError.Companion, ErrorLayoutType.OTABLE_SUSPEND_PROFILE_LIST_EMPTY, null, 2, null);
            }
        }

    }

    public final m getGetSuspendProfileListUseCase() {
        return this.r;
    }

    public final r getSuspendProfileListCount() {
        return this.u;
    }

    public final long getTableId() {
        return this.t;
    }

    public final void setUp() {
        this.fetchSuspendProfileList();
    }

    public final N0 unsuspendProfile(SuspendProfileModel suspendProfileModel0) {
        A.checkNotNullParameter(suspendProfileModel0, "suspendProfileModel");
        return CafeStateViewModel.launch$default(this, null, new p(suspendProfileModel0, null) {
            final SuspendProfileModel $suspendProfileModel;
            int label;

            {
                OtableSuspendProfileListViewModel.this = otableSuspendProfileListViewModel0;
                this.$suspendProfileModel = suspendProfileModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.unsuspendProfile.1(OtableSuspendProfileListViewModel.this, this.$suspendProfileModel, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.unsuspendProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtableSuspendProfileListViewModel.this.s.unsuspendProfile(this.$suspendProfileModel.getTableId(), this.$suspendProfileModel.getProfileId(), this) == object1 ? object1 : L.INSTANCE;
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


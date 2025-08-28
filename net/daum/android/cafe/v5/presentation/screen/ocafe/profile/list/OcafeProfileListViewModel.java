package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list;

import U7.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.ErrorHandleParam;
import net.daum.android.cafe.v5.domain.model.OcafeProfileInfoModelKt;
import net.daum.android.cafe.v5.domain.model.OcafeProfileModel;
import net.daum.android.cafe.v5.domain.usecase.user.k;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.ProfileType;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0018\u001A\u00020\u0019R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u001D\u0010\u0010\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00110\f¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u000FR\u0017\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/list/OcafeProfileListViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "getOcafeProfileListUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeProfileListUseCase;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeProfileListUseCase;)V", "getGetOcafeProfileListUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeProfileListUseCase;", "publicProfileFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "getPublicProfileFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "certifiedProfileListFlow", "", "getCertifiedProfileListFlow", "showCertifiedProfileListEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "", "getShowCertifiedProfileListEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "fetchOcafeProfileList", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileListViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final k r;
    public final t s;
    public final t t;
    public final r u;

    public OcafeProfileListViewModel(k k0) {
        A.checkNotNullParameter(k0, "getOcafeProfileListUseCase");
        super(null, 1, null);
        this.r = k0;
        OcafeProfile ocafeProfile0 = OcafeProfile.Companion.empty(ProfileType.PUBLIC);
        this.s = CafeFlow.Companion.stateFlow(ocafeProfile0);
        this.t = CafeFlow.Companion.stateFlow(h0.emptyList());
        this.u = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public final void fetchOcafeProfileList() {
        this.launchInScopeWithState(this.onSuccess(this.showLoading(this.r.invoke()), new p(null) {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                OcafeProfileListViewModel.this = ocafeProfileListViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.OcafeProfileListViewModel.fetchOcafeProfileList.1(OcafeProfileListViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((List)object0), ((d)object1));
            }

            public final Object invoke(List list0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.OcafeProfileListViewModel.fetchOcafeProfileList.1)this.create(list0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Collection collection1;
                OcafeProfileListViewModel ocafeProfileListViewModel1;
                List list2;
                List list0 = (List)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                int v = 0;
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        OcafeProfileModel ocafeProfileModel0 = OcafeProfileInfoModelKt.findPublic(list0);
                        if(ocafeProfileModel0 != null) {
                            OcafeProfile ocafeProfile0 = OcafeProfile.Companion.from(ocafeProfileModel0);
                            this.L$0 = list0;
                            this.L$1 = null;
                            this.I$0 = 0;
                            this.label = 1;
                            if(OcafeProfileListViewModel.this.emit(OcafeProfileListViewModel.this.getPublicProfileFlow(), ocafeProfile0, this) == object1) {
                                return object1;
                            }
                        }
                        goto label_21;
                    }
                    case 1: {
                        OcafeProfileModel ocafeProfileModel1 = (OcafeProfileModel)this.L$1;
                        kotlin.r.throwOnFailure(object0);
                    label_21:
                        Iterable iterable0 = OcafeProfileInfoModelKt.filterCertified(list0);
                        list2 = new ArrayList();
                        for(Object object2: iterable0) {
                            list2.add(OcafeProfile.Companion.from(((OcafeProfileModel)object2)));
                        }
                        OcafeProfileListViewModel ocafeProfileListViewModel0 = OcafeProfileListViewModel.this;
                        this.L$0 = null;
                        this.L$1 = list2;
                        this.L$2 = ocafeProfileListViewModel0;
                        this.L$3 = list2;
                        this.I$0 = 0;
                        this.label = 2;
                        if(ocafeProfileListViewModel0.emit(ocafeProfileListViewModel0.getCertifiedProfileListFlow(), list2, this) == object1) {
                            return object1;
                        }
                        ocafeProfileListViewModel1 = ocafeProfileListViewModel0;
                        collection1 = list2;
                        break;
                    }
                    case 2: {
                        v = this.I$0;
                        list2 = (List)this.L$3;
                        ocafeProfileListViewModel1 = (OcafeProfileListViewModel)this.L$2;
                        collection1 = (Collection)this.L$1;
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 3: {
                        List list1 = (List)this.L$2;
                        Collection collection0 = (Collection)this.L$1;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.L$0 = null;
                this.L$1 = collection1;
                this.L$2 = null;
                this.L$3 = null;
                this.I$0 = v;
                this.label = 3;
                return ocafeProfileListViewModel1.emit(ocafeProfileListViewModel1.getShowCertifiedProfileListEvent(), O7.a.boxBoolean(((boolean)(true ^ list2.isEmpty()))), this) == object1 ? object1 : L.INSTANCE;
            }
        }), ErrorHandleParam.Companion.getFINISH_VIEW_ON_ERROR());
    }

    public final t getCertifiedProfileListFlow() {
        return this.t;
    }

    public final k getGetOcafeProfileListUseCase() {
        return this.r;
    }

    public final t getPublicProfileFlow() {
        return this.s;
    }

    public final r getShowCertifiedProfileListEvent() {
        return this.u;
    }
}


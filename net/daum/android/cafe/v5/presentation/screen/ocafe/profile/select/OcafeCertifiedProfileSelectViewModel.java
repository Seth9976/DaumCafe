package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select;

import U7.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.v5.domain.model.ErrorHandleParam;
import net.daum.android.cafe.v5.domain.model.OcafeProfileInfoModelKt;
import net.daum.android.cafe.v5.domain.model.OcafeProfileModel;
import net.daum.android.cafe.v5.domain.usecase.user.k;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect.Item;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect.New;
import net.daum.android.cafe.v5.presentation.model.ProfileType;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u001A\u001A\u00020\u001BJ\u000E\u0010\u001C\u001A\u00020\u001B2\u0006\u0010\u001D\u001A\u00020\u0015J\u0018\u0010\u001C\u001A\u00020\u001B2\u0006\u0010\u001E\u001A\u00020\u00152\u0006\u0010\u001F\u001A\u00020 H\u0002R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u001D\u0010\u0010\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\f¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u000FR\u0019\u0010\u0014\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\f¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u000FR\u0013\u0010\u0017\u001A\u0004\u0018\u00010\r8F¢\u0006\u0006\u001A\u0004\b\u0018\u0010\u0019¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/select/OcafeCertifiedProfileSelectViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "getOcafeProfileListUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeProfileListUseCase;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeProfileListUseCase;)V", "getGetOcafeProfileListUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeProfileListUseCase;", "publicProfileFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "getPublicProfileFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "certifiedProfileListFlow", "", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect;", "getCertifiedProfileListFlow", "selectedProfileFlow", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect$Item;", "getSelectedProfileFlow", "ocafeProfile", "getOcafeProfile", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "fetchOcafeProfileList", "", "selectProfile", "item", "profile", "isSelected", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeCertifiedProfileSelectViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final k r;
    public final t s;
    public final t t;
    public final t u;

    public OcafeCertifiedProfileSelectViewModel(k k0) {
        A.checkNotNullParameter(k0, "getOcafeProfileListUseCase");
        super(null, 1, null);
        this.r = k0;
        OcafeProfile ocafeProfile0 = OcafeProfile.Companion.empty(ProfileType.PUBLIC);
        this.s = CafeFlow.Companion.stateFlow(ocafeProfile0);
        this.t = CafeFlow.Companion.stateFlow(h0.emptyList());
        this.u = CafeFlow.Companion.stateFlow();
    }

    public final void b(Item ocafeProfileSelect$Item0, boolean z) {
        t t0 = this.t;
        List list0 = s0.toMutableList(((Collection)((i)t0).getValue()));
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(object0 instanceof Item) {
                arrayList0.add(object0);
            }
        }
        Object object1 = null;
        for(Object object2: arrayList0) {
            if(A.areEqual(((Item)object2).getProfileId(), ocafeProfileSelect$Item0.getProfileId())) {
                object1 = object2;
                break;
            }
        }
        A.checkNotNull(object1);
        int v = list0.indexOf(((Item)object1));
        Item ocafeProfileSelect$Item1 = Item.copy$default(((Item)object1), null, null, null, null, null, null, false, 0x7F, null);
        ocafeProfileSelect$Item1.setSelected(z);
        list0.set(v, ocafeProfileSelect$Item1);
        this.tryEmit(t0, list0);
    }

    public final void fetchOcafeProfileList() {
        this.launchInScopeWithState(this.onSuccess(this.showLoading(this.r.invoke()), new p(null) {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                OcafeCertifiedProfileSelectViewModel.this = ocafeCertifiedProfileSelectViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.OcafeCertifiedProfileSelectViewModel.fetchOcafeProfileList.1(OcafeCertifiedProfileSelectViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((List)object0), ((d)object1));
            }

            public final Object invoke(List list0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.OcafeCertifiedProfileSelectViewModel.fetchOcafeProfileList.1)this.create(list0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                List list0 = (List)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        OcafeProfileModel ocafeProfileModel0 = OcafeProfileInfoModelKt.findPublic(list0);
                        if(ocafeProfileModel0 != null) {
                            OcafeProfile ocafeProfile0 = OcafeProfile.Companion.from(ocafeProfileModel0);
                            this.L$0 = list0;
                            this.L$1 = null;
                            this.I$0 = 0;
                            this.label = 1;
                            if(OcafeCertifiedProfileSelectViewModel.this.emit(OcafeCertifiedProfileSelectViewModel.this.getPublicProfileFlow(), ocafeProfile0, this) == object1) {
                                return object1;
                            }
                        }
                        break;
                    }
                    case 1: {
                        OcafeProfileModel ocafeProfileModel1 = (OcafeProfileModel)this.L$1;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        List list1 = (List)this.L$2;
                        Collection collection0 = (Collection)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                Iterable iterable0 = OcafeProfileInfoModelKt.filterCertified(list0);
                ArrayList arrayList0 = new ArrayList();
                OcafeCertifiedProfileSelectViewModel ocafeCertifiedProfileSelectViewModel0 = OcafeCertifiedProfileSelectViewModel.this;
                for(Object object2: iterable0) {
                    Item ocafeProfileSelect$Item0 = Item.Companion.from(((OcafeProfileModel)object2));
                    OcafeProfile ocafeProfile1 = ocafeCertifiedProfileSelectViewModel0.getOcafeProfile();
                    if(ocafeProfile1 != null && A.areEqual(ocafeProfile1.getProfileId(), ocafeProfileSelect$Item0.getProfileId())) {
                        ocafeProfileSelect$Item0.setSelected(true);
                    }
                    arrayList0.add(ocafeProfileSelect$Item0);
                }
                OcafeCertifiedProfileSelectViewModel ocafeCertifiedProfileSelectViewModel1 = OcafeCertifiedProfileSelectViewModel.this;
                if(arrayList0.size() < 4) {
                    arrayList0.add(New.INSTANCE);
                }
                this.L$0 = null;
                this.L$1 = arrayList0;
                this.L$2 = null;
                this.I$0 = 0;
                this.label = 2;
                return ocafeCertifiedProfileSelectViewModel1.emit(ocafeCertifiedProfileSelectViewModel1.getCertifiedProfileListFlow(), arrayList0, this) == object1 ? object1 : L.INSTANCE;
            }
        }), ErrorHandleParam.Companion.getFINISH_VIEW_ON_ERROR());
    }

    public final t getCertifiedProfileListFlow() {
        return this.t;
    }

    public final k getGetOcafeProfileListUseCase() {
        return this.r;
    }

    public final OcafeProfile getOcafeProfile() {
        Item ocafeProfileSelect$Item0 = (Item)((i)this.u).getValue();
        return ocafeProfileSelect$Item0 == null ? null : ocafeProfileSelect$Item0.toOcafeProfile();
    }

    public final t getPublicProfileFlow() {
        return this.s;
    }

    public final t getSelectedProfileFlow() {
        return this.u;
    }

    public final void selectProfile(Item ocafeProfileSelect$Item0) {
        A.checkNotNullParameter(ocafeProfileSelect$Item0, "item");
        t t0 = this.u;
        Item ocafeProfileSelect$Item1 = (Item)((i)t0).getValue();
        if(ocafeProfileSelect$Item1 != null) {
            if(A.areEqual(ocafeProfileSelect$Item1.getProfileId(), ocafeProfileSelect$Item0.getProfileId())) {
                return;
            }
            this.b(ocafeProfileSelect$Item1, false);
        }
        this.b(ocafeProfileSelect$Item0, true);
        this.tryEmit(t0, ocafeProfileSelect$Item0);
    }
}


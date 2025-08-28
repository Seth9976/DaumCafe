package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified;

import O7.a;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.UserCertifiedInfoModel;
import net.daum.android.cafe.v5.domain.usecase.user.l;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.UserInfo.Certified;
import net.daum.android.cafe.v5.presentation.model.UserInfo.NotCertified;
import net.daum.android.cafe.v5.presentation.model.UserInfo;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0010\u001A\u00020\u0011R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0019\u0010\u000B\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/certified/OcafeProfileCertifiedViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "getOcafeUserCertifiedInfoUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeUserCertifiedInfoUseCase;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeUserCertifiedInfoUseCase;)V", "getGetOcafeUserCertifiedInfoUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/GetOcafeUserCertifiedInfoUseCase;", "myCertifiedInfo", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/v5/presentation/model/UserInfo$Certified;", "getMyCertifiedInfo", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "fetchCertified", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileCertifiedViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final l r;
    public final t s;

    public OcafeProfileCertifiedViewModel(l l0) {
        A.checkNotNullParameter(l0, "getOcafeUserCertifiedInfoUseCase");
        super(null, 1, null);
        this.r = l0;
        this.s = CafeFlow.Companion.stateFlow();
    }

    public final void fetchCertified() {
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.r.invoke(), new p(null) {
            Object L$0;
            int label;

            {
                OcafeProfileCertifiedViewModel.this = ocafeProfileCertifiedViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.OcafeProfileCertifiedViewModel.fetchCertified.1(OcafeProfileCertifiedViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((UserCertifiedInfoModel)object0), ((d)object1));
            }

            public final Object invoke(UserCertifiedInfoModel userCertifiedInfoModel0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.OcafeProfileCertifiedViewModel.fetchCertified.1)this.create(userCertifiedInfoModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                UserCertifiedInfoModel userCertifiedInfoModel0 = (UserCertifiedInfoModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                UserInfo userInfo0 = UserInfo.Companion.from(userCertifiedInfoModel0);
                if(userInfo0 instanceof Certified) {
                    OcafeProfileCertifiedViewModel.this.tryEmit(OcafeProfileCertifiedViewModel.this.getMyCertifiedInfo(), userInfo0);
                    return L.INSTANCE;
                }
                if(!(userInfo0 instanceof NotCertified)) {
                    throw new NoWhenBranchMatchedException();
                }
                OcafeProfileCertifiedViewModel.this.tryEmit(OcafeProfileCertifiedViewModel.this.getShowToastMessageIdEvent(), a.boxInt(Z0.OcafeProfileCertifiedActivity_not_certified));
                OcafeProfileCertifiedViewModel.this.tryEmit(OcafeProfileCertifiedViewModel.this.getFinishActivityEvent(), L.INSTANCE);
                return L.INSTANCE;
            }
        }), null, 1, null);
    }

    public final l getGetOcafeUserCertifiedInfoUseCase() {
        return this.r;
    }

    public final t getMyCertifiedInfo() {
        return this.s;
    }
}


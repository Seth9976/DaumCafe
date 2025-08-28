package net.daum.android.cafe.v5.presentation.screen.otable;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.domain.model.OcafeProfileModel;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel$fetchCertifiedProfile$2", f = "OtableViewModel.kt", i = {0}, l = {0xCF}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableViewModel.fetchCertifiedProfile.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableViewModel.fetchCertifiedProfile.2(OtableViewModel otableViewModel0, kotlin.coroutines.d d0) {
        OtableViewModel.this = otableViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableViewModel.fetchCertifiedProfile.2(OtableViewModel.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((OcafeProfileModel)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(OcafeProfileModel ocafeProfileModel0, kotlin.coroutines.d d0) {
        return ((OtableViewModel.fetchCertifiedProfile.2)this.create(ocafeProfileModel0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        OcafeProfileModel ocafeProfileModel0 = (OcafeProfileModel)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                OcafeProfile ocafeProfile0 = OcafeProfile.Companion.from(ocafeProfileModel0);
                this.L$0 = null;
                this.label = 1;
                return OtableViewModel.this.emit(OtableViewModel.access$getTableLocalProfileFlow$p(OtableViewModel.this), ocafeProfile0, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}


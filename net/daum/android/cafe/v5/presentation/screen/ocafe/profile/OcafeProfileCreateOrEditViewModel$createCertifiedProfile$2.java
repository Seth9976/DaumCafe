package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.ProfileIdModel;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.F;
import net.daum.android.cafe.v5.presentation.model.OcafeError;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel$createCertifiedProfile$2", f = "OcafeProfileCreateOrEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/model/ProfileIdModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeProfileCreateOrEditViewModel.createCertifiedProfile.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OcafeProfileCreateOrEditViewModel.createCertifiedProfile.2(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0, kotlin.coroutines.d d0) {
        OcafeProfileCreateOrEditViewModel.this = ocafeProfileCreateOrEditViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OcafeProfileCreateOrEditViewModel.createCertifiedProfile.2(OcafeProfileCreateOrEditViewModel.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((ProfileIdModel)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(ProfileIdModel profileIdModel0, kotlin.coroutines.d d0) {
        return ((OcafeProfileCreateOrEditViewModel.createCertifiedProfile.2)this.create(profileIdModel0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        ProfileIdModel profileIdModel0 = (ProfileIdModel)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        E e0 = new E(OcafeError.Companion.message(Z0.debug_message_for_succeed_certified_profile_created, new Object[0]), new F(new w(OcafeProfileCreateOrEditViewModel.this, profileIdModel0, 0)), null, false, 0, 0, 60, null);
        OcafeProfileCreateOrEditViewModel.this.tryEmit(OcafeProfileCreateOrEditViewModel.this.getShowAlertMessageEvent(), e0);
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$0(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0, ProfileIdModel profileIdModel0) {
        ocafeProfileCreateOrEditViewModel0.tryEmit(ocafeProfileCreateOrEditViewModel0.getOnSuccessEvent(), profileIdModel0.getProfileId());
        return L.INSTANCE;
    }
}


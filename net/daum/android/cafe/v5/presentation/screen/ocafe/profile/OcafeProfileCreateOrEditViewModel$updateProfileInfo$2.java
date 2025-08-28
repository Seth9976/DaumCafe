package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.EmptyModel;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.F;
import net.daum.android.cafe.v5.presentation.model.OcafeError;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel$updateProfileInfo$2", f = "OcafeProfileCreateOrEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/model/EmptyModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeProfileCreateOrEditViewModel.updateProfileInfo.2 extends SuspendLambda implements p {
    final String $profileId;
    int label;

    public OcafeProfileCreateOrEditViewModel.updateProfileInfo.2(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0, String s, kotlin.coroutines.d d0) {
        OcafeProfileCreateOrEditViewModel.this = ocafeProfileCreateOrEditViewModel0;
        this.$profileId = s;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OcafeProfileCreateOrEditViewModel.updateProfileInfo.2(OcafeProfileCreateOrEditViewModel.this, this.$profileId, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((EmptyModel)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(EmptyModel emptyModel0, kotlin.coroutines.d d0) {
        return ((OcafeProfileCreateOrEditViewModel.updateProfileInfo.2)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        E e0 = new E(OcafeError.Companion.message(Z0.debug_message_for_succeed_modify_profile, new Object[0]), new F(new w(OcafeProfileCreateOrEditViewModel.this, this.$profileId, 2)), null, false, 0, 0, 60, null);
        OcafeProfileCreateOrEditViewModel.this.tryEmit(OcafeProfileCreateOrEditViewModel.this.getShowAlertMessageEvent(), e0);
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$0(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0, String s) {
        ocafeProfileCreateOrEditViewModel0.tryEmit(ocafeProfileCreateOrEditViewModel0.getOnSuccessEvent(), s);
        return L.INSTANCE;
    }
}


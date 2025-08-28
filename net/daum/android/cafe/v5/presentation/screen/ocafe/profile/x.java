package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import O7.a;
import U7.p;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.CannotUseIllegalityFilming;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.ProfileNicknameAlreadyExist;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode;

public final class x implements p {
    public final OcafeProfileCreateOrEditViewModel b;

    public x(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0) {
        super();
        this.b = ocafeProfileCreateOrEditViewModel0;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Api)object0), ((d)object1));
    }

    public Object invoke(Api ocafeError$Api0, d d0) {
        OcafeErrorCode ocafeErrorCode0 = ocafeError$Api0.getErrorCode();
        boolean z = A.areEqual(ocafeErrorCode0, ProfileNicknameAlreadyExist.INSTANCE);
        OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0 = this.b;
        if(z) {
            ocafeProfileCreateOrEditViewModel0.tryEmit(ocafeProfileCreateOrEditViewModel0.getDraftValidityEvent(), new q(r.INSTANCE, false, 2, null));
            return a.boxBoolean(true);
        }
        if(ocafeErrorCode0 instanceof CannotUseIllegalityFilming) {
            ocafeProfileCreateOrEditViewModel0.updateImageUrl("");
        }
        return a.boxBoolean(false);
    }
}


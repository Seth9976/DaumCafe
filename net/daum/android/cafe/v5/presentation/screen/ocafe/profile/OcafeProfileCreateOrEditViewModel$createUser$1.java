package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel", f = "OcafeProfileCreateOrEditViewModel.kt", i = {0, 1}, l = {0x9F, 0xA0}, m = "createUser", n = {"draft", "draft"}, s = {"L$0", "L$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeProfileCreateOrEditViewModel.createUser.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public OcafeProfileCreateOrEditViewModel.createUser.1(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0, kotlin.coroutines.d d0) {
        OcafeProfileCreateOrEditViewModel.this = ocafeProfileCreateOrEditViewModel0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return OcafeProfileCreateOrEditViewModel.access$createUser(OcafeProfileCreateOrEditViewModel.this, null, this);
    }
}


package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import U7.a;
import net.daum.android.cafe.v5.domain.model.CreateUserModel;
import net.daum.android.cafe.v5.domain.model.ProfileIdModel;

public final class w implements a {
    public final int b;
    public final OcafeProfileCreateOrEditViewModel c;
    public final Object d;

    public w(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0, Object object0, int v) {
        this.b = v;
        this.c = ocafeProfileCreateOrEditViewModel0;
        this.d = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                return OcafeProfileCreateOrEditViewModel.createCertifiedProfile.2.invokeSuspend$lambda$0(this.c, ((ProfileIdModel)this.d));
            }
            case 1: {
                return OcafeProfileCreateOrEditViewModel.createUser.2.invokeSuspend$lambda$0(this.c, ((CreateUserModel)this.d));
            }
            default: {
                return OcafeProfileCreateOrEditViewModel.updateProfileInfo.2.invokeSuspend$lambda$0(this.c, ((String)this.d));
            }
        }
    }
}


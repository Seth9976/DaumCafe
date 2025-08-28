package net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel;

import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.OcafeRandomImageModel;
import net.daum.android.cafe.v5.domain.model.Tenth2UploadResultModel;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth.YearPair;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.model.UserInfo.Certified;
import net.daum.android.cafe.v5.presentation.model.request.OtableCreateDraft;

public final class v implements l {
    public final int b;
    public final Object c;

    public v(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                return net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.fetchTableRandomProfileImage.1.1.invokeSuspend$lambda$0(((OcafeRandomImageModel)object1), ((OtableCreateDraft)object0));
            }
            case 1: {
                return net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestUserCertifiedInfo.1.1.1.invokeSuspend$lambda$0(((Certified)object1), ((OtableCreateDraft)object0));
            }
            case 2: {
                return OcafeCreateOtableViewModel.uploadCurrentProfileImage.2.invokeSuspend$lambda$0(((Tenth2UploadResultModel)object1), ((G)object0));
            }
            case 3: {
                A.checkNotNullParameter(((OtableCreateDraft)object0), "$this$setDraftState");
                return OtableCreateDraft.copy$default(((OtableCreateDraft)object0), null, null, null, ((TableType)object1), null, false, null, null, 0xF7, null);
            }
            default: {
                A.checkNotNullParameter(((CertifiedTableYearOfBirth)object0), "$this$setConditionState");
                return CertifiedTableYearOfBirth.copy$default(((CertifiedTableYearOfBirth)object0), 0, ((YearPair)object1), ((YearPair)object1).isSet(), 1, null);
            }
        }
    }
}


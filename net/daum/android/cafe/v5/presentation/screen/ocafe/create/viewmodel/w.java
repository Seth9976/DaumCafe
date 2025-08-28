package net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel;

import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableGender;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth;

public final class w implements l {
    public final int b;

    public w(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                return net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.invokeSuspend$lambda$1$lambda$0(((G)object0));
            }
            case 1: {
                A.checkNotNullParameter(((CertifiedTableYearOfBirth)object0), "$this$setConditionState");
                return CertifiedTableYearOfBirth.copy$default(((CertifiedTableYearOfBirth)object0), 0, null, !((CertifiedTableYearOfBirth)object0).isChecked(), 3, null);
            }
            case 2: {
                A.checkNotNullParameter(((CertifiedTableGender)object0), "$this$setConditionState");
                return CertifiedTableGender.copy$default(((CertifiedTableGender)object0), null, !((CertifiedTableGender)object0).isChecked(), 1, null);
            }
            case 3: {
                A.checkNotNullParameter(((G)object0), "<this>");
                return ((G)object0).getDraftErrorTypeHolder();
            }
            case 4: {
                A.checkNotNullParameter(((CertifiedTableGender)object0), "<this>");
                return (CertifiedTableGender)object0;
            }
            default: {
                A.checkNotNullParameter(((CertifiedTableYearOfBirth)object0), "<this>");
                return (CertifiedTableYearOfBirth)object0;
            }
        }
    }
}


package net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.model.request.OtableCreateDraft;

public final class s implements l {
    public final int b;
    public final OcafeCreateOtableViewModel c;

    public s(OcafeCreateOtableViewModel ocafeCreateOtableViewModel0, int v) {
        this.b = v;
        this.c = ocafeCreateOtableViewModel0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        OcafeCreateOtableViewModel ocafeCreateOtableViewModel0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((G)object0), "uiState");
            TableType tableType0 = ((G)object0).getDraft().toggleType();
            if(tableType0.isCertified()) {
                ocafeCreateOtableViewModel0.requestToCreateTableWithTableType(TableType.Certified);
                return L.INSTANCE;
            }
            ocafeCreateOtableViewModel0.updateTableType(tableType0);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((G)object0), "uiState");
        OtableCreateDraft otableCreateDraft0 = ((G)object0).getDraft();
        if(otableCreateDraft0.getTableType().isCertified()) {
            ocafeCreateOtableViewModel0.setEvent(new C(otableCreateDraft0));
            return L.INSTANCE;
        }
        ocafeCreateOtableViewModel0.requestCreateTable();
        return L.INSTANCE;
    }
}


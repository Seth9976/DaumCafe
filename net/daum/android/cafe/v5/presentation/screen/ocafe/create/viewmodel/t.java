package net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel;

import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.model.request.OtableCreateDraft;

public final class t implements l {
    public final int b;
    public final Object c;
    public final Object d;

    public t(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.c;
        Object object2 = this.d;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((G)object0), "$this$setState");
                return G.copy$default(((G)object0), null, ((OtableCreateDraft)((l)object1).invoke(((G)object0).getDraft())), ((i)((l)object2).invoke(((G)object0))), 1, null);
            }
            case 1: {
                A.checkNotNullParameter(((G)object0), "$this$setState");
                return G.copy$default(((G)object0), null, ((G)object0).getDraft().copy(((l)object1), ((l)object2)), null, 5, null);
            }
            default: {
                return net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestToCreateTableWithTableType.1.invokeSuspend$lambda$2(((OcafeCreateOtableViewModel)object1), ((TableType)object2), ((G)object0));
            }
        }
    }
}


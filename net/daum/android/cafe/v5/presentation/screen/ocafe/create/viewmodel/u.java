package net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel;

import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.request.OtableCreateDraft;

public final class u implements l {
    public final int b;
    public final String c;

    public u(String s, int v) {
        this.b = v;
        this.c = s;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        String s = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((G)object0), "$this$setDraftState");
                return A.areEqual(s, ((G)object0).getDraft().getName()) ? ((G)object0).getDraftErrorTypeHolder() : c.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((OtableCreateDraft)object0), "$this$setDraftState");
                return OtableCreateDraft.copy$default(((OtableCreateDraft)object0), null, null, this.c, null, null, false, null, null, 0xFB, null);
            }
            case 2: {
                A.checkNotNullParameter(((OtableCreateDraft)object0), "$this$setDraftState");
                return OtableCreateDraft.copy$default(((OtableCreateDraft)object0), this.c, null, null, null, null, false, null, null, 0xFE, null);
            }
            case 3: {
                A.checkNotNullParameter(((G)object0), "$this$setDraftState");
                return A.areEqual(s, ((G)object0).getDraft().getDescription()) ? ((G)object0).getDraftErrorTypeHolder() : c.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((OtableCreateDraft)object0), "$this$setDraftState");
                return OtableCreateDraft.copy$default(((OtableCreateDraft)object0), null, this.c, null, null, null, false, null, null, 0xFD, null);
            }
            default: {
                A.checkNotNullParameter(((OtableCreateDraft)object0), "$this$setDraftState");
                return OtableCreateDraft.copy$default(((OtableCreateDraft)object0), null, null, null, null, null, false, this.c, null, 0xBF, null);
            }
        }
    }
}


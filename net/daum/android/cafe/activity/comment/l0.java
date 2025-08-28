package net.daum.android.cafe.activity.comment;

import U7.a;
import U7.l;
import kotlin.L;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;

public final class l0 implements a {
    public final int b;
    public final Object c;
    public final Comments d;

    public l0(Object object0, Comments comments0, int v) {
        this.b = v;
        this.c = object0;
        this.d = comments0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Comments comments0 = this.d;
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                ((CommentsViewModel)object0).getClass();
                CafeStateViewModel.launch$default(((CommentsViewModel)object0), null, new CommentsViewModel.scrollImmediateToComment.1(((CommentsViewModel)object0), comments0.getTargetCmtdataId(), null), 1, null);
                return L.INSTANCE;
            }
            case 1: {
                ((CommentsViewModel)object0).getClass();
                CafeStateViewModel.launch$default(((CommentsViewModel)object0), null, new CommentsViewModel.scrollImmediateToComment.1(((CommentsViewModel)object0), comments0.getTargetCmtdataId(), null), 1, null);
                return L.INSTANCE;
            }
            default: {
                if(((l)object0) != null) {
                    ((l)object0).invoke(comments0.getTargetCmtdataId());
                }
                return L.INSTANCE;
            }
        }
    }
}


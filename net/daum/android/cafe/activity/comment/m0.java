package net.daum.android.cafe.activity.comment;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;

public final class m0 implements l {
    public final int b;
    public final CommentsViewModel c;

    public m0(CommentsViewModel commentsViewModel0, int v) {
        this.b = v;
        this.c = commentsViewModel0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        CommentsViewModel commentsViewModel0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((Api)object0), "error");
                Throwable throwable0 = ((Api)object0).getCause();
                if(throwable0 instanceof NestedCafeException && A.areEqual("60005", ((NestedCafeException)throwable0).getInternalResultCode())) {
                    commentsViewModel0.j(Z0.comments_delete_comment_toast);
                    CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.clearLastCommentId.1(commentsViewModel0, null), 1, null);
                    commentsViewModel0.k();
                    return L.INSTANCE;
                }
                commentsViewModel0.f(((Api)object0));
                return L.INSTANCE;
            }
            case 1: {
                commentsViewModel0.getClass();
                CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.showCommentInViewport.1(commentsViewModel0, ((int)(((Integer)object0))), null), 1, null);
                return L.INSTANCE;
            }
            case 2: {
                CommentsLoader.IgnoreValue commentsLoader$IgnoreValue0 = (CommentsLoader.IgnoreValue)object0;
                CommentsViewModel.loadPrevious$default(commentsViewModel0, null, 1, null);
                return L.INSTANCE;
            }
            case 3: {
                CommentsLoader.IgnoreValue commentsLoader$IgnoreValue1 = (CommentsLoader.IgnoreValue)object0;
                CommentsViewModel.loadNext$default(commentsViewModel0, null, 1, null);
                return L.INSTANCE;
            }
            default: {
                int v = commentsViewModel0.b(((int)(((Integer)object0))), false);
                if(v != -1) {
                    commentsViewModel0.i(v, true);
                }
                return L.INSTANCE;
            }
        }
    }
}


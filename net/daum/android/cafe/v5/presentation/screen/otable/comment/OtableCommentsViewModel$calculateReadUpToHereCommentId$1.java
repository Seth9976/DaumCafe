package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel", f = "OtableCommentsViewModel.kt", i = {0}, l = {274}, m = "calculateReadUpToHereCommentId", n = {"$this$calculateReadUpToHereCommentId"}, s = {"L$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsViewModel.calculateReadUpToHereCommentId.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;

    public OtableCommentsViewModel.calculateReadUpToHereCommentId.1(OtableCommentsViewModel otableCommentsViewModel0, kotlin.coroutines.d d0) {
        OtableCommentsViewModel.this = otableCommentsViewModel0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return OtableCommentsViewModel.access$calculateReadUpToHereCommentId(OtableCommentsViewModel.this, null, this);
    }
}


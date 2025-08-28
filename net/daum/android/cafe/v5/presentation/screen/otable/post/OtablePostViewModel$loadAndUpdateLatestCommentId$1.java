package net.daum.android.cafe.v5.presentation.screen.otable.post;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel", f = "OtablePostViewModel.kt", i = {0, 0, 1, 1}, l = {0xBF, 0xC0}, m = "loadAndUpdateLatestCommentId", n = {"latestCommentId", "param", "latestCommentId", "param"}, s = {"L$0", "L$1", "L$0", "L$1"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtablePostViewModel.loadAndUpdateLatestCommentId.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;

    public OtablePostViewModel.loadAndUpdateLatestCommentId.1(OtablePostViewModel otablePostViewModel0, kotlin.coroutines.d d0) {
        OtablePostViewModel.this = otablePostViewModel0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return OtablePostViewModel.access$loadAndUpdateLatestCommentId(OtablePostViewModel.this, null, this);
    }
}


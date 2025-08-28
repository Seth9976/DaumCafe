package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import O7.d;
import U7.l;
import Z7.B;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.f1;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment$showCommentToTop$1", f = "OtableCommentsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsFragment.showCommentToTop.1 extends SuspendLambda implements l {
    final boolean $highlight;
    final int $pos;
    int label;

    public OtableCommentsFragment.showCommentToTop.1(OtableCommentsFragment otableCommentsFragment0, int v, boolean z, kotlin.coroutines.d d0) {
        OtableCommentsFragment.this = otableCommentsFragment0;
        this.$pos = v;
        this.$highlight = z;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new OtableCommentsFragment.showCommentToTop.1(OtableCommentsFragment.this, this.$pos, this.$highlight, d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((OtableCommentsFragment.showCommentToTop.1)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        f1 f10 = OtableCommentsFragment.access$getBinding(OtableCommentsFragment.this).rcvComments.getLayoutManager();
        A.checkNotNull(f10, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if(OtableCommentsFragment.access$getBinding(OtableCommentsFragment.this).rcvComments.isLayoutSuppressed()) {
            return L.INSTANCE;
        }
        OtableCommentsFragment.access$getBinding(OtableCommentsFragment.this).rcvComments.stopScroll();
        int v = OtableCommentsFragment.this.getAdapter().getItemCount();
        int v1 = B.coerceIn(this.$pos, 0, v - 1);
        OtableCommentsFragment.access$getBinding(OtableCommentsFragment.this).rcvComments.scrollToPosition(v1);
        ((LinearLayoutManager)f10).scrollToPositionWithOffset(v1, 0);
        if(this.$highlight) {
            OtableCommentsFragment.this.getAdapter().setHighlightCommentId(OtableCommentsFragment.this.getAdapter().getCommentIdByPos(v1));
        }
        return L.INSTANCE;
    }
}


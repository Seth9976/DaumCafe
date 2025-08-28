package net.daum.android.cafe.activity.comment;

import O7.d;
import U7.p;
import Y9.b;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.model.history.ReadUnreadCheckable.Cafe;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.v5.presentation.base.i;

@d(c = "net.daum.android.cafe.activity.comment.CommentsViewModel$checkAndUpdateLastReadComment$1", f = "CommentsViewModel.kt", i = {0}, l = {0x45B}, m = "invokeSuspend", n = {"lastCommentId"}, s = {"I$0"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CommentsViewModel.checkAndUpdateLastReadComment.1 extends SuspendLambda implements p {
    final List $comments;
    int I$0;
    int label;

    public CommentsViewModel.checkAndUpdateLastReadComment.1(List list0, CommentsViewModel commentsViewModel0, kotlin.coroutines.d d0) {
        this.$comments = list0;
        CommentsViewModel.this = commentsViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new CommentsViewModel.checkAndUpdateLastReadComment.1(this.$comments, CommentsViewModel.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CommentsViewModel.checkAndUpdateLastReadComment.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                b b0 = (b)s0.lastOrNull(this.$comments);
                if(b0 != null) {
                    int v = b0.getRelatedParentCommentId();
                    if(v > ((LastReadCommentId)((i)CommentsViewModel.this.getLastReadCommentId()).getValue()).asInt()) {
                        String s = CommentsViewModel.access$requireGrpId(CommentsViewModel.this);
                        Cafe readUnreadCheckable$Cafe0 = ReadUnreadCheckable.Companion.createCafeParam(s, CommentsViewModel.this.getArticleInfo().getFldid(), CommentsViewModel.this.getArticleInfo().getDataid());
                        this.I$0 = v;
                        this.label = 1;
                        if(CommentsViewModel.access$getUpdateReadPostCommentUseCase$p(CommentsViewModel.this).invoke(readUnreadCheckable$Cafe0, String.valueOf(v), this) == object1) {
                            return object1;
                        }
                    }
                    return L.INSTANCE;
                }
                return L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}


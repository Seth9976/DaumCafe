package net.daum.android.cafe.activity.comment;

import O7.d;
import O7.i;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.model.history.ReadUnreadCheckable.Cafe;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;

@d(c = "net.daum.android.cafe.activity.comment.CommentsViewModel$fetchLastReadCommentFromDb$1", f = "CommentsViewModel.kt", i = {1}, l = {1101, 1108}, m = "invokeSuspend", n = {"lastReadFromDatabase"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CommentsViewModel.fetchLastReadCommentFromDb.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public CommentsViewModel.fetchLastReadCommentFromDb.1(CommentsViewModel commentsViewModel0, kotlin.coroutines.d d0) {
        CommentsViewModel.this = commentsViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new CommentsViewModel.fetchLastReadCommentFromDb.1(CommentsViewModel.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CommentsViewModel.fetchLastReadCommentFromDb.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                String s = CommentsViewModel.access$requireGrpId(CommentsViewModel.this);
                Cafe readUnreadCheckable$Cafe0 = ReadUnreadCheckable.Companion.createCafeParam(s, CommentsViewModel.this.getArticleInfo().getFldid(), CommentsViewModel.this.getArticleInfo().getDataid());
                this.label = 1;
                object0 = CommentsViewModel.access$getGetReadPostLatestCommentIdUseCase$p(CommentsViewModel.this).invoke(readUnreadCheckable$Cafe0, this);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                LastReadCommentId lastReadCommentId0 = (LastReadCommentId)this.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        this.L$0 = i.nullOutSpilledVariable(((LastReadCommentId)object0));
        this.label = 2;
        return CommentsViewModel.this.emit(CommentsViewModel.this.getLastReadCommentId(), ((LastReadCommentId)object0), this) == object1 ? object1 : L.INSTANCE;
    }
}


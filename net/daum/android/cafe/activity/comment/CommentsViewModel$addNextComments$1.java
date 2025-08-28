package net.daum.android.cafe.activity.comment;

import O7.d;
import U7.a;
import U7.p;
import Y9.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.v5.presentation.base.i;

@d(c = "net.daum.android.cafe.activity.comment.CommentsViewModel$addNextComments$1", f = "CommentsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CommentsViewModel.addNextComments.1 extends SuspendLambda implements p {
    final List $comments;
    final boolean $hasLastComment;
    final a $onSubmitList;
    int label;

    public CommentsViewModel.addNextComments.1(CommentsViewModel commentsViewModel0, List list0, a a0, boolean z, kotlin.coroutines.d d0) {
        CommentsViewModel.this = commentsViewModel0;
        this.$comments = list0;
        this.$onSubmitList = a0;
        this.$hasLastComment = z;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new CommentsViewModel.addNextComments.1(CommentsViewModel.this, this.$comments, this.$onSubmitList, this.$hasLastComment, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CommentsViewModel.addNextComments.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        Pair pair0 = (Pair)((i)CommentsViewModel.access$getCommentsWithOnSubmit$p(CommentsViewModel.this)).getValue();
        List list0 = this.$comments;
        boolean z = this.$hasLastComment;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        int v = 0;
        for(Object object1: list0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            boolean z1 = z && v == h0.getLastIndex(list0);
            arrayList0.add(b.Companion.from(((Comment)object1), false, z1));
            ++v;
        }
        List list1 = B.join(((List)pair0.getFirst()), arrayList0);
        CommentsViewModel.access$setCommentItems(CommentsViewModel.this, list1, this.$onSubmitList);
        return L.INSTANCE;
    }
}


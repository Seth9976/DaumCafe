package net.daum.android.cafe.activity.comment;

import O7.d;
import U7.a;
import U7.p;
import Y9.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.model.Comment;

@d(c = "net.daum.android.cafe.activity.comment.CommentsViewModel$setComments$1", f = "CommentsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CommentsViewModel.setComments.1 extends SuspendLambda implements p {
    final List $comments;
    final boolean $hasFirstComment;
    final boolean $isLastCommentLoaded;
    final a $onSubmitList;
    int label;

    public CommentsViewModel.setComments.1(List list0, CommentsViewModel commentsViewModel0, a a0, boolean z, boolean z1, kotlin.coroutines.d d0) {
        this.$comments = list0;
        CommentsViewModel.this = commentsViewModel0;
        this.$onSubmitList = a0;
        this.$hasFirstComment = z;
        this.$isLastCommentLoaded = z1;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new CommentsViewModel.setComments.1(this.$comments, CommentsViewModel.this, this.$onSubmitList, this.$hasFirstComment, this.$isLastCommentLoaded, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CommentsViewModel.setComments.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        boolean z = this.$hasFirstComment;
        boolean z1 = this.$isLastCommentLoaded;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.$comments, 10));
        int v = 0;
        for(Object object1: this.$comments) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            arrayList0.add(b.Companion.from(((Comment)object1), z && v == 0, z1));
            ++v;
        }
        CommentsViewModel.access$setCommentItems(CommentsViewModel.this, arrayList0, this.$onSubmitList);
        return L.INSTANCE;
    }
}


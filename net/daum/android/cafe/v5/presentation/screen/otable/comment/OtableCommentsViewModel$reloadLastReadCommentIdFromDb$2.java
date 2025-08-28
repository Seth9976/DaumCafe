package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import O7.d;
import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.model.history.ReadUnreadCheckable.Table;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel$reloadLastReadCommentIdFromDb$2", f = "OtableCommentsViewModel.kt", i = {}, l = {606}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/activity/comment/LastReadCommentId;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsViewModel.reloadLastReadCommentIdFromDb.2 extends SuspendLambda implements l {
    int label;

    public OtableCommentsViewModel.reloadLastReadCommentIdFromDb.2(OtableCommentsViewModel otableCommentsViewModel0, kotlin.coroutines.d d0) {
        OtableCommentsViewModel.this = otableCommentsViewModel0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new OtableCommentsViewModel.reloadLastReadCommentIdFromDb.2(OtableCommentsViewModel.this, d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((OtableCommentsViewModel.reloadLastReadCommentIdFromDb.2)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                Table readUnreadCheckable$Table0 = ReadUnreadCheckable.Companion.createTableParam(OtableCommentsViewModel.this.getTableId(), OtableCommentsViewModel.this.getPostId());
                this.label = 1;
                object0 = OtableCommentsViewModel.access$getGetReadPostLatestCommentIdUseCase$p(OtableCommentsViewModel.this).invoke(readUnreadCheckable$Table0, this);
                return object0 == object1 ? object1 : object0;
            }
            case 1: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}


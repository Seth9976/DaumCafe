package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import Mc.e;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.presentation.base.i;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel$notifyCommentCountUpdate$1", f = "OtableCommentsViewModel.kt", i = {0}, l = {190}, m = "invokeSuspend", n = {"totalCount"}, s = {"I$0"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsViewModel.notifyCommentCountUpdate.1 extends SuspendLambda implements p {
    int I$0;
    int label;

    public OtableCommentsViewModel.notifyCommentCountUpdate.1(OtableCommentsViewModel otableCommentsViewModel0, kotlin.coroutines.d d0) {
        OtableCommentsViewModel.this = otableCommentsViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableCommentsViewModel.notifyCommentCountUpdate.1(OtableCommentsViewModel.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OtableCommentsViewModel.notifyCommentCountUpdate.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                int v = ((b0)((i)OtableCommentsViewModel.this.getCommentsListFlow()).getValue()).getTotalCount();
                if(v >= 0) {
                    e e0 = new e(OtableCommentsViewModel.this.getTableId(), OtableCommentsViewModel.this.getPostId(), ((b0)((i)OtableCommentsViewModel.this.getCommentsListFlow()).getValue()).getTotalCount());
                    this.I$0 = v;
                    this.label = 1;
                    if(OtableCommentsViewModel.access$getPostUpdateEventBus$p(OtableCommentsViewModel.this).produceEvent(e0, this) == object1) {
                        return object1;
                    }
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


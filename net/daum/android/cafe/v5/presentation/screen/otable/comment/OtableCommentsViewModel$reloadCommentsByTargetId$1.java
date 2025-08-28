package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.model.OtablePostTargetComments;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel$reloadCommentsByTargetId$1", f = "OtableCommentsViewModel.kt", i = {}, l = {394}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsViewModel.reloadCommentsByTargetId.1 extends SuspendLambda implements p {
    final OtablePostTargetComments $result;
    final boolean $scrollToTargetPosition;
    int label;

    public OtableCommentsViewModel.reloadCommentsByTargetId.1(OtableCommentsViewModel otableCommentsViewModel0, OtablePostTargetComments otablePostTargetComments0, boolean z, kotlin.coroutines.d d0) {
        OtableCommentsViewModel.this = otableCommentsViewModel0;
        this.$result = otablePostTargetComments0;
        this.$scrollToTargetPosition = z;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableCommentsViewModel.reloadCommentsByTargetId.1(OtableCommentsViewModel.this, this.$result, this.$scrollToTargetPosition, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OtableCommentsViewModel.reloadCommentsByTargetId.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                ((b0)((i)OtableCommentsViewModel.this.getCommentsListFlow()).getValue()).clear();
                net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.reloadCommentsByTargetId.1.1 otableCommentsViewModel$reloadCommentsByTargetId$1$10 = new p(this.$scrollToTargetPosition, null) {
                    final OtablePostTargetComments $result;
                    final boolean $scrollToTargetPosition;
                    private Object L$0;
                    int label;

                    {
                        this.$result = otablePostTargetComments0;
                        this.$scrollToTargetPosition = z;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.reloadCommentsByTargetId.1.1(this.$result, this.$scrollToTargetPosition, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((b0)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(b0 b00, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.reloadCommentsByTargetId.1.1)this.create(b00, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        b0 b00 = (b0)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        b00.addAll(this.$result.getComments());
                        b00.setTotalCount(this.$result.getCommentsTotalCount());
                        if(this.$scrollToTargetPosition) {
                            Object object1 = null;
                            OtablePostTargetComments otablePostTargetComments0 = this.$result;
                            for(Object object2: b00) {
                                if(A.areEqual(((OtablePostComment)object2).getCommentId(), otablePostTargetComments0.getTargetComment().getCommentId())) {
                                    object1 = object2;
                                    break;
                                }
                            }
                            b00.setScrollToCommentIdAfterLoaded((((OtablePostComment)object1) == null ? -1L : ((OtablePostComment)object1).commentIdAsLong()));
                        }
                        b00.setHasPrev(this.$result.getHasPrev());
                        b00.setHasNext(this.$result.getHasNext());
                        return L.INSTANCE;
                    }
                };
                this.label = 1;
                return OtableCommentsViewModel.this.update(OtableCommentsViewModel.this.getCommentsListFlow(), otableCommentsViewModel$reloadCommentsByTargetId$1$10, this) == object1 ? object1 : L.INSTANCE;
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


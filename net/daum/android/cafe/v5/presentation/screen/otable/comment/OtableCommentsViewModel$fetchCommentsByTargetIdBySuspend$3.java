package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.domain.model.OtablePostTargetCommentsModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.model.OtablePostTargetComments;
import net.daum.android.cafe.v5.presentation.screen.otable.post.P0;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel$fetchCommentsByTargetIdBySuspend$3", f = "OtableCommentsViewModel.kt", i = {0, 0, 1, 1, 2, 2}, l = {377, 0x17F, 388}, m = "invokeSuspend", n = {"it", "result", "it", "result", "it", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/model/OtablePostTargetCommentsModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsViewModel.fetchCommentsByTargetIdBySuspend.3 extends SuspendLambda implements p {
    final boolean $needReadUpToHereView;
    final boolean $scrollToTargetPosition;
    Object L$0;
    Object L$1;
    int label;

    public OtableCommentsViewModel.fetchCommentsByTargetIdBySuspend.3(OtableCommentsViewModel otableCommentsViewModel0, boolean z, boolean z1, kotlin.coroutines.d d0) {
        OtableCommentsViewModel.this = otableCommentsViewModel0;
        this.$scrollToTargetPosition = z;
        this.$needReadUpToHereView = z1;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableCommentsViewModel.fetchCommentsByTargetIdBySuspend.3(OtableCommentsViewModel.this, this.$scrollToTargetPosition, this.$needReadUpToHereView, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((OtablePostTargetCommentsModel)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(OtablePostTargetCommentsModel otablePostTargetCommentsModel0, kotlin.coroutines.d d0) {
        return ((OtableCommentsViewModel.fetchCommentsByTargetIdBySuspend.3)this.create(otablePostTargetCommentsModel0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        OtablePostTargetComments otablePostTargetComments1;
        OtablePostTargetCommentsModel otablePostTargetCommentsModel0 = (OtablePostTargetCommentsModel)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                otablePostTargetComments1 = OtablePostTargetComments.Companion.from(otablePostTargetCommentsModel0, OtableCommentsViewModel.access$getCheckBlockedProfileUseCase$p(OtableCommentsViewModel.this));
                OtableCommentsViewModel.access$reloadCommentsByTargetId(OtableCommentsViewModel.this, otablePostTargetComments1, this.$scrollToTargetPosition);
                if(this.$needReadUpToHereView) {
                    b0 b00 = (b0)((i)OtableCommentsViewModel.this.getCommentsListFlow()).getValue();
                    this.L$0 = otablePostTargetCommentsModel0;
                    this.L$1 = otablePostTargetComments1;
                    this.label = 1;
                    if(OtableCommentsViewModel.access$calculateReadUpToHereCommentId(OtableCommentsViewModel.this, b00, this) == object1) {
                        return object1;
                    }
                }
                goto label_19;
            }
            case 1: {
                otablePostTargetComments1 = (OtablePostTargetComments)this.L$1;
                r.throwOnFailure(object0);
            label_19:
                if(!otablePostTargetComments1.getHasNext()) {
                    net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchCommentsByTargetIdBySuspend.3.1 otableCommentsViewModel$fetchCommentsByTargetIdBySuspend$3$10 = new p(null) {
                        private Object L$0;
                        int label;

                        {
                            OtableCommentsViewModel.this = otableCommentsViewModel0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchCommentsByTargetIdBySuspend.3.1(OtableCommentsViewModel.this, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((b0)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(b0 b00, kotlin.coroutines.d d0) {
                            return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchCommentsByTargetIdBySuspend.3.1)this.create(b00, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            b0 b00 = (b0)this.L$0;
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    this.L$0 = null;
                                    this.label = 1;
                                    return OtableCommentsViewModel.access$updateLatestReadCommentId(OtableCommentsViewModel.this, b00, this) == object1 ? object1 : L.INSTANCE;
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
                    };
                    this.L$0 = otablePostTargetCommentsModel0;
                    this.L$1 = null;
                    this.label = 2;
                    if(OtableCommentsViewModel.this.update(OtableCommentsViewModel.this.getCommentsListFlow(), otableCommentsViewModel$fetchCommentsByTargetIdBySuspend$3$10, this) == object1) {
                        return object1;
                    }
                }
                break;
            }
            case 2: {
                otablePostTargetComments1 = (OtablePostTargetComments)this.L$1;
                r.throwOnFailure(object0);
                break;
            }
            case 3: {
                OtablePostTargetComments otablePostTargetComments0 = (OtablePostTargetComments)this.L$1;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        P0 p00 = P0.Companion.from(otablePostTargetCommentsModel0.getPostOptions());
        this.L$0 = null;
        this.L$1 = null;
        this.label = 3;
        return OtableCommentsViewModel.this.emit(OtableCommentsViewModel.this.getPostOptionsFlow(), p00, this) == object1 ? object1 : L.INSTANCE;
    }
}


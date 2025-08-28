package net.daum.android.cafe.activity.comment;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.i;

public final class CommentsViewModel.1.1 implements i {
    public final CommentsViewModel b;

    public CommentsViewModel.1.1(CommentsViewModel commentsViewModel0) {
        super();
        this.b = commentsViewModel0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((Boolean)object0).booleanValue(), d0);
    }

    public final Object emit(boolean z, d d0) {
        net.daum.android.cafe.activity.comment.CommentsViewModel.1.1.emit.1 commentsViewModel$1$1$emit$10;
        if(d0 instanceof net.daum.android.cafe.activity.comment.CommentsViewModel.1.1.emit.1) {
            commentsViewModel$1$1$emit$10 = (net.daum.android.cafe.activity.comment.CommentsViewModel.1.1.emit.1)d0;
            int v = commentsViewModel$1$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                commentsViewModel$1$1$emit$10 = new ContinuationImpl(d0) {
                    boolean Z$0;
                    int label;
                    Object result;

                    {
                        CommentsViewModel.1.1.this = commentsViewModel$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CommentsViewModel.1.1.this.emit(false, this);
                    }
                };
            }
            else {
                commentsViewModel$1$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            commentsViewModel$1$1$emit$10 = new ContinuationImpl(d0) {
                boolean Z$0;
                int label;
                Object result;

                {
                    CommentsViewModel.1.1.this = commentsViewModel$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CommentsViewModel.1.1.this.emit(false, this);
                }
            };
        }
        Object object0 = commentsViewModel$1$1$emit$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(commentsViewModel$1$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                commentsViewModel$1$1$emit$10.Z$0 = z;
                commentsViewModel$1$1$emit$10.label = 1;
                if(this.b.emit(this.b.isNextLoadingStateWithDelay(), O7.a.boxBoolean(z), commentsViewModel$1$1$emit$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                z = commentsViewModel$1$1$emit$10.Z$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(z) {
            commentsViewModel$1$1$emit$10.Z$0 = true;
            commentsViewModel$1$1$emit$10.label = 2;
            return DelayKt.delay(500L, commentsViewModel$1$1$emit$10) == object1 ? object1 : L.INSTANCE;
        }
        return L.INSTANCE;
    }
}


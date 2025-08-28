package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;

public final class OtableCommentsViewModel.commentsErrorHandler.1 implements p {
    public final OtableCommentsViewModel b;

    public OtableCommentsViewModel.commentsErrorHandler.1(OtableCommentsViewModel otableCommentsViewModel0) {
        super();
        this.b = otableCommentsViewModel0;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Api)object0), ((d)object1));
    }

    public Object invoke(Api ocafeError$Api0, d d0) {
        net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.commentsErrorHandler.1.invoke.1 otableCommentsViewModel$commentsErrorHandler$1$invoke$10;
        if(d0 instanceof net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.commentsErrorHandler.1.invoke.1) {
            otableCommentsViewModel$commentsErrorHandler$1$invoke$10 = (net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.commentsErrorHandler.1.invoke.1)d0;
            int v = otableCommentsViewModel$commentsErrorHandler$1$invoke$10.label;
            if((v & 0x80000000) == 0) {
                otableCommentsViewModel$commentsErrorHandler$1$invoke$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        OtableCommentsViewModel.commentsErrorHandler.1.this = otableCommentsViewModel$commentsErrorHandler$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OtableCommentsViewModel.commentsErrorHandler.1.this.invoke(null, this);
                    }
                };
            }
            else {
                otableCommentsViewModel$commentsErrorHandler$1$invoke$10.label = v ^ 0x80000000;
            }
        }
        else {
            otableCommentsViewModel$commentsErrorHandler$1$invoke$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    OtableCommentsViewModel.commentsErrorHandler.1.this = otableCommentsViewModel$commentsErrorHandler$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OtableCommentsViewModel.commentsErrorHandler.1.this.invoke(null, this);
                }
            };
        }
        Object object0 = otableCommentsViewModel$commentsErrorHandler$1$invoke$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(otableCommentsViewModel$commentsErrorHandler$1$invoke$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                otableCommentsViewModel$commentsErrorHandler$1$invoke$10.L$0 = null;
                otableCommentsViewModel$commentsErrorHandler$1$invoke$10.label = 1;
                return this.b.emit(this.b.getOnErrorCommentsEvent(), L.INSTANCE, otableCommentsViewModel$commentsErrorHandler$1$invoke$10) == object1 ? object1 : O7.a.boxBoolean(true);
            }
            case 1: {
                Api ocafeError$Api1 = (Api)otableCommentsViewModel$commentsErrorHandler$1$invoke$10.L$0;
                r.throwOnFailure(object0);
                return O7.a.boxBoolean(true);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}


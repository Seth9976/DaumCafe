package net.daum.android.cafe.activity.popular.read;

import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.activity.comment.LastReadCommentId;

public interface ReadUnreadDelegate {
    static Object access$getPostLastCommentId$jd(ReadUnreadDelegate readUnreadDelegate0, Object object0, d d0) {
        return readUnreadDelegate0.super.getPostLastCommentId(object0, d0);
    }

    h contains(Object arg1);

    default Object getPostLastCommentId(Object object0, d d0) {
        return ReadUnreadDelegate.getPostLastCommentId$suspendImpl(this, object0, d0);
    }

    static Object getPostLastCommentId$suspendImpl(ReadUnreadDelegate readUnreadDelegate0, Object object0, d d0) {
        net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate.getPostLastCommentId.1 readUnreadDelegate$getPostLastCommentId$10;
        if(d0 instanceof net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate.getPostLastCommentId.1) {
            readUnreadDelegate$getPostLastCommentId$10 = (net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate.getPostLastCommentId.1)d0;
            int v = readUnreadDelegate$getPostLastCommentId$10.label;
            if((v & 0x80000000) == 0) {
                readUnreadDelegate$getPostLastCommentId$10 = new ContinuationImpl(readUnreadDelegate0, d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        ReadUnreadDelegate.this = readUnreadDelegate0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ReadUnreadDelegate.getPostLastCommentId$suspendImpl(ReadUnreadDelegate.this, null, this);
                    }
                };
            }
            else {
                readUnreadDelegate$getPostLastCommentId$10.label = v ^ 0x80000000;
            }
        }
        else {
            readUnreadDelegate$getPostLastCommentId$10 = new ContinuationImpl(readUnreadDelegate0, d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    ReadUnreadDelegate.this = readUnreadDelegate0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ReadUnreadDelegate.getPostLastCommentId$suspendImpl(ReadUnreadDelegate.this, null, this);
                }
            };
        }
        Object object1 = readUnreadDelegate$getPostLastCommentId$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(readUnreadDelegate$getPostLastCommentId$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                h h0 = readUnreadDelegate0.getPostLastCommentIdAsFlow(object0);
                readUnreadDelegate$getPostLastCommentId$10.L$0 = null;
                readUnreadDelegate$getPostLastCommentId$10.L$1 = null;
                readUnreadDelegate$getPostLastCommentId$10.label = 1;
                object1 = j.firstOrNull(h0, readUnreadDelegate$getPostLastCommentId$10);
                return object1 == object2 ? object2 : new LastReadCommentId(((String)object1), false, 2, null);
            }
            case 1: {
                ReadUnreadDelegate readUnreadDelegate1 = (ReadUnreadDelegate)readUnreadDelegate$getPostLastCommentId$10.L$0;
                r.throwOnFailure(object1);
                return new LastReadCommentId(((String)object1), false, 2, null);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    h getPostLastCommentIdAsFlow(Object arg1);

    Object insertReadPost(Object arg1, d arg2);

    Object insertReadPostAndComment(Object arg1, String arg2, d arg3);
}


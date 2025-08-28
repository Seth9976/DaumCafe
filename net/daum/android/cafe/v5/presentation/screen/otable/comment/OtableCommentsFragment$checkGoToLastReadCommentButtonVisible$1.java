package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import O7.d;
import O7.i;
import U7.p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.f1;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.M;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.comment.LastReadCommentId;
import net.daum.android.cafe.extension.SuspendLazy;
import net.daum.android.cafe.extension.SuspendLazyKt.suspendLazy.1;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment$checkGoToLastReadCommentButtonVisible$1", f = "OtableCommentsFragment.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {650, 662}, m = "invokeSuspend", n = {"lm", "lastItemPos", "firstItemPos", "isLastItemVisible", "lm", "lastReadCommentId", "lastItemPos", "firstItemPos", "isLastItemVisible", "firstCommentId", "firstVisibleParentCommentId"}, s = {"L$0", "I$0", "I$1", "I$2", "L$0", "L$1", "I$0", "I$1", "I$2", "J$0", "J$1"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsFragment.checkGoToLastReadCommentButtonVisible.1 extends SuspendLambda implements p {
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    int label;

    public OtableCommentsFragment.checkGoToLastReadCommentButtonVisible.1(OtableCommentsFragment otableCommentsFragment0, kotlin.coroutines.d d0) {
        OtableCommentsFragment.this = otableCommentsFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableCommentsFragment.checkGoToLastReadCommentButtonVisible.1(OtableCommentsFragment.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OtableCommentsFragment.checkGoToLastReadCommentButtonVisible.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        long v7;
        long v6;
        long v5;
        int v3;
        int v2;
        int v;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                f1 f10 = OtableCommentsFragment.access$getBinding(OtableCommentsFragment.this).rcvComments.getLayoutManager();
                A.checkNotNull(f10, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                v = ((LinearLayoutManager)f10).findLastCompletelyVisibleItemPosition();
                int v1 = ((LinearLayoutManager)f10).findFirstCompletelyVisibleItemPosition();
                v2 = v < OtableCommentsFragment.this.getAdapter().getItemCount() - 1 ? 0 : 1;
                if(v2 != 0 && !OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).isGoToLastReadCommentButtonGone()) {
                    SuspendLazy suspendLazy0 = OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).getInitLastReadCommentId();
                    this.L$0 = null;
                    this.I$0 = v;
                    this.I$1 = v1;
                    this.I$2 = v2;
                    this.label = 1;
                    Object object2 = ((SuspendLazyKt.suspendLazy.1)suspendLazy0).invoke(this);
                    if(object2 == object1) {
                        return object1;
                    }
                    v3 = v1;
                    object0 = object2;
                    goto label_29;
                }
                OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).changeGoToLastReadCommentButton(c.INSTANCE);
                return L.INSTANCE;
            }
            case 1: {
                v2 = this.I$2;
                v3 = this.I$1;
                v = this.I$0;
                LinearLayoutManager linearLayoutManager0 = (LinearLayoutManager)this.L$0;
                r.throwOnFailure(object0);
            label_29:
                if(!((LastReadCommentId)object0).existsLastReadData()) {
                    OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).changeGoToLastReadCommentButton(b.INSTANCE);
                }
                long v4 = 0L;
                if(OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).getReadUpToHereCommentId() == 0L) {
                    net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.r r0 = OtableCommentsFragment.this.getAdapter().getFirstItem();
                    if(r0 == null) {
                        v5 = 0L;
                    }
                    else {
                        OtablePostComment otablePostComment0 = r0.getComment();
                        if(otablePostComment0 == null) {
                            v5 = 0L;
                        }
                        else {
                            String s = otablePostComment0.getCommentId();
                            if(s == null) {
                                v5 = 0L;
                            }
                            else {
                                Long long0 = M.toLongOrNull(s);
                                v5 = long0 == null ? 0L : ((long)long0);
                            }
                        }
                    }
                    net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.r r1 = OtableCommentsFragment.this.getAdapter().getComment(v3);
                    if(r1 != null) {
                        OtablePostComment otablePostComment1 = r1.getComment();
                        if(otablePostComment1 != null) {
                            String s1 = otablePostComment1.getRootCommentId();
                            if(s1 != null) {
                                Long long1 = M.toLongOrNull(s1);
                                if(long1 != null) {
                                    v4 = (long)long1;
                                }
                            }
                        }
                    }
                    SuspendLazy suspendLazy1 = OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).getInitLastReadCommentId();
                    this.L$0 = null;
                    this.L$1 = i.nullOutSpilledVariable(((LastReadCommentId)object0));
                    this.I$0 = v;
                    this.I$1 = v3;
                    this.I$2 = v2;
                    this.J$0 = v5;
                    this.J$1 = v4;
                    this.label = 2;
                    object0 = ((SuspendLazyKt.suspendLazy.1)suspendLazy1).invoke(this);
                    if(object0 == object1) {
                        return object1;
                    }
                    v6 = v5;
                    v7 = v4;
                    break;
                }
                int v8 = OtableCommentsFragment.this.getAdapter().readUpToHerePosition();
                if(OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).getHasNext()) {
                    OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).changeGoToLastReadCommentButton(c.INSTANCE);
                    return L.INSTANCE;
                }
                if(v8 >= 0) {
                    OtableCommentsViewModel otableCommentsViewModel0 = OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this);
                    e e0 = v8 < v3 ? e.INSTANCE : c.INSTANCE;
                    otableCommentsViewModel0.changeGoToLastReadCommentButton(e0);
                    return L.INSTANCE;
                }
                if(OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).getReadUpToHereCommentId() > 0L) {
                    OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).changeGoToLastReadCommentButton(e.INSTANCE);
                    return L.INSTANCE;
                }
                OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).changeGoToLastReadCommentButton(c.INSTANCE);
                return L.INSTANCE;
            }
            case 2: {
                v7 = this.J$1;
                v6 = this.J$0;
                LastReadCommentId lastReadCommentId0 = (LastReadCommentId)this.L$1;
                LinearLayoutManager linearLayoutManager1 = (LinearLayoutManager)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((LastReadCommentId)object0).isValid()) {
            if(OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).getCanFetchPrev()) {
                OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).changeGoToLastReadCommentButton(e.INSTANCE);
                return L.INSTANCE;
            }
            OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).changeGoToLastReadCommentButton(c.INSTANCE);
            return L.INSTANCE;
        }
        if(v6 < v7) {
            OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).changeGoToLastReadCommentButton(f.INSTANCE);
            return L.INSTANCE;
        }
        OtableCommentsFragment.access$getViewModel(OtableCommentsFragment.this).changeGoToLastReadCommentButton(c.INSTANCE);
        return L.INSTANCE;
    }
}


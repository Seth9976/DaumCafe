package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import O7.d;
import U7.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.model.OtableCommentWriter;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.model.WriterSuspendStatus;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel$updateCommentWithProfileSuspendStatus$1", f = "OtableCommentsViewModel.kt", i = {0}, l = {0xA8}, m = "invokeSuspend", n = {"convList"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsViewModel.updateCommentWithProfileSuspendStatus.1 extends SuspendLambda implements p {
    final String $profileId;
    final WriterSuspendStatus $status;
    Object L$0;
    int label;

    public OtableCommentsViewModel.updateCommentWithProfileSuspendStatus.1(OtableCommentsViewModel otableCommentsViewModel0, String s, WriterSuspendStatus writerSuspendStatus0, kotlin.coroutines.d d0) {
        OtableCommentsViewModel.this = otableCommentsViewModel0;
        this.$profileId = s;
        this.$status = writerSuspendStatus0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableCommentsViewModel.updateCommentWithProfileSuspendStatus.1(OtableCommentsViewModel.this, this.$profileId, this.$status, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OtableCommentsViewModel.updateCommentWithProfileSuspendStatus.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                Iterable iterable0 = (Iterable)((i)OtableCommentsViewModel.this.getCommentsListFlow()).getValue();
                String s = this.$profileId;
                WriterSuspendStatus writerSuspendStatus0 = this.$status;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object2: iterable0) {
                    OtablePostComment otablePostComment0 = (OtablePostComment)object2;
                    if(A.areEqual(otablePostComment0.getWriter().getProfileId(), s)) {
                        otablePostComment0 = OtablePostComment.copy$default(otablePostComment0, null, null, OtableCommentWriter.copy$default(otablePostComment0.getWriter(), null, null, null, writerSuspendStatus0, 7, null), 0, null, null, null, null, null, null, false, null, false, false, false, null, false, null, null, 0x7FFFB, null);
                    }
                    arrayList0.add(otablePostComment0);
                }
                net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.updateCommentWithProfileSuspendStatus.1.1 otableCommentsViewModel$updateCommentWithProfileSuspendStatus$1$10 = new p(null) {
                    final List $convList;
                    private Object L$0;
                    int label;

                    {
                        this.$convList = list0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.updateCommentWithProfileSuspendStatus.1.1(this.$convList, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((b0)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(b0 b00, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.updateCommentWithProfileSuspendStatus.1.1)this.create(b00, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        b0 b00 = (b0)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        b00.clear();
                        b00.addAll(this.$convList);
                        return L.INSTANCE;
                    }
                };
                this.L$0 = null;
                this.label = 1;
                return OtableCommentsViewModel.this.update(OtableCommentsViewModel.this.getCommentsListFlow(), otableCommentsViewModel$updateCommentWithProfileSuspendStatus$1$10, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                List list0 = (List)this.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}


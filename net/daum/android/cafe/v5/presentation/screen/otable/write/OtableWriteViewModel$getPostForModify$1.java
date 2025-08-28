package net.daum.android.cafe.v5.presentation.screen.otable.write;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.domain.model.PostForModifyModel;
import net.daum.android.cafe.v5.presentation.model.PostForModify;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel$getPostForModify$1", f = "OtableWriteViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {106, 107}, m = "invokeSuspend", n = {"it", "$this$invokeSuspend_u24lambda_u240", "$i$a$-apply-OtableWriteViewModel$getPostForModify$1$1", "it", "$this$invokeSuspend_u24lambda_u240", "$i$a$-apply-OtableWriteViewModel$getPostForModify$1$1"}, s = {"L$0", "L$3", "I$0", "L$0", "L$3", "I$0"})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/model/PostForModifyModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteViewModel.getPostForModify.1 extends SuspendLambda implements p {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    public OtableWriteViewModel.getPostForModify.1(OtableWriteViewModel otableWriteViewModel0, kotlin.coroutines.d d0) {
        OtableWriteViewModel.this = otableWriteViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableWriteViewModel.getPostForModify.1(OtableWriteViewModel.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((PostForModifyModel)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(PostForModifyModel postForModifyModel0, kotlin.coroutines.d d0) {
        return ((OtableWriteViewModel.getPostForModify.1)this.create(postForModifyModel0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        PostForModify postForModify2;
        OtableWriteViewModel otableWriteViewModel2;
        int v;
        PostForModify postForModify1;
        OtableWriteViewModel otableWriteViewModel0;
        PostForModify postForModify0;
        PostForModifyModel postForModifyModel0 = (PostForModifyModel)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                postForModify0 = PostForModify.Companion.from(postForModifyModel0);
                otableWriteViewModel0 = OtableWriteViewModel.this;
                this.L$0 = null;
                this.L$1 = postForModify0;
                this.L$2 = otableWriteViewModel0;
                this.L$3 = postForModify0;
                this.I$0 = 0;
                this.label = 1;
                if(otableWriteViewModel0.emit(otableWriteViewModel0.getTitleFlow(), postForModify0.getTitle(), this) == object1) {
                    return object1;
                }
                postForModify1 = postForModify0;
                v = 0;
                goto label_24;
            }
            case 1: {
                v = this.I$0;
                postForModify1 = (PostForModify)this.L$3;
                OtableWriteViewModel otableWriteViewModel1 = (OtableWriteViewModel)this.L$2;
                postForModify0 = (PostForModify)this.L$1;
                r.throwOnFailure(object0);
                otableWriteViewModel0 = otableWriteViewModel1;
            label_24:
                this.L$0 = null;
                this.L$1 = postForModify0;
                this.L$2 = otableWriteViewModel0;
                this.L$3 = postForModify1;
                this.I$0 = v;
                this.label = 2;
                if(OtableWriteViewModel.access$setContentEvent(otableWriteViewModel0, postForModify1.getContent(), this) == object1) {
                    return object1;
                }
                otableWriteViewModel2 = otableWriteViewModel0;
                postForModify2 = postForModify1;
                break;
            }
            case 2: {
                postForModify2 = (PostForModify)this.L$3;
                otableWriteViewModel2 = (OtableWriteViewModel)this.L$2;
                PostForModify postForModify3 = (PostForModify)this.L$1;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        otableWriteViewModel2.setPostSetting(new PostSetting(postForModify2.getCopyAllowed(), postForModify2.getImageSizeConfig()));
        return L.INSTANCE;
    }
}


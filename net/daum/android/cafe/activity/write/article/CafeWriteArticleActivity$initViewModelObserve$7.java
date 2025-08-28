package net.daum.android.cafe.activity.write.article;

import Ib.z;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.activity.write.article.span.CafeSubjectBoldStyleSpan;

@d(c = "net.daum.android.cafe.activity.write.article.CafeWriteArticleActivity$initViewModelObserve$7", f = "CafeWriteArticleActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000B\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeWriteArticleActivity.initViewModelObserve.7 extends SuspendLambda implements p {
    boolean Z$0;
    int label;

    public CafeWriteArticleActivity.initViewModelObserve.7(CafeWriteArticleActivity cafeWriteArticleActivity0, kotlin.coroutines.d d0) {
        CafeWriteArticleActivity.this = cafeWriteArticleActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeWriteArticleActivity.initViewModelObserve.7(CafeWriteArticleActivity.this, d0);
        d1.Z$0 = ((Boolean)object0).booleanValue();
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(boolean z, kotlin.coroutines.d d0) {
        return ((CafeWriteArticleActivity.initViewModelObserve.7)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        boolean z = this.Z$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        z z1 = CafeWriteArticleActivity.access$getBinding$p(CafeWriteArticleActivity.this);
        z z2 = null;
        if(z1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            z1 = null;
        }
        z1.btnSubjectBold.setSelected(z);
        if(z) {
            vb.d d0 = vb.d.INSTANCE;
            z z3 = CafeWriteArticleActivity.access$getBinding$p(CafeWriteArticleActivity.this);
            if(z3 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z2 = z3;
            }
            A.checkNotNullExpressionValue(z2.subjectField, "subjectField");
            CafeSubjectBoldStyleSpan cafeSubjectBoldStyleSpan0 = new CafeSubjectBoldStyleSpan();
            d0.setStyleSpan(z2.subjectField, cafeSubjectBoldStyleSpan0);
            return L.INSTANCE;
        }
        vb.d d1 = vb.d.INSTANCE;
        z z4 = CafeWriteArticleActivity.access$getBinding$p(CafeWriteArticleActivity.this);
        if(z4 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            z2 = z4;
        }
        A.checkNotNullExpressionValue(z2.subjectField, "subjectField");
        CafeSubjectBoldStyleSpan cafeSubjectBoldStyleSpan1 = new CafeSubjectBoldStyleSpan();
        d1.removeStyleSpan(z2.subjectField, cafeSubjectBoldStyleSpan1);
        return L.INSTANCE;
    }
}


package net.daum.android.cafe.activity.write.article;

import Ib.z;
import O7.d;
import U7.p;
import android.text.Editable;
import com.kakao.keditor.plugin.attrs.text.ColorType;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.activity.write.article.span.CafeSubjectTextColorSpan;

@d(c = "net.daum.android.cafe.activity.write.article.CafeWriteArticleActivity$initViewModelObserve$8", f = "CafeWriteArticleActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/kakao/keditor/plugin/attrs/text/ColorType;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeWriteArticleActivity.initViewModelObserve.8 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public CafeWriteArticleActivity.initViewModelObserve.8(CafeWriteArticleActivity cafeWriteArticleActivity0, kotlin.coroutines.d d0) {
        CafeWriteArticleActivity.this = cafeWriteArticleActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeWriteArticleActivity.initViewModelObserve.8(CafeWriteArticleActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(ColorType colorType0, kotlin.coroutines.d d0) {
        return ((CafeWriteArticleActivity.initViewModelObserve.8)this.create(colorType0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((ColorType)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        ColorType colorType0 = (ColorType)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        CafeWriteArticleActivity.access$updateTitleColorAccessibility(CafeWriteArticleActivity.this);
        z z0 = null;
        if(colorType0 == ColorType.CLEAR) {
            z z1 = CafeWriteArticleActivity.access$getBinding$p(CafeWriteArticleActivity.this);
            if(z1 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                z1 = null;
            }
            z1.btnSubjectColor.setColor(0);
            z z2 = CafeWriteArticleActivity.access$getBinding$p(CafeWriteArticleActivity.this);
            if(z2 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                z2 = null;
            }
            Editable editable0 = z2.subjectField.getText();
            CafeSubjectTextColorSpan[] arr_cafeSubjectTextColorSpan = (CafeSubjectTextColorSpan[])editable0.getSpans(0, editable0.length(), CafeSubjectTextColorSpan.class);
            if(arr_cafeSubjectTextColorSpan != null) {
                CafeWriteArticleActivity cafeWriteArticleActivity0 = CafeWriteArticleActivity.this;
                for(int v = 0; v < arr_cafeSubjectTextColorSpan.length; ++v) {
                    CafeSubjectTextColorSpan cafeSubjectTextColorSpan0 = arr_cafeSubjectTextColorSpan[v];
                    vb.d d0 = vb.d.INSTANCE;
                    z z3 = CafeWriteArticleActivity.access$getBinding$p(cafeWriteArticleActivity0);
                    if(z3 == null) {
                        A.throwUninitializedPropertyAccessException("binding");
                        z3 = null;
                    }
                    A.checkNotNullExpressionValue(z3.subjectField, "subjectField");
                    A.checkNotNull(cafeSubjectTextColorSpan0);
                    d0.removeStyleSpan(z3.subjectField, cafeSubjectTextColorSpan0);
                }
                return L.INSTANCE;
            }
        }
        else {
            vb.d d1 = vb.d.INSTANCE;
            int v1 = d1.parseArticleTitleColor(CafeWriteArticleActivity.this, colorType0.getColorCode(), true);
            z z4 = CafeWriteArticleActivity.access$getBinding$p(CafeWriteArticleActivity.this);
            if(z4 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                z4 = null;
            }
            z4.btnSubjectColor.setColor(v1);
            z z5 = CafeWriteArticleActivity.access$getBinding$p(CafeWriteArticleActivity.this);
            if(z5 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z0 = z5;
            }
            A.checkNotNullExpressionValue(z0.subjectField, "subjectField");
            CafeSubjectTextColorSpan cafeSubjectTextColorSpan1 = new CafeSubjectTextColorSpan(v1);
            d1.setStyleSpan(z0.subjectField, cafeSubjectTextColorSpan1);
        }
        return L.INSTANCE;
    }
}


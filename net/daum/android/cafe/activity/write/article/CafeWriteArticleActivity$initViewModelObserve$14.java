package net.daum.android.cafe.activity.write.article;

import Ib.z;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.activity.write.article.data.Mode;

@d(c = "net.daum.android.cafe.activity.write.article.CafeWriteArticleActivity$initViewModelObserve$14", f = "CafeWriteArticleActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "mode", "Lnet/daum/android/cafe/activity/write/article/data/Mode;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeWriteArticleActivity.initViewModelObserve.14 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public CafeWriteArticleActivity.initViewModelObserve.14(CafeWriteArticleActivity cafeWriteArticleActivity0, kotlin.coroutines.d d0) {
        CafeWriteArticleActivity.this = cafeWriteArticleActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeWriteArticleActivity.initViewModelObserve.14(CafeWriteArticleActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Mode)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Mode mode0, kotlin.coroutines.d d0) {
        return ((CafeWriteArticleActivity.initViewModelObserve.14)this.create(mode0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Mode mode0 = (Mode)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(Mode.Companion.isNotEditable(mode0)) {
            z z0 = CafeWriteArticleActivity.access$getBinding$p(CafeWriteArticleActivity.this);
            z z1 = null;
            if(z0 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                z0 = null;
            }
            z0.keditorAreaTempSave.setVisibility(8);
            z z2 = CafeWriteArticleActivity.access$getBinding$p(CafeWriteArticleActivity.this);
            if(z2 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                z2 = null;
            }
            z2.subjectField.setKeyListener(null);
            CafeWriteArticleActivity.access$getKeditor(CafeWriteArticleActivity.this).setReadOnly();
            if(mode0 == Mode.UnEditable) {
                z z3 = CafeWriteArticleActivity.access$getBinding$p(CafeWriteArticleActivity.this);
                if(z3 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    z1 = z3;
                }
                z1.subjectField.setEnabled(false);
            }
            CafeWriteArticleActivity.access$setSubjectToolbarVisible(CafeWriteArticleActivity.this, true);
            return L.INSTANCE;
        }
        if(Mode.TitleEditable == mode0) {
            CafeWriteArticleActivity.access$getKeditor(CafeWriteArticleActivity.this).setReadOnly();
            CafeWriteArticleActivity.access$setSubjectToolbarVisible(CafeWriteArticleActivity.this, true);
        }
        return L.INSTANCE;
    }
}


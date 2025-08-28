package net.daum.android.cafe.activity.write.article;

import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.h;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.j;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.k;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.l;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.model.OcafeError;

public final class CafeWriteArticleViewModel.uploadItems.1.1 implements i {
    public final CafeWriteArticleViewModel b;
    public final c c;

    public CafeWriteArticleViewModel.uploadItems.1.1(CafeWriteArticleViewModel cafeWriteArticleViewModel0, c c0) {
        super();
        this.b = cafeWriteArticleViewModel0;
        this.c = c0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((l)object0), d0);
    }

    public final Object emit(l l0, d d0) {
        net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.uploadItems.1.1.emit.1 cafeWriteArticleViewModel$uploadItems$1$1$emit$10;
        if(d0 instanceof net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.uploadItems.1.1.emit.1) {
            cafeWriteArticleViewModel$uploadItems$1$1$emit$10 = (net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.uploadItems.1.1.emit.1)d0;
            int v = cafeWriteArticleViewModel$uploadItems$1$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                cafeWriteArticleViewModel$uploadItems$1$1$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        CafeWriteArticleViewModel.uploadItems.1.1.this = cafeWriteArticleViewModel$uploadItems$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CafeWriteArticleViewModel.uploadItems.1.1.this.emit(null, this);
                    }
                };
            }
            else {
                cafeWriteArticleViewModel$uploadItems$1$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            cafeWriteArticleViewModel$uploadItems$1$1$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    CafeWriteArticleViewModel.uploadItems.1.1.this = cafeWriteArticleViewModel$uploadItems$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CafeWriteArticleViewModel.uploadItems.1.1.this.emit(null, this);
                }
            };
        }
        Object object0 = cafeWriteArticleViewModel$uploadItems$1$1$emit$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        CafeWriteArticleViewModel cafeWriteArticleViewModel0 = this.b;
        switch(cafeWriteArticleViewModel$uploadItems$1$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(l0 instanceof net.daum.android.cafe.v5.domain.usecase.upload.keditor.i) {
                    f f0 = new f(((net.daum.android.cafe.v5.domain.usecase.upload.keditor.i)l0).getTotalCount(), ((net.daum.android.cafe.v5.domain.usecase.upload.keditor.i)l0).getUploadedCount(), ((net.daum.android.cafe.v5.domain.usecase.upload.keditor.i)l0).getProgress());
                    cafeWriteArticleViewModel$uploadItems$1$1$emit$10.L$0 = null;
                    cafeWriteArticleViewModel$uploadItems$1$1$emit$10.label = 1;
                    return cafeWriteArticleViewModel0.emit(cafeWriteArticleViewModel0.getPostProgressFlow(), f0, cafeWriteArticleViewModel$uploadItems$1$1$emit$10) == object1 ? object1 : L.INSTANCE;
                }
                if(l0 instanceof j) {
                    CafeWriteArticleViewModel.access$onSingleItemUploaded(cafeWriteArticleViewModel0, ((j)l0).getStatus(), ((j)l0).getOriginalFileName());
                    return L.INSTANCE;
                }
                if(A.areEqual(l0, k.INSTANCE)) {
                    e e0 = new e(this.c);
                    cafeWriteArticleViewModel$uploadItems$1$1$emit$10.L$0 = null;
                    cafeWriteArticleViewModel$uploadItems$1$1$emit$10.label = 2;
                    if(cafeWriteArticleViewModel0.emit(cafeWriteArticleViewModel0.getPostProgressFlow(), e0, cafeWriteArticleViewModel$uploadItems$1$1$emit$10) == object1) {
                        return object1;
                    }
                label_43:
                    N0 n00 = CafeWriteArticleViewModel.access$getUploadJob$p(cafeWriteArticleViewModel0);
                    if(n00 == null) {
                        return L.INSTANCE;
                    }
                    cafeWriteArticleViewModel$uploadItems$1$1$emit$10.L$0 = null;
                    cafeWriteArticleViewModel$uploadItems$1$1$emit$10.label = 3;
                    return Q0.cancelAndJoin(n00, cafeWriteArticleViewModel$uploadItems$1$1$emit$10) == object1 ? object1 : L.INSTANCE;
                }
                if(!(l0 instanceof h)) {
                    throw new NoWhenBranchMatchedException();
                }
                int v1 = ((h)l0).getMessageId();
                E e1 = new E(OcafeError.Companion.message(v1, new Object[0]), null, null, false, 0, 0, 62, null);
                cafeWriteArticleViewModel$uploadItems$1$1$emit$10.L$0 = null;
                cafeWriteArticleViewModel$uploadItems$1$1$emit$10.label = 4;
                if(cafeWriteArticleViewModel0.emit(cafeWriteArticleViewModel0.getShowAlertMessageEvent(), e1, cafeWriteArticleViewModel$uploadItems$1$1$emit$10) == object1) {
                    return object1;
                }
                cafeWriteArticleViewModel0.cancelProgress();
                return L.INSTANCE;
            }
            case 1: {
                l l2 = (l)cafeWriteArticleViewModel$uploadItems$1$1$emit$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            case 2: {
                l0 = (l)cafeWriteArticleViewModel$uploadItems$1$1$emit$10.L$0;
                r.throwOnFailure(object0);
                goto label_43;
            }
            case 3: {
                l l1 = (l)cafeWriteArticleViewModel$uploadItems$1$1$emit$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            case 4: {
                l l3 = (l)cafeWriteArticleViewModel$uploadItems$1$1$emit$10.L$0;
                r.throwOnFailure(object0);
                cafeWriteArticleViewModel0.cancelProgress();
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}


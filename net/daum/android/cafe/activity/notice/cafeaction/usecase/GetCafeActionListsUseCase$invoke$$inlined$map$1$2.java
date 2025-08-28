package net.daum.android.cafe.activity.notice.cafeaction.usecase;

import java.util.ArrayList;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.model.mynotice.NoticeCafeAction;
import net.daum.android.cafe.model.mynotice.NoticeCafeActions;
import net.daum.android.cafe.model.mynotice.NoticeNewComment;

public final class GetCafeActionListsUseCase.invoke..inlined.map.1.2 implements i {
    public final i b;

    public GetCafeActionListsUseCase.invoke..inlined.map.1.2(i i0) {
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        net.daum.android.cafe.activity.notice.cafeaction.usecase.GetCafeActionListsUseCase.invoke..inlined.map.1.2.1 getCafeActionListsUseCase$invoke$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.activity.notice.cafeaction.usecase.GetCafeActionListsUseCase.invoke..inlined.map.1.2.1) {
            getCafeActionListsUseCase$invoke$$inlined$map$1$2$10 = (net.daum.android.cafe.activity.notice.cafeaction.usecase.GetCafeActionListsUseCase.invoke..inlined.map.1.2.1)d0;
            int v = getCafeActionListsUseCase$invoke$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                getCafeActionListsUseCase$invoke$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        GetCafeActionListsUseCase.invoke..inlined.map.1.2.this = getCafeActionListsUseCase$invoke$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GetCafeActionListsUseCase.invoke..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                getCafeActionListsUseCase$invoke$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            getCafeActionListsUseCase$invoke$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    GetCafeActionListsUseCase.invoke..inlined.map.1.2.this = getCafeActionListsUseCase$invoke$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GetCafeActionListsUseCase.invoke..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = getCafeActionListsUseCase$invoke$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(getCafeActionListsUseCase$invoke$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Iterable iterable0 = ((NoticeCafeActions)object0).getList();
                ArrayList arrayList0 = new ArrayList();
                for(Object object3: iterable0) {
                    if(object3 instanceof NoticeCafeAction) {
                        arrayList0.add(object3);
                    }
                }
                Iterable iterable1 = ((NoticeCafeActions)object0).getList();
                ArrayList arrayList1 = new ArrayList();
                for(Object object4: iterable1) {
                    if(object4 instanceof NoticeNewComment) {
                        arrayList1.add(object4);
                    }
                }
                net.daum.android.cafe.activity.notice.cafeaction.usecase.a a0 = new net.daum.android.cafe.activity.notice.cafeaction.usecase.a(arrayList0, arrayList1);
                getCafeActionListsUseCase$invoke$$inlined$map$1$2$10.L$0 = null;
                getCafeActionListsUseCase$invoke$$inlined$map$1$2$10.L$1 = null;
                getCafeActionListsUseCase$invoke$$inlined$map$1$2$10.L$2 = null;
                getCafeActionListsUseCase$invoke$$inlined$map$1$2$10.L$3 = null;
                getCafeActionListsUseCase$invoke$$inlined$map$1$2$10.I$0 = 0;
                getCafeActionListsUseCase$invoke$$inlined$map$1$2$10.label = 1;
                return this.b.emit(a0, getCafeActionListsUseCase$invoke$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                i i0 = (i)getCafeActionListsUseCase$invoke$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.activity.notice.cafeaction.usecase.GetCafeActionListsUseCase.invoke..inlined.map.1.2.1 getCafeActionListsUseCase$invoke$$inlined$map$1$2$11 = (net.daum.android.cafe.activity.notice.cafeaction.usecase.GetCafeActionListsUseCase.invoke..inlined.map.1.2.1)getCafeActionListsUseCase$invoke$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}


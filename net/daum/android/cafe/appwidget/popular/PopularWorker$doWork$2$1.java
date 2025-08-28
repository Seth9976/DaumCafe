package net.daum.android.cafe.appwidget.popular;

import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.model.popular.PopularCard;
import net.daum.android.cafe.model.popular.PopularCardType;
import net.daum.android.cafe.model.popular.PopularPage;
import net.daum.android.cafe.model.popular.PopularPages;
import net.daum.android.cafe.util.setting.DataStoreManager;

public final class PopularWorker.doWork.2.1 implements i {
    public final PopularWorker b;

    public PopularWorker.doWork.2.1(PopularWorker popularWorker0) {
        super();
        this.b = popularWorker0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((PopularPages)object0), d0);
    }

    public final Object emit(PopularPages popularPages0, d d0) {
        net.daum.android.cafe.appwidget.popular.PopularWorker.doWork.2.1.emit.1 popularWorker$doWork$2$1$emit$10;
        if(d0 instanceof net.daum.android.cafe.appwidget.popular.PopularWorker.doWork.2.1.emit.1) {
            popularWorker$doWork$2$1$emit$10 = (net.daum.android.cafe.appwidget.popular.PopularWorker.doWork.2.1.emit.1)d0;
            int v = popularWorker$doWork$2$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                popularWorker$doWork$2$1$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        PopularWorker.doWork.2.1.this = popularWorker$doWork$2$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PopularWorker.doWork.2.1.this.emit(null, this);
                    }
                };
            }
            else {
                popularWorker$doWork$2$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            popularWorker$doWork$2$1$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    PopularWorker.doWork.2.1.this = popularWorker$doWork$2$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PopularWorker.doWork.2.1.this.emit(null, this);
                }
            };
        }
        Object object0 = popularWorker$doWork$2$1$emit$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(popularWorker$doWork$2$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                PopularPage popularPage2 = (PopularPage)popularPages0.getPages().get(0);
                PopularPage popularPage3 = new PopularPage(0, null, null, 7, null);
                popularPage3.setCategory(popularPage2.getCategory());
                ArrayList arrayList0 = new ArrayList();
                for(Object object2: popularPage2.getCards()) {
                    if(((PopularCard)object2).getCardType() == PopularCardType.TYPE_ARTICLE) {
                        arrayList0.add(object2);
                    }
                }
                popularPage3.addPageCards(s0.take(arrayList0, 10), 0);
                String s = new com.google.gson.d().toJson(popularPage3);
                A.checkNotNullExpressionValue(s, "toJson(...)");
                popularWorker$doWork$2$1$emit$10.L$0 = null;
                popularWorker$doWork$2$1$emit$10.L$1 = null;
                popularWorker$doWork$2$1$emit$10.L$2 = null;
                popularWorker$doWork$2$1$emit$10.label = 1;
                if(DataStoreManager.INSTANCE.put("WIDGET_POPULAR", s, popularWorker$doWork$2$1$emit$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                PopularPage popularPage4 = (PopularPage)popularWorker$doWork$2$1$emit$10.L$2;
                PopularPage popularPage5 = (PopularPage)popularWorker$doWork$2$1$emit$10.L$1;
                PopularPages popularPages2 = (PopularPages)popularWorker$doWork$2$1$emit$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                PopularPage popularPage0 = (PopularPage)popularWorker$doWork$2$1$emit$10.L$2;
                PopularPage popularPage1 = (PopularPage)popularWorker$doWork$2$1$emit$10.L$1;
                PopularPages popularPages1 = (PopularPages)popularWorker$doWork$2$1$emit$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        popularWorker$doWork$2$1$emit$10.L$0 = null;
        popularWorker$doWork$2$1$emit$10.L$1 = null;
        popularWorker$doWork$2$1$emit$10.L$2 = null;
        popularWorker$doWork$2$1$emit$10.label = 2;
        return PopularWorker.access$updateWidget(this.b, popularWorker$doWork$2$1$emit$10) == object1 ? object1 : L.INSTANCE;
    }
}


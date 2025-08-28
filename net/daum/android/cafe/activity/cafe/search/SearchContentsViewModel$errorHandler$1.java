package net.daum.android.cafe.activity.cafe.search;

import U7.p;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeError;

public final class SearchContentsViewModel.errorHandler.1 implements p {
    public final SearchContentsViewModel b;

    public SearchContentsViewModel.errorHandler.1(SearchContentsViewModel searchContentsViewModel0) {
        super();
        this.b = searchContentsViewModel0;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Api)object0), ((d)object1));
    }

    public Object invoke(Api ocafeError$Api0, d d0) {
        net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.errorHandler.1.invoke.1 searchContentsViewModel$errorHandler$1$invoke$10;
        if(d0 instanceof net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.errorHandler.1.invoke.1) {
            searchContentsViewModel$errorHandler$1$invoke$10 = (net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.errorHandler.1.invoke.1)d0;
            int v = searchContentsViewModel$errorHandler$1$invoke$10.label;
            if((v & 0x80000000) == 0) {
                searchContentsViewModel$errorHandler$1$invoke$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        SearchContentsViewModel.errorHandler.1.this = searchContentsViewModel$errorHandler$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SearchContentsViewModel.errorHandler.1.this.invoke(null, this);
                    }
                };
            }
            else {
                searchContentsViewModel$errorHandler$1$invoke$10.label = v ^ 0x80000000;
            }
        }
        else {
            searchContentsViewModel$errorHandler$1$invoke$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    SearchContentsViewModel.errorHandler.1.this = searchContentsViewModel$errorHandler$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SearchContentsViewModel.errorHandler.1.this.invoke(null, this);
                }
            };
        }
        Object object0 = searchContentsViewModel$errorHandler$1$invoke$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(searchContentsViewModel$errorHandler$1$invoke$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                E e0 = new E(OcafeError.Companion.message(Z0.SearchContent_toast_retry_board_info, new Object[0]), null, null, false, 0, 0, 62, null);
                searchContentsViewModel$errorHandler$1$invoke$10.L$0 = null;
                searchContentsViewModel$errorHandler$1$invoke$10.label = 1;
                return this.b.emit(this.b.getShowAlertMessageEvent(), e0, searchContentsViewModel$errorHandler$1$invoke$10) == object1 ? object1 : O7.a.boxBoolean(true);
            }
            case 1: {
                Api ocafeError$Api1 = (Api)searchContentsViewModel$errorHandler$1$invoke$10.L$0;
                r.throwOnFailure(object0);
                return O7.a.boxBoolean(true);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}


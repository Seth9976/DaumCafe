package net.daum.android.cafe.v5.domain.model;

import U7.l;
import U7.p;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001AN\u0010\u0000\u001A\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00030\u00012\"\u0010\u0004\u001A\u001E\b\u0001\u0012\u0004\u0012\u0002H\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0086@¢\u0006\u0002\u0010\b\u001AD\u0010\t\u001A\b\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00012\u001E\u0010\u0004\u001A\u001A\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00030\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\nH\u0086@¢\u0006\u0002\u0010\u000B\u001A5\u0010\f\u001A\u00020\r\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0001\u0082\u0002\u001C\n\f\b\u0000\u0012\u0002\u0018\u0000\u001A\u0004\u0010\u0000(\u0000\n\f\b\u0000\u0012\u0002\u0018\u0001\u001A\u0004\u0010\u0000(\u0001\u001A\u0018\u0010\u0010\u001A\u0004\u0018\u00010\u0011\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0001ò\u0001\u0014\n\b\u0012\u0004\u0012\u0002H\u00030\u000E\n\b\u0012\u0004\u0012\u0002H\u00030\u000F¨\u0006\u0012"}, d2 = {"copy", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "R", "T", "transform", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapIfLoading", "Lkotlin/Function1;", "(Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSuccess", "", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Success;", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Error;", "errorLayoutIfShowing", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "app_prodRelease"}, k = 2, mv = {2, 2, 0}, xi = 0x30)
public final class CafeAsyncStateKt {
    public static final Object copy(CafeAsyncState cafeAsyncState0, p p0, d d0) {
        net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt.copy.1 cafeAsyncStateKt$copy$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt.copy.1) {
            cafeAsyncStateKt$copy$10 = (net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt.copy.1)d0;
            int v = cafeAsyncStateKt$copy$10.label;
            if((v & 0x80000000) == 0) {
                cafeAsyncStateKt$copy$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CafeAsyncStateKt.copy(null, null, this);
                    }
                };
            }
            else {
                cafeAsyncStateKt$copy$10.label = v ^ 0x80000000;
            }
        }
        else {
            cafeAsyncStateKt$copy$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CafeAsyncStateKt.copy(null, null, this);
                }
            };
        }
        Object object0 = cafeAsyncStateKt$copy$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(cafeAsyncStateKt$copy$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Object object2 = Initial.INSTANCE;
                if(!A.areEqual(cafeAsyncState0, object2)) {
                    if(cafeAsyncState0 instanceof Loading) {
                        return new Loading(null);
                    }
                    if(cafeAsyncState0 instanceof Success) {
                        cafeAsyncStateKt$copy$10.L$0 = null;
                        cafeAsyncStateKt$copy$10.L$1 = null;
                        cafeAsyncStateKt$copy$10.label = 1;
                        object0 = p0.invoke(((Success)cafeAsyncState0).getData(), cafeAsyncStateKt$copy$10);
                        return object0 == object1 ? object1 : new Success(object0);
                    }
                    if(!(cafeAsyncState0 instanceof Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return new Error(((Error)cafeAsyncState0).getError(), null, ((Error)cafeAsyncState0).getConsumed());
                }
                return object2;
            }
            case 1: {
                p p1 = (p)cafeAsyncStateKt$copy$10.L$1;
                CafeAsyncState cafeAsyncState1 = (CafeAsyncState)cafeAsyncStateKt$copy$10.L$0;
                r.throwOnFailure(object0);
                return new Success(object0);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final ErrorLayoutType errorLayoutIfShowing(CafeAsyncState cafeAsyncState0) {
        A.checkNotNullParameter(cafeAsyncState0, "<this>");
        return !(cafeAsyncState0 instanceof Error) || !((Error)cafeAsyncState0).hasLayout() ? null : ((Error)cafeAsyncState0).getError().getErrorLayoutTypeCompat();
    }

    public static final boolean isSuccess(CafeAsyncState cafeAsyncState0) {
        A.checkNotNullParameter(cafeAsyncState0, "<this>");
        return cafeAsyncState0 instanceof Success;
    }

    public static final Object mapIfLoading(CafeAsyncState cafeAsyncState0, l l0, d d0) {
        net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt.mapIfLoading.1 cafeAsyncStateKt$mapIfLoading$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt.mapIfLoading.1) {
            cafeAsyncStateKt$mapIfLoading$10 = (net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt.mapIfLoading.1)d0;
            int v = cafeAsyncStateKt$mapIfLoading$10.label;
            if((v & 0x80000000) == 0) {
                cafeAsyncStateKt$mapIfLoading$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CafeAsyncStateKt.mapIfLoading(null, null, this);
                    }
                };
            }
            else {
                cafeAsyncStateKt$mapIfLoading$10.label = v ^ 0x80000000;
            }
        }
        else {
            cafeAsyncStateKt$mapIfLoading$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CafeAsyncStateKt.mapIfLoading(null, null, this);
                }
            };
        }
        Object object0 = cafeAsyncStateKt$mapIfLoading$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(cafeAsyncStateKt$mapIfLoading$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(cafeAsyncState0 instanceof Loading) {
                    cafeAsyncStateKt$mapIfLoading$10.L$0 = null;
                    cafeAsyncStateKt$mapIfLoading$10.L$1 = null;
                    cafeAsyncStateKt$mapIfLoading$10.label = 1;
                    object0 = l0.invoke(cafeAsyncStateKt$mapIfLoading$10);
                    return object0 == object1 ? object1 : new Loading(object0);
                }
                return cafeAsyncState0;
            }
            case 1: {
                l l1 = (l)cafeAsyncStateKt$mapIfLoading$10.L$1;
                CafeAsyncState cafeAsyncState1 = (CafeAsyncState)cafeAsyncStateKt$mapIfLoading$10.L$0;
                r.throwOnFailure(object0);
                return new Loading(object0);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}


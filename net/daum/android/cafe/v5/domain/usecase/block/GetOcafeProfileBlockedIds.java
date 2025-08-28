package net.daum.android.cafe.v5.domain.usecase.block;

import Dc.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.StringIdModel;

public final class GetOcafeProfileBlockedIds extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public GetOcafeProfileBlockedIds(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final Object invoke(d d0) {
        ArrayList arrayList0;
        net.daum.android.cafe.v5.domain.usecase.block.GetOcafeProfileBlockedIds.invoke.1 getOcafeProfileBlockedIds$invoke$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.usecase.block.GetOcafeProfileBlockedIds.invoke.1) {
            getOcafeProfileBlockedIds$invoke$10 = (net.daum.android.cafe.v5.domain.usecase.block.GetOcafeProfileBlockedIds.invoke.1)d0;
            int v = getOcafeProfileBlockedIds$invoke$10.label;
            if((v & 0x80000000) == 0) {
                getOcafeProfileBlockedIds$invoke$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    int label;
                    Object result;

                    {
                        GetOcafeProfileBlockedIds.this = getOcafeProfileBlockedIds0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GetOcafeProfileBlockedIds.this.invoke(this);
                    }
                };
            }
            else {
                getOcafeProfileBlockedIds$invoke$10.label = v ^ 0x80000000;
            }
        }
        else {
            getOcafeProfileBlockedIds$invoke$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                int label;
                Object result;

                {
                    GetOcafeProfileBlockedIds.this = getOcafeProfileBlockedIds0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GetOcafeProfileBlockedIds.this.invoke(this);
                }
            };
        }
        Object object0 = getOcafeProfileBlockedIds$invoke$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(getOcafeProfileBlockedIds$invoke$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    kotlinx.coroutines.flow.h h0 = ((OcafeRepositoryImpl)this.a).getOcafeProfileBlockedIds();
                    getOcafeProfileBlockedIds$invoke$10.L$0 = null;
                    getOcafeProfileBlockedIds$invoke$10.I$0 = 0;
                    getOcafeProfileBlockedIds$invoke$10.label = 1;
                    object0 = j.firstOrNull(h0, getOcafeProfileBlockedIds$invoke$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    goto label_23;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                GetOcafeProfileBlockedIds getOcafeProfileBlockedIds0 = (GetOcafeProfileBlockedIds)getOcafeProfileBlockedIds$invoke$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_23:
                    if(((List)object0) == null) {
                        return null;
                    }
                    arrayList0 = new ArrayList(i0.collectionSizeOrDefault(((List)object0), 10));
                    Iterator iterator0 = ((List)object0).iterator();
                    while(true) {
                        if(!iterator0.hasNext()) {
                            return Result.isFailure-impl(arrayList0) ? null : arrayList0;
                        }
                        Object object2 = iterator0.next();
                        arrayList0.add(((StringIdModel)object2).getId());
                    }
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Object object3 = Result.constructor-impl(r.createFailure(throwable0));
        return Result.isFailure-impl(object3) ? null : object3;
    }
}


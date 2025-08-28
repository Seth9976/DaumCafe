package net.daum.android.cafe.v5.data.repository;

import Dc.g;
import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.domain.model.request.OtableBlackRequestModel;

public final class OcafeDevNoneRepositoryImpl implements g {
    public static final int $stable;

    public OcafeDevNoneRepositoryImpl() {
        super();
    }

    @Override  // Dc.g
    public h cancelAgreeAccTerms() {
        return j.flow(new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.data.repository.OcafeDevNoneRepositoryImpl.cancelAgreeAccTerms.1(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.OcafeDevNoneRepositoryImpl.cancelAgreeAccTerms.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                throw new IllegalStateException("Only DevMode");
            }
        });
    }

    @Override  // Dc.g
    public h getBlackTableType(long v) {
        return j.flow(new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.data.repository.OcafeDevNoneRepositoryImpl.getBlackTableType.1(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.OcafeDevNoneRepositoryImpl.getBlackTableType.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                throw new IllegalStateException("Only DevMode");
            }
        });
    }

    @Override  // Dc.g
    public h hideUserProfile(String s) {
        A.checkNotNullParameter(s, "profileId");
        return j.flow(new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.data.repository.OcafeDevNoneRepositoryImpl.hideUserProfile.1(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.OcafeDevNoneRepositoryImpl.hideUserProfile.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                throw new IllegalStateException("Only DevMode");
            }
        });
    }

    @Override  // Dc.g
    public h restoreHideUserProfile(String s) {
        A.checkNotNullParameter(s, "profileId");
        return j.flow(new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.data.repository.OcafeDevNoneRepositoryImpl.restoreHideUserProfile.1(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.OcafeDevNoneRepositoryImpl.restoreHideUserProfile.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                throw new IllegalStateException("Only DevMode");
            }
        });
    }

    @Override  // Dc.g
    public h setBlackTableType(long v, OtableBlackRequestModel otableBlackRequestModel0) {
        A.checkNotNullParameter(otableBlackRequestModel0, "requestModel");
        return j.flow(new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.data.repository.OcafeDevNoneRepositoryImpl.setBlackTableType.1(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.OcafeDevNoneRepositoryImpl.setBlackTableType.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                throw new IllegalStateException("Only DevMode");
            }
        });
    }
}


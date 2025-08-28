package net.daum.android.cafe.v5.domain.feature;

import Mc.h;
import Mc.j;
import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.EmptyModel;
import net.daum.android.cafe.v5.domain.usecase.user.w;
import net.daum.android.cafe.v5.domain.usecase.user.x;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.model.WriterSuspendStatus;

public final class OtableProfileSuspendFeature extends a implements CafeFlow {
    public static final int $stable = 8;
    public final w b;
    public final x c;
    public final j d;
    public final m e;

    public OtableProfileSuspendFeature(w w0, x x0, j j0) {
        A.checkNotNullParameter(w0, "suspendProfileUseCase");
        A.checkNotNullParameter(x0, "unsuspendProfileUseCase");
        A.checkNotNullParameter(j0, "otableProfileUpdateEventBus");
        super();
        this.b = w0;
        this.c = x0;
        this.d = j0;
        this.e = m.Companion.create();
    }

    @Override  // net.daum.android.cafe.v5.domain.feature.a
    public Object getConnectedFlow() {
        return this.e;
    }

    public final Object suspendProfile(long v, String s, d d0) {
        Object object0 = CafeAsyncStateFlow.collectWithState$default(this, this.onSuccess(this.b.invoke(v, s), new p(s, null) {
            final String $profileId;
            int label;

            {
                OtableProfileSuspendFeature.this = otableProfileSuspendFeature0;
                this.$profileId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.domain.feature.OtableProfileSuspendFeature.suspendProfile.2(OtableProfileSuspendFeature.this, this.$profileId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((EmptyModel)object0), ((d)object1));
            }

            public final Object invoke(EmptyModel emptyModel0, d d0) {
                return ((net.daum.android.cafe.v5.domain.feature.OtableProfileSuspendFeature.suspendProfile.2)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.base.r r0 = OtableProfileSuspendFeature.this.a().getShowToastMessageIdEvent();
                        this.label = 1;
                        if(OtableProfileSuspendFeature.this.emit(r0, O7.a.boxInt(Z0.OtableDetailsFragment_toast_message_for_suspended_profile), this) == object1) {
                            return object1;
                        }
                        goto label_11;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                    label_11:
                        n n0 = new n(this.$profileId, WriterSuspendStatus.SUSPENDED);
                        this.label = 2;
                        if(OtableProfileSuspendFeature.this.emit(OtableProfileSuspendFeature.this.e.getResultEvent(), n0, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                h h0 = new h(this.$profileId, WriterSuspendStatus.SUSPENDED);
                this.label = 3;
                return OtableProfileSuspendFeature.this.d.produceEvent(h0, this) == object1 ? object1 : L.INSTANCE;
            }
        }), null, d0, 1, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object unsuspendProfile(long v, String s, d d0) {
        Object object0 = CafeAsyncStateFlow.collectWithState$default(this, this.onSuccess(this.c.invoke(v, s), new p(s, null) {
            final String $profileId;
            int label;

            {
                OtableProfileSuspendFeature.this = otableProfileSuspendFeature0;
                this.$profileId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.domain.feature.OtableProfileSuspendFeature.unsuspendProfile.2(OtableProfileSuspendFeature.this, this.$profileId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((EmptyModel)object0), ((d)object1));
            }

            public final Object invoke(EmptyModel emptyModel0, d d0) {
                return ((net.daum.android.cafe.v5.domain.feature.OtableProfileSuspendFeature.unsuspendProfile.2)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.base.r r0 = OtableProfileSuspendFeature.this.a().getShowToastMessageIdEvent();
                        this.label = 1;
                        if(OtableProfileSuspendFeature.this.emit(r0, O7.a.boxInt(Z0.OtableDetailsFragment_toast_message_for_unsuspended_profile), this) == object1) {
                            return object1;
                        }
                        goto label_11;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                    label_11:
                        n n0 = new n(this.$profileId, WriterSuspendStatus.NORMAL);
                        this.label = 2;
                        if(OtableProfileSuspendFeature.this.emit(OtableProfileSuspendFeature.this.e.getResultEvent(), n0, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                h h0 = new h(this.$profileId, WriterSuspendStatus.NORMAL);
                this.label = 3;
                return OtableProfileSuspendFeature.this.d.produceEvent(h0, this) == object1 ? object1 : L.INSTANCE;
            }
        }), null, d0, 1, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}


package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileDraft;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel$checkDraftValidity$1", f = "OcafeProfileCreateOrEditViewModel.kt", i = {0, 0, 0, 0, 1, 1}, l = {285, 0x108}, m = "invokeSuspend", n = {"result", "name", "$this$firstState$iv", "$i$f$firstState", "result", "name"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeProfileCreateOrEditViewModel.checkDraftValidity.1 extends SuspendLambda implements p {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    public OcafeProfileCreateOrEditViewModel.checkDraftValidity.1(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0, kotlin.coroutines.d d0) {
        OcafeProfileCreateOrEditViewModel.this = ocafeProfileCreateOrEditViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OcafeProfileCreateOrEditViewModel.checkDraftValidity.1(OcafeProfileCreateOrEditViewModel.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OcafeProfileCreateOrEditViewModel.checkDraftValidity.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        q q2;
        s s2;
        q q1;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        boolean z = false;
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                q1 = new q(null, false, 3, null);
                String s1 = ((OcafeProfileDraft)OcafeProfileCreateOrEditViewModel.this.invoke(OcafeProfileCreateOrEditViewModel.this.getProfileDraftFlow())).getName();
                if(s1.length() == 0) {
                    s2 = s.INSTANCE;
                    q2 = q1;
                }
                else {
                    OcafeProfile ocafeProfile0 = OcafeProfileCreateOrEditViewModel.access$getProfile$p(OcafeProfileCreateOrEditViewModel.this);
                    if(A.areEqual((ocafeProfile0 == null ? null : ocafeProfile0.getNickname()), s1)) {
                        q2 = q1;
                        s2 = t.INSTANCE;
                    }
                    else {
                        h h0 = OcafeProfileCreateOrEditViewModel.this.getCheckToDuplicateProfileNameUseCase().invoke(s1);
                        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.checkDraftValidity.1.invokeSuspend..inlined.firstState.1 ocafeProfileCreateOrEditViewModel$checkDraftValidity$1$invokeSuspend$$inlined$firstState$10 = new p() {
                            Object L$0;
                            int label;

                            {
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.checkDraftValidity.1.invokeSuspend..inlined.firstState.1(d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((CafeAsyncState)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(CafeAsyncState cafeAsyncState0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.checkDraftValidity.1.invokeSuspend..inlined.firstState.1)this.create(cafeAsyncState0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                return cafeAsyncState0 instanceof Success || cafeAsyncState0 instanceof Error ? O7.a.boxBoolean(true) : O7.a.boxBoolean(false);
                            }
                        };
                        this.L$0 = q1;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = q1;
                        this.I$0 = 0;
                        this.label = 1;
                        Object object2 = j.first(h0, ocafeProfileCreateOrEditViewModel$checkDraftValidity$1$invokeSuspend$$inlined$firstState$10, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        q2 = q1;
                        object0 = object2;
                        goto label_39;
                    }
                }
                break;
            }
            case 1: {
                q1 = (q)this.L$3;
                h h1 = (h)this.L$2;
                String s3 = (String)this.L$1;
                q2 = (q)this.L$0;
                r.throwOnFailure(object0);
            label_39:
                Boolean boolean0 = (Boolean)((CafeAsyncState)object0).getData();
                if(boolean0 != null) {
                    z = boolean0.booleanValue();
                }
                s2 = z ? net.daum.android.cafe.v5.presentation.screen.ocafe.profile.r.INSTANCE : t.INSTANCE;
                break;
            }
            case 2: {
                String s = (String)this.L$1;
                q q0 = (q)this.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        q1.setNicknameValidity(s2);
        q2.setCafeTermsAgreed(OcafeProfileCreateOrEditViewModel.access$getCafeTermsAgreed$p(OcafeProfileCreateOrEditViewModel.this));
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = null;
        this.label = 2;
        return OcafeProfileCreateOrEditViewModel.this.emit(OcafeProfileCreateOrEditViewModel.this.getDraftValidityEvent(), q2, this) == object1 ? object1 : L.INSTANCE;
    }
}


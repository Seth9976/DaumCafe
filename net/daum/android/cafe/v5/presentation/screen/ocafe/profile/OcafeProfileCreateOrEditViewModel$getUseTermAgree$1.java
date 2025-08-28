package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel$getUseTermAgree$1", f = "OcafeProfileCreateOrEditViewModel.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeProfileCreateOrEditViewModel.getUseTermAgree.1 extends SuspendLambda implements p {
    int label;

    public OcafeProfileCreateOrEditViewModel.getUseTermAgree.1(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0, kotlin.coroutines.d d0) {
        OcafeProfileCreateOrEditViewModel.this = ocafeProfileCreateOrEditViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OcafeProfileCreateOrEditViewModel.getUseTermAgree.1(OcafeProfileCreateOrEditViewModel.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OcafeProfileCreateOrEditViewModel.getUseTermAgree.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = OcafeProfileCreateOrEditViewModel.this.getGetUseTermAgreeUseCase().invoke();
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.getUseTermAgree.1.1 ocafeProfileCreateOrEditViewModel$getUseTermAgree$1$10 = new p(null) {
                    boolean Z$0;
                    int label;

                    {
                        OcafeProfileCreateOrEditViewModel.this = ocafeProfileCreateOrEditViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.getUseTermAgree.1.1(OcafeProfileCreateOrEditViewModel.this, d0);
                        d1.Z$0 = ((Boolean)object0).booleanValue();
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(boolean z, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel.getUseTermAgree.1.1)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        boolean z = this.Z$0;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.Z$0 = z;
                                this.label = 1;
                                if(OcafeProfileCreateOrEditViewModel.this.emit(OcafeProfileCreateOrEditViewModel.this.isCafeTermsVisibleEvent(), O7.a.boxBoolean(!z), this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        OcafeProfileCreateOrEditViewModel.access$setCafeTermsAgreed$p(OcafeProfileCreateOrEditViewModel.this, z);
                        return L.INSTANCE;
                    }
                };
                h h1 = OcafeProfileCreateOrEditViewModel.this.onSuccess(h0, ocafeProfileCreateOrEditViewModel$getUseTermAgree$1$10);
                this.label = 1;
                return CafeAsyncStateFlow.collectWithState$default(OcafeProfileCreateOrEditViewModel.this, h1, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}


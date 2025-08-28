package net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel;

import Kc.g;
import U7.p;
import androidx.lifecycle.r0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.text.Y;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.OtableNameHintModel;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OtableNameHint;
import net.daum.android.cafe.v5.presentation.model.OtableRecommendName;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u000212B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000E\u0010\'\u001A\u00020(2\u0006\u0010)\u001A\u00020\u0019J\u000E\u0010*\u001A\u00020(2\u0006\u0010+\u001A\u00020\u0019J\u0006\u0010,\u001A\u00020-J\b\u0010.\u001A\u00020-H\u0002J\u0010\u0010/\u001A\u00020-2\u0006\u00100\u001A\u00020\u001DH\u0002R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0017\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00150\u0010¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0017\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u001D0\u0018¢\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001BR\u0017\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020 0\u0010¢\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u0013R\u0010\u0010!\u001A\u0004\u0018\u00010\u0019X\u0082\u000E¢\u0006\u0002\n\u0000R\u0013\u0010\"\u001A\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0011\u0010%\u001A\u00020 ¢\u0006\b\n\u0000\u001A\u0004\b%\u0010&¨\u00063"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableEditNameViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "getOtableNameHintUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableNameHintUseCase;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableNameHintUseCase;)V", "getHandle", "()Landroidx/lifecycle/SavedStateHandle;", "getGetOtableNameHintUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/otable/GetOtableNameHintUseCase;", "suggestedItemsFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/v5/presentation/model/OtableNameHint;", "getSuggestedItemsFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "draftTableNameFlow", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableEditNameViewModel$StringWrapper;", "getDraftTableNameFlow", "finishEditNameEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "", "getFinishEditNameEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "nameDraftErrorTypeEvent", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableEditNameViewModel$NameDraftErrorType;", "getNameDraftErrorTypeEvent", "isAvailableDataFlow", "", "errorDuplicateName", "initName", "getInitName", "()Ljava/lang/String;", "isEditMode", "()Z", "requestSuggestNames", "Lkotlinx/coroutines/Job;", "keyword", "updateRecommendTableName", "name", "finishEditName", "", "checkDraftError", "setNameDraftErrorType", "errorType", "NameDraftErrorType", "StringWrapper", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeCreateOtableEditNameViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final boolean A;
    public final r0 r;
    public final g s;
    public final t t;
    public final t u;
    public final r v;
    public final r w;
    public final t x;
    public String y;
    public final String z;

    public OcafeCreateOtableEditNameViewModel(r0 r00, g g0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(g0, "getOtableNameHintUseCase");
        super(null, 1, null);
        this.r = r00;
        this.s = g0;
        OtableNameHint otableNameHint0 = OtableNameHint.Companion.empty();
        this.t = CafeFlow.Companion.stateFlow(otableNameHint0);
        o o0 = new o("");
        this.u = CafeFlow.Companion.stateFlow(o0);
        this.v = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.w = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.x = CafeFlow.Companion.stateFlow(Boolean.FALSE);
        String s = (String)r00.get("NAME");
        this.z = s;
        Boolean boolean0 = (Boolean)r00.get("IS_EDIT");
        this.A = boolean0 == null ? false : boolean0.booleanValue();
        if(s != null) {
            this.updateRecommendTableName(s);
        }
    }

    public static final void access$checkDraftError(OcafeCreateOtableEditNameViewModel ocafeCreateOtableEditNameViewModel0) {
        i i0 = (i)ocafeCreateOtableEditNameViewModel0.u;
        Character character0 = Y.lastOrNull(((o)i0.getValue()).getString());
        if(character0 != null && character0.charValue() == 0x20) {
            ocafeCreateOtableEditNameViewModel0.b(l.INSTANCE);
            return;
        }
        if(ocafeCreateOtableEditNameViewModel0.y != null && ocafeCreateOtableEditNameViewModel0.y.length() > 0) {
            String s = ocafeCreateOtableEditNameViewModel0.y;
            A.checkNotNull(s);
            ocafeCreateOtableEditNameViewModel0.b(new j(s));
            return;
        }
        if(((o)i0.getValue()).getString().length() == 0 || A.areEqual(((o)i0.getValue()).getString(), ocafeCreateOtableEditNameViewModel0.z)) {
            ocafeCreateOtableEditNameViewModel0.b(k.INSTANCE);
            return;
        }
        ocafeCreateOtableEditNameViewModel0.b(m.INSTANCE);
    }

    public final void b(n n0) {
        this.tryEmit(this.w, n0);
        boolean z = A.areEqual(n0, m.INSTANCE);
        t t0 = this.x;
        if(z) {
            this.tryEmit(t0, Boolean.TRUE);
            return;
        }
        this.tryEmit(t0, Boolean.FALSE);
    }

    public final void finishEditName() {
        String s = ((o)((i)this.u).getValue()).getString();
        if(s.length() > 0) {
            this.tryEmit(this.v, s);
        }
    }

    public final t getDraftTableNameFlow() {
        return this.u;
    }

    public final r getFinishEditNameEvent() {
        return this.v;
    }

    public final g getGetOtableNameHintUseCase() {
        return this.s;
    }

    public final r0 getHandle() {
        return this.r;
    }

    public final String getInitName() {
        return this.z;
    }

    public final r getNameDraftErrorTypeEvent() {
        return this.w;
    }

    public final t getSuggestedItemsFlow() {
        return this.t;
    }

    public final t isAvailableDataFlow() {
        return this.x;
    }

    public final boolean isEditMode() {
        return this.A;
    }

    public final N0 requestSuggestNames(String s) {
        A.checkNotNullParameter(s, "keyword");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $keyword;
            int label;

            {
                OcafeCreateOtableEditNameViewModel.this = ocafeCreateOtableEditNameViewModel0;
                this.$keyword = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableEditNameViewModel.requestSuggestNames.1(OcafeCreateOtableEditNameViewModel.this, this.$keyword, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableEditNameViewModel.requestSuggestNames.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        if(OcafeCreateOtableEditNameViewModel.this.emit(OcafeCreateOtableEditNameViewModel.this.isAvailableDataFlow(), O7.a.boxBoolean(false), this) == object1) {
                            return object1;
                        }
                        goto label_8;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                    label_8:
                        if(A.areEqual(this.$keyword, OcafeCreateOtableEditNameViewModel.this.y)) {
                            return L.INSTANCE;
                        }
                        ((o)((i)OcafeCreateOtableEditNameViewModel.this.getDraftTableNameFlow()).getValue()).setString(this.$keyword);
                        OcafeCreateOtableEditNameViewModel.this.y = null;
                        if(this.$keyword.length() > 0) {
                            h h0 = g.invoke$default(OcafeCreateOtableEditNameViewModel.this.getGetOtableNameHintUseCase(), this.$keyword, null, 2, null);
                            net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableEditNameViewModel.requestSuggestNames.1.1 ocafeCreateOtableEditNameViewModel$requestSuggestNames$1$10 = new p(null) {
                                Object L$0;
                                Object L$1;
                                int label;

                                {
                                    OcafeCreateOtableEditNameViewModel.this = ocafeCreateOtableEditNameViewModel0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableEditNameViewModel.requestSuggestNames.1.1(OcafeCreateOtableEditNameViewModel.this, d0);
                                    d1.L$0 = object0;
                                    return d1;
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((OtableNameHintModel)object0), ((d)object1));
                                }

                                public final Object invoke(OtableNameHintModel otableNameHintModel0, d d0) {
                                    return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableEditNameViewModel.requestSuggestNames.1.1)this.create(otableNameHintModel0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    OtableNameHint otableNameHint1;
                                    OtableNameHintModel otableNameHintModel0 = (OtableNameHintModel)this.L$0;
                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            kotlin.r.throwOnFailure(object0);
                                            OtableNameHint otableNameHint0 = OtableNameHint.Companion.from(otableNameHintModel0);
                                            this.L$0 = null;
                                            this.L$1 = otableNameHint0;
                                            this.label = 1;
                                            if(OcafeCreateOtableEditNameViewModel.this.emit(OcafeCreateOtableEditNameViewModel.this.getSuggestedItemsFlow(), otableNameHint0, this) == object1) {
                                                return object1;
                                            }
                                            otableNameHint1 = otableNameHint0;
                                            break;
                                        }
                                        case 1: {
                                            otableNameHint1 = (OtableNameHint)this.L$1;
                                            kotlin.r.throwOnFailure(object0);
                                            break;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                    OtableRecommendName otableRecommendName0 = (OtableRecommendName)s0.firstOrNull(otableNameHint1.getDuplicateTableList(OcafeCreateOtableEditNameViewModel.this.getInitName()));
                                    OcafeCreateOtableEditNameViewModel.this.y = otableRecommendName0 == null ? null : otableRecommendName0.getName();
                                    return L.INSTANCE;
                                }
                            };
                            h h1 = OcafeCreateOtableEditNameViewModel.this.onSuccess(h0, ocafeCreateOtableEditNameViewModel$requestSuggestNames$1$10);
                            this.label = 2;
                            if(CafeAsyncStateFlow.collectWithState$default(OcafeCreateOtableEditNameViewModel.this, h1, null, this, 1, null) == object1) {
                                return object1;
                            }
                        }
                        else {
                            OtableNameHint otableNameHint0 = OtableNameHint.Companion.empty();
                            this.label = 3;
                            if(OcafeCreateOtableEditNameViewModel.this.emit(OcafeCreateOtableEditNameViewModel.this.getSuggestedItemsFlow(), otableNameHint0, this) == object1) {
                                return object1;
                            }
                        }
                        OcafeCreateOtableEditNameViewModel.access$checkDraftError(OcafeCreateOtableEditNameViewModel.this);
                        return L.INSTANCE;
                    }
                    case 2: 
                    case 3: {
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                kotlin.r.throwOnFailure(object0);
                OcafeCreateOtableEditNameViewModel.access$checkDraftError(OcafeCreateOtableEditNameViewModel.this);
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 updateRecommendTableName(String s) {
        A.checkNotNullParameter(s, "name");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $name;
            int label;

            {
                OcafeCreateOtableEditNameViewModel.this = ocafeCreateOtableEditNameViewModel0;
                this.$name = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableEditNameViewModel.updateRecommendTableName.1(OcafeCreateOtableEditNameViewModel.this, this.$name, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableEditNameViewModel.updateRecommendTableName.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        o o0 = new o(this.$name);
                        this.label = 1;
                        if(OcafeCreateOtableEditNameViewModel.this.emit(OcafeCreateOtableEditNameViewModel.this.getDraftTableNameFlow(), o0, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                OcafeCreateOtableEditNameViewModel.access$checkDraftError(OcafeCreateOtableEditNameViewModel.this);
                return L.INSTANCE;
            }
        }, 1, null);
    }
}


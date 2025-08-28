package net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck;

import U7.a;
import U7.l;
import U7.p;
import com.kakao.keditor.plugin.itemspec.grammarcheck.GrammarCheckResponse;
import com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarChecker;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.OtableGrammarCheckResultModel;
import net.daum.android.cafe.v5.domain.model.request.OtableGrammarCheckRequestModel;
import net.daum.android.cafe.v5.domain.usecase.h;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005B\u0011\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ2\u0010\u000F\u001A\u00020\u00102\u0006\u0010\u0011\u001A\u00020\u00122\u0012\u0010\u0013\u001A\u000E\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u00142\f\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00100\u0017H\u0016J\u001E\u0010\u0018\u001A\u00020\u00102\u0006\u0010\u0019\u001A\u00020\u001A2\f\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u00100\u0017H\u0016R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001A\b\u0012\u0004\u0012\u00020\f0\u000B¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/grammarcheck/OtableGrammarCheckViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarChecker;", "grammarCheckUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/GrammarCheckUseCase;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/GrammarCheckUseCase;)V", "grammarCheckEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/grammarcheck/GrammarCheckEvent;", "getGrammarCheckEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "grammarCheckAsync", "", "checkString", "", "onGrammarErrorFound", "Lkotlin/Function1;", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/GrammarCheckResponse;", "onComplete", "Lkotlin/Function0;", "onGrammarCheckerClosed", "checkedAllGrammarErrors", "", "applyResultToView", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableGrammarCheckViewModel extends CafeStateViewModel implements GrammarChecker {
    public static final int $stable = 8;
    public final h r;
    public final r s;

    public OtableGrammarCheckViewModel(h h0) {
        A.checkNotNullParameter(h0, "grammarCheckUseCase");
        super(null, 1, null);
        this.r = h0;
        this.s = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public final r getGrammarCheckEvent() {
        return this.s;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarChecker
    public Integer getRequestCode() {
        return null;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarChecker
    public void grammarCheckAsync(String s, l l0, a a0) {
        A.checkNotNullParameter(s, "checkString");
        A.checkNotNullParameter(l0, "onGrammarErrorFound");
        A.checkNotNullParameter(a0, "onComplete");
        CafeStateViewModel.launch$default(this, null, new p(this, a0, l0, null) {
            final String $checkString;
            final a $onComplete;
            final l $onGrammarErrorFound;
            Object L$0;
            int label;

            {
                this.$checkString = s;
                OtableGrammarCheckViewModel.this = otableGrammarCheckViewModel0;
                this.$onComplete = a0;
                this.$onGrammarErrorFound = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.OtableGrammarCheckViewModel.grammarCheckAsync.1(this.$checkString, OtableGrammarCheckViewModel.this, this.$onComplete, this.$onGrammarErrorFound, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.OtableGrammarCheckViewModel.grammarCheckAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        String s = N.replace$default(this.$checkString, "&", " ", false, 4, null);
                        kotlinx.coroutines.flow.h h0 = OtableGrammarCheckViewModel.this.r.invoke(new OtableGrammarCheckRequestModel(s));
                        net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.OtableGrammarCheckViewModel.grammarCheckAsync.1.1 otableGrammarCheckViewModel$grammarCheckAsync$1$10 = new p(OtableGrammarCheckViewModel.this, this.$onGrammarErrorFound, null) {
                            final a $onComplete;
                            final l $onGrammarErrorFound;
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$onComplete = a0;
                                OtableGrammarCheckViewModel.this = otableGrammarCheckViewModel0;
                                this.$onGrammarErrorFound = l0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.OtableGrammarCheckViewModel.grammarCheckAsync.1.1(this.$onComplete, OtableGrammarCheckViewModel.this, this.$onGrammarErrorFound, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((OtableGrammarCheckResultModel)object0), ((d)object1));
                            }

                            public final Object invoke(OtableGrammarCheckResultModel otableGrammarCheckResultModel0, d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.OtableGrammarCheckViewModel.grammarCheckAsync.1.1)this.create(otableGrammarCheckResultModel0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                OtableGrammarCheckResultModel otableGrammarCheckResultModel0 = (OtableGrammarCheckResultModel)this.L$0;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        this.$onComplete.invoke();
                                        GrammarCheckResponse grammarCheckResponse0 = otableGrammarCheckResultModel0.toKeGrammarCheckResponse();
                                        if(grammarCheckResponse0.getSentences() != null && grammarCheckResponse0.getHasGrammarError()) {
                                            this.$onGrammarErrorFound.invoke(grammarCheckResponse0);
                                            return L.INSTANCE;
                                        }
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.label = 1;
                                        return OtableGrammarCheckViewModel.this.emit(OtableGrammarCheckViewModel.this.getGrammarCheckEvent(), GrammarCheckEvent.NoGrammarError, this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        GrammarCheckResponse grammarCheckResponse1 = (GrammarCheckResponse)this.L$1;
                                        kotlin.r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        kotlinx.coroutines.flow.h h1 = OtableGrammarCheckViewModel.this.onSuccess(h0, otableGrammarCheckViewModel$grammarCheckAsync$1$10);
                        net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.OtableGrammarCheckViewModel.grammarCheckAsync.1.2 otableGrammarCheckViewModel$grammarCheckAsync$1$20 = new p(OtableGrammarCheckViewModel.this, null) {
                            final a $onComplete;
                            int label;

                            {
                                this.$onComplete = a0;
                                OtableGrammarCheckViewModel.this = otableGrammarCheckViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.OtableGrammarCheckViewModel.grammarCheckAsync.1.2(this.$onComplete, OtableGrammarCheckViewModel.this, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((Api)object0), ((d)object1));
                            }

                            public final Object invoke(Api ocafeError$Api0, d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.OtableGrammarCheckViewModel.grammarCheckAsync.1.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        this.$onComplete.invoke();
                                        this.label = 1;
                                        return OtableGrammarCheckViewModel.this.emit(OtableGrammarCheckViewModel.this.getGrammarCheckEvent(), GrammarCheckEvent.GrammarCheckFail, this) == object1 ? object1 : O7.a.boxBoolean(true);
                                    }
                                    case 1: {
                                        kotlin.r.throwOnFailure(object0);
                                        return O7.a.boxBoolean(true);
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        kotlinx.coroutines.flow.h h2 = OtableGrammarCheckViewModel.this.onError(h1, otableGrammarCheckViewModel$grammarCheckAsync$1$20);
                        this.L$0 = null;
                        this.label = 1;
                        return CafeAsyncStateFlow.collectWithState$default(OtableGrammarCheckViewModel.this, h2, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        String s1 = (String)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarChecker
    public void onGrammarCheckerClosed(boolean z, a a0) {
        A.checkNotNullParameter(a0, "applyResultToView");
        if(z) {
            this.tryEmit(this.s, GrammarCheckEvent.RevisionDone);
        }
        a0.invoke();
    }
}


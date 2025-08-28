package net.daum.android.cafe.v5.presentation.screen.otable.write;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.GrammarCheckEvent;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteActivity$observeViewModel$8", f = "OtableWriteActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/grammarcheck/GrammarCheckEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteActivity.observeViewModel.8 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableWriteActivity.observeViewModel.8(OtableWriteActivity otableWriteActivity0, kotlin.coroutines.d d0) {
        OtableWriteActivity.this = otableWriteActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableWriteActivity.observeViewModel.8(OtableWriteActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((GrammarCheckEvent)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(GrammarCheckEvent grammarCheckEvent0, kotlin.coroutines.d d0) {
        return ((OtableWriteActivity.observeViewModel.8)this.create(grammarCheckEvent0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        GrammarCheckEvent grammarCheckEvent0 = (GrammarCheckEvent)this.L$0;
        if(this.label == 0) {
            r.throwOnFailure(object0);
            switch(q.$EnumSwitchMapping$0[grammarCheckEvent0.ordinal()]) {
                case 1: {
                    x0.showToast(OtableWriteActivity.this, Z0.WriteArticleActivity_info_no_grammar_error);
                    return L.INSTANCE;
                }
                case 2: {
                    x0.showToast(OtableWriteActivity.this, Z0.WriteArticleActivity_info_grammar_check_fail);
                    return L.INSTANCE;
                }
                case 3: {
                    x0.showToast(OtableWriteActivity.this, Z0.WriteArticleActivity_info_grammar_check_done);
                    return L.INSTANCE;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
    }
}


package net.daum.android.cafe.v5.presentation.screen.otable.write;

import Ib.r;
import O7.d;
import U7.p;
import com.kakao.keditor.KeditorView;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteActivity$observeViewModel$4", f = "OtableWriteActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000E\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteActivity.observeViewModel.4 extends SuspendLambda implements p {
    final r $binding;
    Object L$0;
    int label;

    public OtableWriteActivity.observeViewModel.4(r r0, kotlin.coroutines.d d0) {
        this.$binding = r0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableWriteActivity.observeViewModel.4(this.$binding, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((String)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(String s, kotlin.coroutines.d d0) {
        return ((OtableWriteActivity.observeViewModel.4)this.create(s, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        String s = (String)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        kotlin.r.throwOnFailure(object0);
        KeditorView.load$default(this.$binding.keditorView, s, null, 2, null);
        return L.INSTANCE;
    }
}


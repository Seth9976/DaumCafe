package net.daum.android.cafe.v5.presentation.screen.otable.post;

import Ib.F0;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.base.E;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment$observeViewModel$1", f = "OtablePostFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel$AlertMessageParam;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtablePostFragment.observeViewModel.1 extends SuspendLambda implements p {
    final F0 $binding;
    int label;

    public OtablePostFragment.observeViewModel.1(F0 f00, kotlin.coroutines.d d0) {
        this.$binding = f00;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtablePostFragment.observeViewModel.1(this.$binding, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((E)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(E e0, kotlin.coroutines.d d0) {
        return ((OtablePostFragment.observeViewModel.1)this.create(e0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        this.$binding.commentWriter.setSubmitProgress(false);
        return L.INSTANCE;
    }
}


package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select;

import Ib.t0;
import O7.d;
import U7.p;
import android.view.View;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect.Item;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.OcafeCertifiedProfileSelectFragment$observeViewModel$3", f = "OcafeCertifiedProfileSelectFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect$Item;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeCertifiedProfileSelectFragment.observeViewModel.3 extends SuspendLambda implements p {
    final t0 $binding;
    Object L$0;
    int label;

    public OcafeCertifiedProfileSelectFragment.observeViewModel.3(t0 t00, kotlin.coroutines.d d0) {
        this.$binding = t00;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OcafeCertifiedProfileSelectFragment.observeViewModel.3(this.$binding, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Item)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Item ocafeProfileSelect$Item0, kotlin.coroutines.d d0) {
        return ((OcafeCertifiedProfileSelectFragment.observeViewModel.3)this.create(ocafeProfileSelect$Item0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Item ocafeProfileSelect$Item0 = (Item)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        View view0 = this.$binding.navigationBar.findButtonByType(NavigationButtonType.OK);
        if(view0 != null) {
            view0.setEnabled(ocafeProfileSelect$Item0 != null);
        }
        return L.INSTANCE;
    }
}


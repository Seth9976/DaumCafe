package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select;

import Ib.t0;
import O7.d;
import U7.p;
import android.content.Context;
import android.widget.TextView;
import gd.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect.Item;
import u0.h;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.OcafeCertifiedProfileSelectFragment$observeViewModel$2", f = "OcafeCertifiedProfileSelectFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeCertifiedProfileSelectFragment.observeViewModel.2 extends SuspendLambda implements p {
    final j $adapter;
    final t0 $binding;
    Object L$0;
    int label;

    public OcafeCertifiedProfileSelectFragment.observeViewModel.2(t0 t00, j j0, kotlin.coroutines.d d0) {
        this.$binding = t00;
        this.$adapter = j0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OcafeCertifiedProfileSelectFragment.observeViewModel.2(this.$binding, this.$adapter, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((List)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(List list0, kotlin.coroutines.d d0) {
        return ((OcafeCertifiedProfileSelectFragment.observeViewModel.2)this.create(list0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        List list0 = (List)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        TextView textView0 = this.$binding.tvCertifiedProfileCount;
        Context context0 = textView0.getContext();
        int v = Z0.OcafeProfileSelectFragment_certified_profile_count;
        String s = x.toHexColor(h.getColor(this.$binding.tvCertifiedProfileCount.getContext(), Q0.type_red));
        ArrayList arrayList0 = new ArrayList();
        for(Object object1: list0) {
            if(object1 instanceof Item) {
                arrayList0.add(object1);
            }
        }
        textView0.setText(z.getTemplateMessage(context0, v, new String[]{s, String.valueOf(arrayList0.size()), "4"}));
        this.$adapter.submitList(list0);
        return L.INSTANCE;
    }
}


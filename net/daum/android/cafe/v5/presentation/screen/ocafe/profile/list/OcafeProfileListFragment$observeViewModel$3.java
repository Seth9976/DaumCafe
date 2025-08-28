package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list;

import Ib.z0;
import O7.d;
import U7.p;
import android.text.Spanned;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.util.z;
import u0.h;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.OcafeProfileListFragment$observeViewModel$3", f = "OcafeProfileListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeProfileListFragment.observeViewModel.3 extends SuspendLambda implements p {
    final ed.d $adapter;
    final z0 $binding;
    Object L$0;
    int label;

    public OcafeProfileListFragment.observeViewModel.3(z0 z00, ed.d d0, kotlin.coroutines.d d1) {
        this.$binding = z00;
        this.$adapter = d0;
        super(2, d1);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OcafeProfileListFragment.observeViewModel.3(this.$binding, this.$adapter, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((List)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(List list0, kotlin.coroutines.d d0) {
        return ((OcafeProfileListFragment.observeViewModel.3)this.create(list0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        List list0 = (List)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        Spanned spanned0 = z.getTemplateMessage(this.$binding.tvProfileCount.getContext(), Z0.OcafeProfileSelectFragment_certified_profile_count, new String[]{x.toHexColor(h.getColor(this.$binding.tvProfileCount.getContext(), Q0.type_red)), String.valueOf(list0.size()), "4"});
        this.$binding.tvProfileCount.setText(spanned0);
        this.$adapter.submitList(list0);
        return L.INSTANCE;
    }
}


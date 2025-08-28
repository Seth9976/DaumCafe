package net.daum.android.cafe.v5.presentation.screen.otable.details.modify;

import Ib.E0;
import O7.a;
import O7.d;
import Qb.m;
import Qb.z;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.v5.presentation.model.OtableModify;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyFragment$observeViewModel$1", f = "OtableModifyFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/OtableModify;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableModifyFragment.observeViewModel.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableModifyFragment.observeViewModel.1(OtableModifyFragment otableModifyFragment0, kotlin.coroutines.d d0) {
        OtableModifyFragment.this = otableModifyFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableModifyFragment.observeViewModel.1(OtableModifyFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((OtableModify)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(OtableModify otableModify0, kotlin.coroutines.d d0) {
        return ((OtableModifyFragment.observeViewModel.1)this.create(otableModify0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        OtableModify otableModify0 = (OtableModify)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        E0 e00 = OtableModifyFragment.access$getBinding(OtableModifyFragment.this);
        A.checkNotNullExpressionValue(e00.ivOtableIcon, "ivOtableIcon");
        String s = otableModify0.toImage().getMedium();
        z z0 = z.Companion.getBorderCircle().placeholder(a.boxInt(S0.img_placeholder_table_oval_75_75));
        m.loadImage$default(e00.ivOtableIcon, s, z0, null, null, null, 28, null);
        OtableModifyFragment.access$renderTableName(OtableModifyFragment.this, otableModify0.getTableName());
        return L.INSTANCE;
    }
}


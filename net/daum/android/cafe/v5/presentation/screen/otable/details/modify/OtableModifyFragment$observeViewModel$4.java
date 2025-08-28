package net.daum.android.cafe.v5.presentation.screen.otable.details.modify;

import O7.d;
import U7.p;
import android.view.View;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyFragment$observeViewModel$4", f = "OtableModifyFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000B\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "isEditable", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableModifyFragment.observeViewModel.4 extends SuspendLambda implements p {
    boolean Z$0;
    int label;

    public OtableModifyFragment.observeViewModel.4(OtableModifyFragment otableModifyFragment0, kotlin.coroutines.d d0) {
        OtableModifyFragment.this = otableModifyFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableModifyFragment.observeViewModel.4(OtableModifyFragment.this, d0);
        d1.Z$0 = ((Boolean)object0).booleanValue();
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(boolean z, kotlin.coroutines.d d0) {
        return ((OtableModifyFragment.observeViewModel.4)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        boolean z = this.Z$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        OtableModifyFragment.this.u.setEnabled(z);
        View view0 = OtableModifyFragment.access$getBinding(OtableModifyFragment.this).navigationBar.findButtonByType(NavigationButtonType.OK);
        if(view0 != null) {
            view0.setEnabled(z);
        }
        return L.INSTANCE;
    }
}


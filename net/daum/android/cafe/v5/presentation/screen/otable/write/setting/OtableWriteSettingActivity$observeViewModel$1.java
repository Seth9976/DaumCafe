package net.daum.android.cafe.v5.presentation.screen.otable.write.setting;

import Ib.s;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.Z0;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.setting.OtableWriteSettingActivity$observeViewModel$1", f = "OtableWriteSettingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000B\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteSettingActivity.observeViewModel.1 extends SuspendLambda implements p {
    final s $binding;
    int label;

    public OtableWriteSettingActivity.observeViewModel.1(s s0, kotlin.coroutines.d d0) {
        this.$binding = s0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableWriteSettingActivity.observeViewModel.1(this.$binding, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(boolean z, kotlin.coroutines.d d0) {
        return ((OtableWriteSettingActivity.observeViewModel.1)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        this.$binding.wscbivAllowCopy.setContentDescription(Z0.setting_item_allow_copy_content_description);
        return L.INSTANCE;
    }
}


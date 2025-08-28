package net.daum.android.cafe.v5.presentation.screen.otable.details.modify;

import O7.a;
import O7.d;
import U7.p;
import android.os.Bundle;
import androidx.core.os.f;
import androidx.fragment.app.Y;
import androidx.navigation.fragment.g;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlin.t;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.presentation.model.OtableModify;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyFragment$observeViewModel$5", f = "OtableModifyFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/OtableModify;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableModifyFragment.observeViewModel.5 extends SuspendLambda implements p {
    int label;

    public OtableModifyFragment.observeViewModel.5(OtableModifyFragment otableModifyFragment0, kotlin.coroutines.d d0) {
        OtableModifyFragment.this = otableModifyFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableModifyFragment.observeViewModel.5(OtableModifyFragment.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((OtableModify)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(OtableModify otableModify0, kotlin.coroutines.d d0) {
        return ((OtableModifyFragment.observeViewModel.5)this.create(otableModify0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        Bundle bundle0 = f.bundleOf(new Pair[]{t.to("IS_MODIFIED", a.boxBoolean(true))});
        Y.setFragmentResult(OtableModifyFragment.this, "OTABLE_MODIFY_REQUEST_KEY", bundle0);
        x0.showToast(OtableModifyFragment.this.getContext(), "수정되었습니다.");
        g.findNavController(OtableModifyFragment.this).popBackStack();
        return L.INSTANCE;
    }
}


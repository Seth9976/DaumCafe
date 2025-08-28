package net.daum.android.cafe.v5.presentation.screen.otable.shot;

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
import net.daum.android.cafe.v5.presentation.model.Shots;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotFragment$observeViewModel$2", f = "OtableAddShotFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/Shots;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableAddShotFragment.observeViewModel.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableAddShotFragment.observeViewModel.2(OtableAddShotFragment otableAddShotFragment0, kotlin.coroutines.d d0) {
        OtableAddShotFragment.this = otableAddShotFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableAddShotFragment.observeViewModel.2(OtableAddShotFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Shots)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Shots shots0, kotlin.coroutines.d d0) {
        return ((OtableAddShotFragment.observeViewModel.2)this.create(shots0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Shots shots0 = (Shots)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        Bundle bundle0 = f.bundleOf(new Pair[]{t.to("SHOTS", shots0)});
        Y.setFragmentResult(OtableAddShotFragment.this, "ADD_SHOT_COMPLETED", bundle0);
        g.findNavController(OtableAddShotFragment.this).navigateUp();
        return L.INSTANCE;
    }
}


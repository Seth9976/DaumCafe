package net.daum.android.cafe.v5.presentation.screen.otable.post;

import O7.a;
import O7.d;
import U7.p;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.os.f;
import androidx.fragment.app.O;
import androidx.fragment.app.Y;
import androidx.navigation.fragment.g;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlin.t;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import qd.c;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment$observeViewModel$7", f = "OtablePostFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/event/OtablePostDeletedEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtablePostFragment.observeViewModel.7 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtablePostFragment.observeViewModel.7(OtablePostFragment otablePostFragment0, kotlin.coroutines.d d0) {
        OtablePostFragment.this = otablePostFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtablePostFragment.observeViewModel.7(OtablePostFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(c c0, kotlin.coroutines.d d0) {
        return ((OtablePostFragment.observeViewModel.7)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        c c0 = (c)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        Bundle bundle0 = f.bundleOf(new Pair[]{t.to("IS_DELETED", a.boxBoolean(true))});
        Y.setFragmentResult(OtablePostFragment.this, "OTABLE_POST_REQUEST_KEY", bundle0);
        if(!g.findNavController(OtablePostFragment.this).navigateUp()) {
            O o0 = OtablePostFragment.this.getActivity();
            OtableActivity otableActivity0 = o0 instanceof OtableActivity ? ((OtableActivity)o0) : null;
            if(otableActivity0 != null) {
                otableActivity0.setResultWithIntent(new T(c0, 0));
            }
            OtablePostFragment.access$finish(OtablePostFragment.this);
        }
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$0(c c0, Intent intent0) {
        intent0.putExtra("DELTED_POST_ID", c0.getPostId());
        return L.INSTANCE;
    }
}


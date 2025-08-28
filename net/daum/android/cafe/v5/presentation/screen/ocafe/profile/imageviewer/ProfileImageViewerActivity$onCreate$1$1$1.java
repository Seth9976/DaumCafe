package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer;

import O7.d;
import U7.p;
import android.view.Window;
import androidx.compose.runtime.D0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.Q0;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.ProfileImageViewerActivity$onCreate$1$1$1", f = "ProfileImageViewerActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class ProfileImageViewerActivity.onCreate.1.1.1 extends SuspendLambda implements p {
    final D0 $showStatusBar$delegate;
    int label;

    public ProfileImageViewerActivity.onCreate.1.1.1(ProfileImageViewerActivity profileImageViewerActivity0, D0 d00, kotlin.coroutines.d d0) {
        ProfileImageViewerActivity.this = profileImageViewerActivity0;
        this.$showStatusBar$delegate = d00;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new ProfileImageViewerActivity.onCreate.1.1.1(ProfileImageViewerActivity.this, this.$showStatusBar$delegate, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((ProfileImageViewerActivity.onCreate.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        Window window0 = ProfileImageViewerActivity.this.getWindow();
        int v = ProfileImageViewerActivity.access$onCreate$lambda$12$lambda$1(this.$showStatusBar$delegate) ? Q0.dim_80 : Q0.transparent;
        window0.setStatusBarColor(ProfileImageViewerActivity.this.getColor(v));
        return L.INSTANCE;
    }
}


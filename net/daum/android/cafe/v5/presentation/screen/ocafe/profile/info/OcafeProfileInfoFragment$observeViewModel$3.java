package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info;

import Ib.y0;
import O7.d;
import U7.p;
import android.content.Context;
import androidx.navigation.NavController;
import androidx.navigation.fragment.g;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileInfo;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.ProfileImageViewerActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.o;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileInfoFragment$observeViewModel$3", f = "OcafeProfileInfoFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileInfo;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeProfileInfoFragment.observeViewModel.3 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OcafeProfileInfoFragment.observeViewModel.3(OcafeProfileInfoFragment ocafeProfileInfoFragment0, kotlin.coroutines.d d0) {
        OcafeProfileInfoFragment.this = ocafeProfileInfoFragment0;
        super(2, d0);
    }

    public static L b(OcafeProfileInfo ocafeProfileInfo0, OcafeProfileInfoFragment ocafeProfileInfoFragment0) {
        return OcafeProfileInfoFragment.observeViewModel.3.invokeSuspend$lambda$0(ocafeProfileInfoFragment0, ocafeProfileInfo0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OcafeProfileInfoFragment.observeViewModel.3(OcafeProfileInfoFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((OcafeProfileInfo)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(OcafeProfileInfo ocafeProfileInfo0, kotlin.coroutines.d d0) {
        return ((OcafeProfileInfoFragment.observeViewModel.3)this.create(ocafeProfileInfo0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        OcafeProfileInfo ocafeProfileInfo0 = (OcafeProfileInfo)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(ocafeProfileInfo0 == null) {
            return L.INSTANCE;
        }
        OcafeProfileInfoFragment.access$onLoadProfileInfo(OcafeProfileInfoFragment.this, ocafeProfileInfo0);
        y0 y00 = OcafeProfileInfoFragment.access$getBinding(OcafeProfileInfoFragment.this);
        A.checkNotNullExpressionValue(y00.flBtnEdit, "flBtnEdit");
        k k0 = new k(OcafeProfileInfoFragment.this, ocafeProfileInfo0);
        ViewKt.onClick$default(y00.flBtnEdit, 0L, 0, false, false, false, k0, 0x1F, null);
        y0 y01 = OcafeProfileInfoFragment.access$getBinding(OcafeProfileInfoFragment.this);
        A.checkNotNullExpressionValue(y01.sivProfileIcon, "sivProfileIcon");
        k k1 = new k(ocafeProfileInfo0, OcafeProfileInfoFragment.this);
        ViewKt.onClick$default(y01.sivProfileIcon, 0L, 0, false, false, false, k1, 0x1F, null);
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$0(OcafeProfileInfoFragment ocafeProfileInfoFragment0, OcafeProfileInfo ocafeProfileInfo0) {
        NavController navController0 = g.findNavController(ocafeProfileInfoFragment0);
        OcafeProfileCreateOrEditFragment.Companion.navigateToProfileEdit(navController0, ocafeProfileInfo0);
        CafeBaseFragment.clickCode$default(ocafeProfileInfoFragment0, Layer.member_edit_btn_2, null, null, null, 14, null);
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$1(OcafeProfileInfo ocafeProfileInfo0, OcafeProfileInfoFragment ocafeProfileInfoFragment0) {
        o o0 = ProfileImageViewerActivity.Companion;
        if(o.notDefaultImage$default(o0, ocafeProfileInfo0.getImage().getOrigin(), false, 2, null)) {
            Context context0 = ocafeProfileInfoFragment0.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            ocafeProfileInfoFragment0.startActivity(o0.newIntent(context0, ocafeProfileInfo0.getImage()));
        }
        return L.INSTANCE;
    }
}


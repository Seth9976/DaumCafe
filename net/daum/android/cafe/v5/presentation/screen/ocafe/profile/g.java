package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import U7.a;
import android.content.Context;
import android.view.View;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.photo.G;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel.UserProfile;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import xd.m;

public final class g implements a {
    public final int b;
    public final OcafeProfileCreateOrEditFragment c;

    public g(OcafeProfileCreateOrEditFragment ocafeProfileCreateOrEditFragment0, int v) {
        this.b = v;
        this.c = ocafeProfileCreateOrEditFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        OcafeProfileCreateOrEditFragment ocafeProfileCreateOrEditFragment0 = this.c;
        switch(this.b) {
            case 0: {
                String[] arr_s = this.c.getResources().getStringArray(P0.ocafe_select_profile_image);
                A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
                Context context0 = this.c.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                new m(context0, 0, 2, null).setTitle(Z0.OcafeCreateOtableActivity_guide_for_changing_profile_alert_title).setCustomTitleSize(13).setItems(arr_s, new i(this.c, 0)).show();
                CafeBaseFragment.clickCode$default(this.c, Layer.camera_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 1: {
                ocafeProfileCreateOrEditFragment0.getClass();
                Context context1 = ocafeProfileCreateOrEditFragment0.requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext(...)");
                WebBrowserActivity.Companion.intent(context1).url("https://m.cafe.daum.net/_agreement").start();
                return L.INSTANCE;
            }
            case 2: {
                return ((net.daum.android.cafe.g)ocafeProfileCreateOrEditFragment0.getPickPhotoProcessorFactory()).create(new G(UserProfile.INSTANCE, ocafeProfileCreateOrEditFragment0));
            }
            default: {
                View view0 = ocafeProfileCreateOrEditFragment0.m().navigationBar.findButtonByType(NavigationButtonType.OK);
                if(view0 != null) {
                    view0.setEnabled(false);
                }
                return L.INSTANCE;
            }
        }
    }
}


package net.daum.android.cafe.v5.presentation.screen.otable.details.modify;

import U7.a;
import android.content.Context;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.photo.G;
import net.daum.android.cafe.g;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel.TableProfile;
import xd.m;

public final class c implements a {
    public final int b;
    public final OtableModifyFragment c;

    public c(OtableModifyFragment otableModifyFragment0, int v) {
        this.b = v;
        this.c = otableModifyFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        OtableModifyFragment otableModifyFragment0 = this.c;
        switch(this.b) {
            case 0: {
                return ((g)otableModifyFragment0.getPickPhotoProcessorFactory()).create(new G(TableProfile.INSTANCE, otableModifyFragment0));
            }
            case 1: {
                otableModifyFragment0.n().requestEditName();
                return L.INSTANCE;
            }
            default: {
                String[] arr_s = otableModifyFragment0.getResources().getStringArray(P0.ocafe_select_profile_image);
                A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
                Context context0 = otableModifyFragment0.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                new m(context0, 0, 2, null).setTitle(Z0.OcafeCreateOtableActivity_guide_for_changing_profile_alert_title).setCustomTitleSize(13).setItems(arr_s, new d(otableModifyFragment0, 0)).show();
                return L.INSTANCE;
            }
        }
    }
}


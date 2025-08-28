package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import U7.a;
import android.view.View;
import kotlin.L;
import net.daum.android.cafe.activity.photo.G;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel.TableProfile;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public final class g implements a {
    public final int b;
    public final Object c;

    public g(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                ((OcafeCreateOtableActivity)object0).getClass();
                ((OcafeCreateOtableViewModel)((OcafeCreateOtableActivity)object0).x.getValue(((OcafeCreateOtableActivity)object0), OcafeCreateOtableActivity.A[0])).requestUserCertifiedInfo();
                return L.INSTANCE;
            }
            case 1: {
                View view0 = ((OcafeCreateOtableEditNameFragment)object0).m().navigationBar.findButtonByType(NavigationButtonType.OK);
                if(view0 != null) {
                    view0.setEnabled(false);
                }
                return L.INSTANCE;
            }
            default: {
                return ((net.daum.android.cafe.g)((OcafeCreateOtableStep2InputInfoFragment)object0).getPickPhotoProcessorFactory()).create(new G(TableProfile.INSTANCE, ((OcafeCreateOtableStep2InputInfoFragment)object0)));
            }
        }
    }
}


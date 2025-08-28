package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import Ib.w0;
import U7.l;
import android.text.Editable;
import android.view.View;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.G;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public final class n implements l {
    public final int b;
    public final Object c;

    public n(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        String s;
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                if(((Editable)object0) == null) {
                    s = "";
                }
                else {
                    s = ((Editable)object0).toString();
                    if(s == null) {
                        s = "";
                    }
                }
                View view0 = ((OcafeCreateOtableEditDescriptionFragment)object1).m().navigationBar.findButtonByType(NavigationButtonType.OK);
                if(view0 != null) {
                    view0.setEnabled(!T.isBlank(s));
                }
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((G)object0), "it");
                w0 w00 = ((OcafeCreateOtableStep1SelectTypeFragment)object1).n();
                String s1 = ((OcafeCreateOtableStep1SelectTypeFragment)object1).getString(Z0.OcafeCreateOtableActivity_guide_desc_3, new Object[]{((G)object0).getPolicy().getDailyMaxCount(), ((G)object0).getPolicy().getTotalMaxCount()});
                w00.tvGuideDesc3.setText(s1);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((CertifiedTableYearOfBirth)object0), "yearOfBirth");
                if(((CertifiedTableYearOfBirth)object0).isChecked()) {
                    ((OcafeCreateOtableStep2InputInfoFragment)object1).p().toggleYearOfBirth();
                    return L.INSTANCE;
                }
                ((OcafeCreateOtableStep2InputInfoFragment)object1).q(((CertifiedTableYearOfBirth)object0));
                return L.INSTANCE;
            }
            default: {
                ((Boolean)object0).booleanValue();
                ((l)object1).invoke(((Boolean)object0));
                return L.INSTANCE;
            }
        }
    }
}


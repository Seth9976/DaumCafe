package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import android.view.View;
import androidx.core.os.f;
import androidx.fragment.app.O;
import androidx.fragment.app.Y;
import androidx.navigation.fragment.g;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.t;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class m implements e {
    public final int a;
    public final CafeNewBaseFragment b;

    public m(CafeNewBaseFragment cafeNewBaseFragment0, int v) {
        this.a = v;
        this.b = cafeNewBaseFragment0;
        super();
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        CafeNewBaseFragment cafeNewBaseFragment0 = this.b;
        switch(this.a) {
            case 0: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                switch(p.$EnumSwitchMapping$0[navigationButtonType0.ordinal()]) {
                    case 1: {
                        ((OcafeCreateOtableEditDescriptionFragment)cafeNewBaseFragment0).getClass();
                        g.findNavController(((OcafeCreateOtableEditDescriptionFragment)cafeNewBaseFragment0)).navigateUp();
                        return;
                    }
                    case 2: {
                        Y.setFragmentResult(((OcafeCreateOtableEditDescriptionFragment)cafeNewBaseFragment0), "OCAFE_CREATE_OTABLE_EDIT_DESCRIPTION_REQUEST_KEY", f.bundleOf(new Pair[]{t.to("EDIT_DESCRIPTION", ((OcafeCreateOtableEditDescriptionFragment)cafeNewBaseFragment0).m().inputText.getInputText())}));
                        g.findNavController(((OcafeCreateOtableEditDescriptionFragment)cafeNewBaseFragment0)).navigateUp();
                        return;
                    }
                    default: {
                        return;
                    }
                }
            }
            case 1: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                switch(v.$EnumSwitchMapping$0[navigationButtonType0.ordinal()]) {
                    case 1: {
                        ((OcafeCreateOtableEditNameFragment)cafeNewBaseFragment0).getClass();
                        g.findNavController(((OcafeCreateOtableEditNameFragment)cafeNewBaseFragment0)).navigateUp();
                        return;
                    }
                    case 2: {
                        ((OcafeCreateOtableEditNameFragment)cafeNewBaseFragment0).n().finishEditName();
                        return;
                    }
                    default: {
                        return;
                    }
                }
            }
            case 2: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                if(navigationButtonType0 == NavigationButtonType.BACK) {
                    ((OcafeCreateOtableStep1SelectTypeFragment)cafeNewBaseFragment0).f();
                }
                return;
            }
            default: {
                A.checkNotNullParameter(navigationButtonType0, "type");
                A.checkNotNullParameter(view0, "<unused var>");
                switch(D.$EnumSwitchMapping$0[navigationButtonType0.ordinal()]) {
                    case 1: {
                        O o0 = ((OcafeCreateOtableStep2InputInfoFragment)cafeNewBaseFragment0).getActivity();
                        A.checkNotNull(o0, "null cannot be cast to non-null type net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableActivity");
                        ((OcafeCreateOtableActivity)o0).showAlertToExitCreatingTable();
                        return;
                    }
                    case 2: {
                        ((OcafeCreateOtableStep2InputInfoFragment)cafeNewBaseFragment0).p().completeTableDraft();
                        CafeBaseFragment.clickCode$default(((OcafeCreateOtableStep2InputInfoFragment)cafeNewBaseFragment0), Layer.create_btn_3, null, null, null, 14, null);
                    }
                }
            }
        }
    }
}


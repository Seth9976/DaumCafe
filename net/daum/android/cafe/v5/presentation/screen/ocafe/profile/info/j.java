package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import u5.f;

public final class j implements f {
    public final OcafeProfileInfoFragment a;

    public j(OcafeProfileInfoFragment ocafeProfileInfoFragment0) {
        super();
        this.a = ocafeProfileInfoFragment0;
    }

    @Override  // u5.f
    public void onTabReselected(u5.j j0) {
        A.checkNotNullParameter(j0, "tab");
        this.a.m().onTabReselected();
    }

    @Override  // u5.f
    public void onTabSelected(u5.j j0) {
        Layer layer0;
        A.checkNotNullParameter(j0, "tab");
        CharSequence charSequence0 = j0.getText();
        OcafeProfileInfoFragment ocafeProfileInfoFragment0 = this.a;
        if(A.areEqual(charSequence0, ocafeProfileInfoFragment0.getString(Z0.OcafeProfileInfoFragment_tab_articles))) {
            layer0 = Layer.post_tab;
        }
        else if(A.areEqual(charSequence0, ocafeProfileInfoFragment0.getString(Z0.OcafeProfileInfoFragment_tab_comments))) {
            layer0 = Layer.comment_tab;
        }
        else if(A.areEqual(charSequence0, ocafeProfileInfoFragment0.getString(Z0.OcafeProfileInfoFragment_tab_blocked))) {
            layer0 = Layer.unfollow_tab;
        }
        else if(A.areEqual(charSequence0, ocafeProfileInfoFragment0.getString(Z0.OcafeProfileInfoFragment_tab_created_tables))) {
            layer0 = Layer.create_tab;
        }
        else {
            layer0 = A.areEqual(charSequence0, ocafeProfileInfoFragment0.getString(Z0.OcafeProfileInfoFragment_tab_joined)) ? Layer.join_tab : null;
        }
        if(layer0 != null) {
            CafeBaseFragment.clickCode$default(this.a, layer0, null, null, null, 14, null);
        }
    }

    @Override  // u5.f
    public void onTabUnselected(u5.j j0) {
        A.checkNotNullParameter(j0, "tab");
    }
}


package net.daum.android.cafe.activity.cafe.home.edit;

import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.photo.e;

public final class b implements View.OnClickListener {
    public final int b;
    public final EditCafeHomeFragment c;

    public b(EditCafeHomeFragment editCafeHomeFragment0, int v) {
        this.b = v;
        this.c = editCafeHomeFragment0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            EditCafeHomeFragment editCafeHomeFragment0 = this.c;
            if(!editCafeHomeFragment0.l) {
                editCafeHomeFragment0.l = true;
                int v = Z0.edit_profile_image;
                i i0 = new i(editCafeHomeFragment0);
                if(editCafeHomeFragment0.l().hasCustomIconImage()) {
                    Context context0 = editCafeHomeFragment0.requireContext();
                    A.checkNotNullExpressionValue(context0, "requireContext(...)");
                    e.show(context0, v, i0);
                    return;
                }
                Context context1 = editCafeHomeFragment0.requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext(...)");
                e.showWithoutDelete(context1, v, i0);
            }
            return;
        }
        EditCafeHomeFragment editCafeHomeFragment1 = this.c;
        if(!editCafeHomeFragment1.l) {
            editCafeHomeFragment1.l = true;
            int v1 = Z0.edit_background_image;
            g g0 = new g(editCafeHomeFragment1);
            if(editCafeHomeFragment1.l().hasCustomHomeImage()) {
                Context context2 = editCafeHomeFragment1.requireContext();
                A.checkNotNullExpressionValue(context2, "requireContext(...)");
                e.show(context2, v1, g0);
                return;
            }
            Context context3 = editCafeHomeFragment1.requireContext();
            A.checkNotNullExpressionValue(context3, "requireContext(...)");
            e.showWithoutDelete(context3, v1, g0);
        }
    }
}


package net.daum.android.cafe.v5.presentation.screen.otable.details;

import U7.a;
import android.content.Context;
import android.widget.ArrayAdapter;
import androidx.navigation.NavController;
import androidx.navigation.fragment.g;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.profile.view.G;
import net.daum.android.cafe.activity.setting.w0;
import net.daum.android.cafe.extension.K;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.presentation.model.Otable;
import net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyFragment;
import xd.m;

public final class c implements a {
    public final int b;
    public final OtableDetailsFragment c;

    public c(OtableDetailsFragment otableDetailsFragment0, int v) {
        this.b = v;
        this.c = otableDetailsFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        OtableDetailsFragment otableDetailsFragment0 = this.c;
        switch(this.b) {
            case 0: {
                String[] arr_s = otableDetailsFragment0.getResources().getStringArray(P0.otable_write_condition);
                A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
                Context context1 = otableDetailsFragment0.requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext(...)");
                ArrayAdapter arrayAdapter0 = new ArrayAdapter(context1, V0.item_cafe_flatdialog_list, 0x1020014, arr_s);
                new m(context1, 0, 2, null).setTitle(Z0.OtableDetailsFragment_write_condition_select_title).setAdapter(arrayAdapter0, new d(otableDetailsFragment0, 1)).show();
                return L.INSTANCE;
            }
            case 1: {
                K.navigateSafely$default(g.findNavController(otableDetailsFragment0), T0.action_otableDetailsFragment_to_otableSuspendProfileListFragment, null, null, 6, null);
                return L.INSTANCE;
            }
            case 2: {
                this.c.n().reportThisTable();
                CafeBaseFragment.clickCode$default(this.c, Layer.report_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 3: {
                Context context2 = this.c.requireContext();
                A.checkNotNullExpressionValue(context2, "requireContext(...)");
                w0.Companion.goCustomerCenter(context2);
                CafeBaseFragment.clickCode$default(this.c, Layer.help_center_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 4: {
                NavController navController0 = g.findNavController(this.c);
                int v = T0.action_otableDetailsFragment_to_otableModifyFragment;
                Otable otable0 = this.c.n().getTable();
                K.navigateSafely$default(navController0, v, OtableModifyFragment.Companion.bundle(otable0), null, 4, null);
                CafeBaseFragment.clickCode$default(this.c, Layer.table_profile_edit_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            default: {
                Context context0 = this.c.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                new m(context0, 0, 2, null).setTitle(Z0.OtableDetailsFragment_alert_title_close).setMessage(Z0.OtableDetailsFragment_alert_message_close).setPositiveButton(Z0.AlertDialog_select_button_table_close, new d(this.c, 0)).setNegativeButton(Z0.cancel, new G(25)).show();
                CafeBaseFragment.clickCode$default(this.c, Layer.closed_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
        }
    }
}


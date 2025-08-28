package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import U7.a;
import android.content.Context;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.presentation.model.TableType;

public final class z implements a {
    public final int b;
    public final OcafeCreateOtableStep1SelectTypeFragment c;

    public z(OcafeCreateOtableStep1SelectTypeFragment ocafeCreateOtableStep1SelectTypeFragment0, int v) {
        this.b = v;
        this.c = ocafeCreateOtableStep1SelectTypeFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                this.c.m().requestToCreateTableWithTableType(TableType.Public);
                CafeBaseFragment.clickCode$default(this.c, Layer.open_table_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 1: {
                this.c.m().requestToCreateTableWithTableType(TableType.Certified);
                CafeBaseFragment.clickCode$default(this.c, Layer.verify_table_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            default: {
                Context context0 = this.c.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                WebBrowserActivity.Companion.intent(context0).type(WebBrowserType.Default).url("https://cafe.daum.net/supporters/N2Kx/1").start();
                CafeBaseFragment.clickCode$default(this.c, Layer.info_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
        }
    }
}


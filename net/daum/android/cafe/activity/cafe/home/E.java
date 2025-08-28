package net.daum.android.cafe.activity.cafe.home;

import Ab.b;
import U7.a;
import android.content.Context;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.util.C0;
import xd.m;

public final class e implements a {
    public final int b;
    public final CafeProfileFragment c;

    public e(CafeProfileFragment cafeProfileFragment0, int v) {
        this.b = v;
        this.c = cafeProfileFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                this.c.j();
                return L.INSTANCE;
            }
            case 1: {
                k k0 = this.c.n;
                if(k0 != null) {
                    k0.clickAlarm();
                }
                return L.INSTANCE;
            }
            case 2: {
                t.click$default(Section.cafe, Page.cafe_profile, Layer.cafe_share_btn, null, null, null, 56, null);
                k k1 = this.c.n;
                if(k1 != null) {
                    k1.clickInvite();
                }
                return L.INSTANCE;
            }
            case 3: {
                k k2 = this.c.n;
                if(k2 != null) {
                    k2.clickShortcut();
                }
                return L.INSTANCE;
            }
            default: {
                CafeProfileFragment cafeProfileFragment0 = this.c;
                if(C0.isEnableToShowDialog(cafeProfileFragment0.getActivity())) {
                    Context context0 = cafeProfileFragment0.requireContext();
                    A.checkNotNullExpressionValue(context0, "requireContext(...)");
                    new m(context0, 0, 2, null).setTitle(Z0.WithdrawDialog_message).setPositiveButton(Z0.ok, new b(cafeProfileFragment0, 10)).setNegativeButton(Z0.cancel, new g9.e(13)).show();
                }
                return L.INSTANCE;
            }
        }
    }
}


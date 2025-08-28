package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified;

import U7.a;
import U7.l;
import android.content.Context;
import android.view.View.OnClickListener;
import androidx.compose.runtime.a2;
import androidx.navigation.fragment.g;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.i;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.Q;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.e;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.h;
import net.daum.android.cafe.v5.presentation.screen.view.CafePagerIndicatorComposeView;
import net.daum.android.cafe.v5.presentation.screen.view.CafeSwitchComposeView;
import net.daum.android.cafe.v5.presentation.screen.view.OcafeInputTextLayoutComposeView;
import net.daum.android.cafe.v5.presentation.screen.view.z;
import ob.m;
import pa.x;
import r9.c;
import ua.o;

public final class d implements a {
    public final int b;
    public final Object c;

    public d(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                ((OcafeProfileCertifiedActivity)object0).getOnBackPressedDispatcher().onBackPressed();
                return L.INSTANCE;
            }
            case 1: {
                ((Q)((e)object0).e).foldKeyboard();
                return L.INSTANCE;
            }
            case 2: {
                OtableViewModel.fetchOtableHome$default(((OtableViewModel)object0), false, 1, null);
                return L.INSTANCE;
            }
            case 3: {
                g.findNavController(((OtableAddShotFragment)object0)).navigateUp();
                return L.INSTANCE;
            }
            case 4: {
                return Boolean.valueOf(A.areEqual(((h)((a2)object0).getValue()), net.daum.android.cafe.v5.presentation.screen.otable.shot.g.INSTANCE));
            }
            case 5: {
                return CafePagerIndicatorComposeView.d(((CafePagerIndicatorComposeView)object0));
            }
            case 6: {
                boolean z = ((CafeSwitchComposeView)object0).getChecked();
                if(((CafeSwitchComposeView)object0).n == null) {
                    View.OnClickListener view$OnClickListener0 = ((CafeSwitchComposeView)object0).o;
                    if(view$OnClickListener0 != null) {
                        view$OnClickListener0.onClick(((CafeSwitchComposeView)object0));
                    }
                }
                else {
                    ((CafeSwitchComposeView)object0).setChecked(((boolean)(true ^ z)));
                    l l0 = ((CafeSwitchComposeView)object0).n;
                    if(l0 != null) {
                        l0.invoke(Boolean.valueOf(((boolean)(true ^ z))));
                        return true;
                    }
                }
                return true;
            }
            case 7: {
                View.OnClickListener view$OnClickListener1 = ((OcafeInputTextLayoutComposeView)object0).t;
                if(view$OnClickListener1 != null) {
                    view$OnClickListener1.onClick(null);
                }
                return L.INSTANCE;
            }
            case 8: {
                ((z)object0).g.invoke();
                return L.INSTANCE;
            }
            case 9: {
                return new Kd.d(((m)object0).b);
            }
            case 10: {
                Context context0 = ((x)object0).itemView.getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                xd.m m0 = new xd.m(context0, 0, 2, null).setTitle(Z0.subscribe_type_select);
                i i0 = new i(((x)object0), 5);
                m0.setItems(((x)object0).d, i0).addCancelButtonIfAccessibilityEnabled().show();
                return L.INSTANCE;
            }
            case 11: {
                ((qb.a)object0).getClass();
                return "https://m1.daumcdn.net/cafeimg/iconpackage/android/a512x512.png";
            }
            case 12: {
                ((c)object0).e.loadNextPage();
                return L.INSTANCE;
            }
            default: {
                TiaraSectionKt.clickCode$default(((o)object0).b, Layer.ad_banner, null, null, null, 14, null);
                return L.INSTANCE;
            }
        }
    }
}


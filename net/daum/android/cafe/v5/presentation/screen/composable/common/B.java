package net.daum.android.cafe.v5.presentation.screen.composable.common;

import Mc.g;
import Tc.n;
import U7.l;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.U2;
import androidx.compose.material3.W2;
import androidx.compose.runtime.A0;
import androidx.compose.ui.layout.N;
import androidx.fragment.app.O;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.MyFeedActivity;
import net.daum.android.cafe.util.setting.MyFeedTab;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.UserInfo.Certified;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.f;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.h;
import net.daum.android.cafe.v5.presentation.screen.otable.restricted.OtableRestrictedHomeFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.write.setting.OtableWriteSettingActivity;
import sd.a;

public final class b implements l {
    public final int b;
    public final Object c;

    public b(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        net.daum.android.cafe.v5.presentation.screen.drawer.b b0 = null;
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((N)object0), "coordinates");
                ((A0)object1).setIntValue(g0.A.getHeight-impl(((N)object0).getSize-YbymL2g()));
                return L.INSTANCE;
            }
            case 1: {
                W2 w20 = ((U2)object1).getState();
                w20.setHeightOffset(w20.getHeightOffset() + ((float)(((Float)object0))));
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((f)object0), "$this$setState");
                n n0 = ((f)object0).getPostItems();
                return f.copy$default(((f)object0), null, ((n)n0.update(new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.n(n0, ((g)object1), ((g)object1)))), 1, null);
            }
            case 3: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$LazyColumn");
                LazyListScope.item$default(((LazyListScope)object0), null, null, androidx.compose.runtime.internal.b.composableLambdaInstance(0x573A883C, true, new h(((Certified)object1), 1)), 3, null);
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                O o0 = ((OtableRestrictedHomeFragment)object1).getActivity();
                if(o0 instanceof net.daum.android.cafe.v5.presentation.screen.drawer.b) {
                    b0 = (net.daum.android.cafe.v5.presentation.screen.drawer.b)o0;
                }
                if(b0 != null) {
                    b0.openDrawer(0x800005);
                }
                return L.INSTANCE;
            }
            case 5: {
                A.checkNotNullParameter(((String)object0), "it");
                ((a)object1).clearFocus(((String)object0));
                return L.INSTANCE;
            }
            case 6: {
                ((OtableWriteSettingActivity)object1).h().setAllowCopy(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
            case 7: {
                A.checkNotNullParameter(((View)object0), "it");
                return ((pa.l)object1).b.adText.getText() + ", " + ((pa.l)object1).b.nameText.getText() + ", " + ((pa.l)object1).b.titleText.getText() + " ";
            }
            case 8: {
                ((pc.n)object1).e.onProgressUpdate(((int)(((Integer)object0))));
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((Yb.g)object0), "it");
                ((ComponentActivity)object1).startActivity(MyFeedActivity.Companion.newIntentForMainTab(((ComponentActivity)object1), MyFeedTab.BOOKMARK));
                return L.INSTANCE;
            }
        }
    }
}


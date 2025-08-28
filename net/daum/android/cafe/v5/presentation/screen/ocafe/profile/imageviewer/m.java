package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import ud.i;

public final class m implements p {
    public final int b;
    public final ProfileImageViewerActivity c;
    public final D0 d;

    public m(ProfileImageViewerActivity profileImageViewerActivity0, D0 d00, int v) {
        this.b = v;
        this.c = profileImageViewerActivity0;
        this.d = d00;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        D0 d00 = this.d;
        ProfileImageViewerActivity profileImageViewerActivity0 = this.c;
        int v = (int)(((Integer)object1));
        if(this.b != 0) {
            if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                ((s)(((o)object0))).skipToGroupEnd();
                return L.INSTANCE;
            }
            OcafeImage ocafeImage0 = ((d)profileImageViewerActivity0.x.getValue(profileImageViewerActivity0, ProfileImageViewerActivity.y[0])).getImage();
            Object object2 = ((s)(((o)object0))).rememberedValue();
            n n0 = o.Companion;
            if(object2 == n0.getEmpty()) {
                object2 = new c(d00, 1);
                ((s)(((o)object0))).updateRememberedValue(object2);
            }
            boolean z = ((s)(((o)object0))).changedInstance(profileImageViewerActivity0);
            Object object3 = ((s)(((o)object0))).rememberedValue();
            if(z || object3 == n0.getEmpty()) {
                object3 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.n(profileImageViewerActivity0);
                ((s)(((o)object0))).updateRememberedValue(object3);
            }
            boolean z1 = ((s)(((o)object0))).changedInstance(profileImageViewerActivity0);
            Object object4 = ((s)(((o)object0))).rememberedValue();
            if(z1 || object4 == n0.getEmpty()) {
                object4 = new c(profileImageViewerActivity0, 2);
                ((s)(((o)object0))).updateRememberedValue(object4);
            }
            k.ProfileImageViewerScreen(ocafeImage0, ((a)object2), ((l)object3), ((a)object4), ((s)(((o)object0))), 0x30);
            return L.INSTANCE;
        }
        if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        i.CafeTheme(false, false, b.rememberComposableLambda(0x2928F9AE, true, new m(profileImageViewerActivity0, d00, 1), ((o)object0), 54), ((o)object0), 0x180, 3);
        return L.INSTANCE;
    }
}


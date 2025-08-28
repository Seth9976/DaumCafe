package Vc;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeViewModel;
import net.daum.android.cafe.activity.cafe.home.edit.s;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.LoggedIn;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.LoggedOut;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.Unknown;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem;

public final class q0 implements p {
    public final int b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public q0(HomeTopItem homeTopItem0, boolean z, boolean z1, a a0) {
        this.b = 0;
        super();
        this.e = homeTopItem0;
        this.c = z;
        this.d = z1;
        this.f = a0;
    }

    public q0(boolean z, s s0, boolean z1, EditCafeHomeViewModel editCafeHomeViewModel0) {
        this.b = 1;
        super();
        this.c = z;
        this.e = s0;
        this.d = z1;
        this.f = editCafeHomeViewModel0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            String s = (String)object0;
            String s1 = (String)object1;
            s s2 = (s)this.e;
            if(!this.c) {
                s = s2.getCurrentIconImage();
            }
            if(!this.d) {
                s1 = s2.getCurrentHomeImage();
            }
            ((EditCafeHomeViewModel)this.f).b(s, s1);
            return L.INSTANCE;
        }
        if((((int)(((Integer)object1))) & 3) == 2 && ((androidx.compose.runtime.s)(((o)object0))).getSkipping()) {
            ((androidx.compose.runtime.s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        HomeTopItem homeTopItem0 = (HomeTopItem)this.e;
        boolean z = this.c;
        if(homeTopItem0 instanceof LoggedIn) {
            ((androidx.compose.runtime.s)(((o)object0))).startReplaceGroup(0xBC7C2898);
            z0.HomeTopLoggedIn(((LoggedIn)homeTopItem0), z, ((androidx.compose.runtime.s)(((o)object0))), 0);
            ((androidx.compose.runtime.s)(((o)object0))).endReplaceGroup();
            return L.INSTANCE;
        }
        boolean z1 = A.areEqual(homeTopItem0, LoggedOut.INSTANCE);
        boolean z2 = this.d;
        if(z1) {
            ((androidx.compose.runtime.s)(((o)object0))).startReplaceGroup(0xBC7F2FD6);
            z0.HomeTopLoggedOut(z, z2, ((a)this.f), ((androidx.compose.runtime.s)(((o)object0))), 0);
            ((androidx.compose.runtime.s)(((o)object0))).endReplaceGroup();
            return L.INSTANCE;
        }
        if(A.areEqual(homeTopItem0, Unknown.INSTANCE)) {
            ((androidx.compose.runtime.s)(((o)object0))).startReplaceGroup(0xBC8320E9);
            z0.HomeTopUnknown(z, z2, ((androidx.compose.runtime.s)(((o)object0))), 0);
            ((androidx.compose.runtime.s)(((o)object0))).endReplaceGroup();
            return L.INSTANCE;
        }
        ((androidx.compose.runtime.s)(((o)object0))).startReplaceGroup(0x79B1BE0F);
        ((androidx.compose.runtime.s)(((o)object0))).endReplaceGroup();
        return L.INSTANCE;
    }
}


package Zc;

import U7.a;
import U7.l;
import Z.k;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth;
import net.daum.android.cafe.v5.presentation.screen.composable.common.m;

public abstract class g {
    public static final void EnterConditionYearOfBirthScreen(CertifiedTableYearOfBirth certifiedTableYearOfBirth0, a a0, l l0, o o0, int v) {
        A.checkNotNullParameter(certifiedTableYearOfBirth0, "yearOfBirth");
        A.checkNotNullParameter(a0, "onBackClick");
        A.checkNotNullParameter(l0, "onConfirmClick");
        o o1 = ((s)o0).startRestartGroup(0xB59533A3);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(certifiedTableYearOfBirth0) : ((s)o1).changedInstance(certifiedTableYearOfBirth0)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            int v2 = certifiedTableYearOfBirth0.getBirthYear();
            int v3 = certifiedTableYearOfBirth0.getBirthYear();
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                Integer integer0 = certifiedTableYearOfBirth0.getYearPair().getFromYear();
                object0 = S1.mutableStateOf$default(((int)(integer0 == null ? v2 + 1 : ((int)integer0))), null, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                Integer integer1 = certifiedTableYearOfBirth0.getYearPair().getToYear();
                object1 = S1.mutableStateOf$default(((int)(integer1 == null ? v3 - 1 : ((int)integer1))), null, 2, null);
                ((s)o1).updateRememberedValue(object1);
            }
            Object object2 = ((s)o1).rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
                ((s)o1).updateRememberedValue(object2);
            }
            m.CafeBottomSheetColumn(null, a0, k.stringResource(Z0.CertifiedTableYearOfBirthFragment_title, ((s)o1), 0), b.rememberComposableLambda(2093824466, true, new c(l0, v2 + 1, v3 - 1, certifiedTableYearOfBirth0, ((D0)object0), ((D0)object1), ((D0)object2)), ((s)o1), 54), ((s)o1), v1 & 0x70 | 0xC00, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(certifiedTableYearOfBirth0, a0, l0, v, 2));
        }
    }
}


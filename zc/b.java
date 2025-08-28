package Zc;

import Ac.c;
import E9.f;
import Id.h;
import U7.l;
import android.os.Bundle;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001A\u00020\u0005H\u0017¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/entercondition/EnterConditionYearOfBirthFragment;", "Lnet/daum/android/cafe/widget/popup/CafeComposeBottomSheetMenu;", "<init>", "()V", "ComposeView", "", "(Landroidx/compose/runtime/Composer;I)V", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class b extends h {
    public static final int $stable = 0;
    public static final a Companion = null;
    public static final String REQUEST_KEY = "ENTER_CONDITION_YEAR_OF_BIRTH_REQUEST_KEY";
    public static final String c;

    static {
        b.Companion = new a(null);
        b.$stable = 8;
        String s = b.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        b.c = s;
    }

    public b() {
        super();
    }

    @Override  // Id.h
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x24CFACEF);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            Bundle bundle0 = this.requireArguments();
            A.checkNotNullExpressionValue(bundle0, "requireArguments(...)");
            CertifiedTableYearOfBirth certifiedTableYearOfBirth0 = (CertifiedTableYearOfBirth)y.requireParcelableCompat(bundle0, "CERTIFIED_TABLE_YEAR_OF_BIRTH", CertifiedTableYearOfBirth.class);
            boolean z = ((s)o1).changedInstance(this);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new f(this, 12);
                ((s)o1).updateRememberedValue(object0);
            }
            boolean z1 = ((s)o1).changedInstance(this);
            Object object1 = ((s)o1).rememberedValue();
            if(z1 || object1 == o.Companion.getEmpty()) {
                object1 = new c(this, 5);
                ((s)o1).updateRememberedValue(object1);
            }
            g.EnterConditionYearOfBirthScreen(certifiedTableYearOfBirth0, ((U7.a)object0), ((l)object1), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 4));
        }
    }

    public static final String access$getTAG$cp() {
        return b.c;
    }
}


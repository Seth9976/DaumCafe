package hd;

import Ac.c;
import Ca.b;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.platform.CompositionLocalsKt;
import kotlin.jvm.internal.A;

public abstract class j {
    public static final i rememberSearchShotQueryState(String s, o o0, int v) {
        A.checkNotNullParameter(s, "query");
        m m0 = (m)((s)o0).consume(CompositionLocalsKt.getLocalFocusManager());
        boolean z = false;
        Object object0 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = new b(18);
            ((s)o0).updateRememberedValue(object0);
        }
        boolean z1 = ((s)o0).changedInstance(m0);
        Object object1 = ((s)o0).rememberedValue();
        if(z1 || object1 == n0.getEmpty()) {
            object1 = new c(m0, 12);
            ((s)o0).updateRememberedValue(object1);
        }
        androidx.compose.runtime.saveable.i i0 = ListSaverKt.listSaver(((p)object0), ((l)object1));
        boolean z2 = ((s)o0).changedInstance(m0);
        if((v & 14 ^ 6) > 4 && ((s)o0).changed(s) || (v & 6) == 4) {
            z = true;
        }
        Object object2 = ((s)o0).rememberedValue();
        if((z2 | z) != 0 || object2 == n0.getEmpty()) {
            object2 = new Aa.b(21, m0, s);
            ((s)o0).updateRememberedValue(object2);
        }
        return (i)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((a)object2), ((s)o0), 0, 4);
    }
}


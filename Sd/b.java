package sd;

import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.platform.CompositionLocalsKt;
import kotlin.jvm.internal.A;

public abstract class b {
    public static final a rememberAddShotQueryState(String s, o o0, int v) {
        A.checkNotNullParameter(s, "query");
        m m0 = (m)((s)o0).consume(CompositionLocalsKt.getLocalFocusManager());
        boolean z = ((s)o0).changed(m0);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new a(s, m0, new FocusRequester());
            ((s)o0).updateRememberedValue(object0);
        }
        return (a)object0;
    }
}


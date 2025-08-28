package Z;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

public abstract class j {
    public static final Resources resources(o o0, int v) {
        ((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
        return ((Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext())).getResources();
    }
}


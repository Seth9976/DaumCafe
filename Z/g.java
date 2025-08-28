package Z;

import Q.c;
import android.content.Context;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.painter.a;
import androidx.compose.ui.graphics.vector.VectorPainterKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ResourceResolutionException;
import kotlin.jvm.internal.A;
import kotlin.text.T;

public abstract class g {
    public static final Painter painterResource(int v, o o0, int v1) {
        Painter painter0;
        Context context0 = (Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext());
        ((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
        Resources resources0 = context0.getResources();
        TypedValue typedValue0 = ((i)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalResourceIdCache())).resolveResourcePath(resources0, v);
        CharSequence charSequence0 = typedValue0.string;
        boolean z = true;
        if(charSequence0 != null && T.endsWith$default(charSequence0, ".xml", false, 2, null)) {
            ((s)o0).startReplaceGroup(-803040357);
            Resources.Theme resources$Theme0 = context0.getTheme();
            int v2 = typedValue0.changingConfigurations;
            f f0 = (f)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalImageVectorCache());
            e e0 = new e(resources$Theme0, v);
            d d0 = f0.get(e0);
            if(d0 == null) {
                XmlResourceParser xmlResourceParser0 = resources0.getXml(v);
                if(!A.areEqual(c.seekToStartTag(xmlResourceParser0).getName(), "vector")) {
                    throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
                }
                d0 = l.loadVectorResourceInner(resources$Theme0, resources0, xmlResourceParser0, v2);
                f0.set(e0, d0);
            }
            painter0 = VectorPainterKt.rememberVectorPainter(d0.getImageVector(), ((s)o0), 0);
            ((s)o0).endReplaceGroup();
            return painter0;
        }
        ((s)o0).startReplaceGroup(0xD024F3BD);
        Resources.Theme resources$Theme1 = context0.getTheme();
        boolean z1 = ((s)o0).changed(charSequence0);
        if(((v1 & 14 ^ 6) <= 4 || !((s)o0).changed(v)) && (v1 & 6) != 4) {
            z = false;
        }
        boolean z2 = ((s)o0).changed(resources$Theme1);
        Object object0 = ((s)o0).rememberedValue();
        if((z1 | z | z2) != 0 || object0 == o.Companion.getEmpty()) {
            try {
                object0 = Z.c.imageResource(A0.Companion, resources0, v);
            }
            catch(Exception exception0) {
                throw new ResourceResolutionException("Error attempting to load resource: " + charSequence0, exception0);
            }
            ((s)o0).updateRememberedValue(object0);
        }
        painter0 = new a(((A0)object0), 0L, 0L, 6, null);
        ((s)o0).endReplaceGroup();
        return painter0;
    }
}


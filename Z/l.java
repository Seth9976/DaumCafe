package Z;

import Q.a;
import Q.c;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.vector.e;
import androidx.compose.ui.graphics.vector.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

public abstract class l {
    public static final d loadVectorResourceInner(Resources.Theme resources$Theme0, Resources resources0, XmlResourceParser xmlResourceParser0, int v) {
        AttributeSet attributeSet0 = Xml.asAttributeSet(xmlResourceParser0);
        a a0 = new a(xmlResourceParser0, 0, 2, null);
        androidx.compose.ui.graphics.vector.d d0 = c.createVectorImageBuilder(a0, resources0, resources$Theme0, attributeSet0);
        int v1 = 0;
        while(!c.isAtEnd(xmlResourceParser0)) {
            v1 = c.parseCurrentVectorNode(a0, resources0, attributeSet0, resources$Theme0, d0, v1);
            xmlResourceParser0.next();
        }
        return new d(d0.build(), v);
    }

    public static d loadVectorResourceInner$default(Resources.Theme resources$Theme0, Resources resources0, XmlResourceParser xmlResourceParser0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            resources$Theme0 = null;
        }
        return l.loadVectorResourceInner(resources$Theme0, resources0, xmlResourceParser0, v);
    }

    public static final f vectorResource(e e0, int v, o o0, int v1) {
        Context context0 = (Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext());
        boolean z = false;
        Resources resources0 = j.resources(((s)o0), 0);
        Resources.Theme resources$Theme0 = context0.getTheme();
        Configuration configuration0 = resources0.getConfiguration();
        if((v1 & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(v) || (v1 & 0x30) == 0x20) {
            z = true;
        }
        boolean z1 = ((s)o0).changed(resources0);
        boolean z2 = ((s)o0).changed(resources$Theme0);
        boolean z3 = ((s)o0).changed(configuration0);
        Object object0 = ((s)o0).rememberedValue();
        if((z1 | z | z2 | z3) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = l.vectorResource(e0, resources$Theme0, resources0, v);
            ((s)o0).updateRememberedValue(object0);
        }
        return (f)object0;
    }

    public static final f vectorResource(e e0, Resources.Theme resources$Theme0, Resources resources0, int v) {
        TypedValue typedValue0 = new TypedValue();
        resources0.getValue(v, typedValue0, true);
        XmlResourceParser xmlResourceParser0 = resources0.getXml(v);
        c.seekToStartTag(xmlResourceParser0);
        return l.loadVectorResourceInner(resources$Theme0, resources0, xmlResourceParser0, typedValue0.changingConfigurations).getImageVector();
    }

    public static f vectorResource$default(e e0, Resources.Theme resources$Theme0, Resources resources0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            resources$Theme0 = null;
        }
        return l.vectorResource(e0, resources$Theme0, resources0, v);
    }
}


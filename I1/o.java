package I1;

import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;
import w0.w;
import x0.l;

public final class o extends s {
    public void inflate(Resources resources0, AttributeSet attributeSet0, Resources.Theme resources$Theme0, XmlPullParser xmlPullParser0) {
        if(!w.hasAttribute(xmlPullParser0, "pathData")) {
            return;
        }
        TypedArray typedArray0 = w.obtainAttributes(resources0, resources$Theme0, attributeSet0, a.d);
        String s = typedArray0.getString(0);
        if(s != null) {
            this.b = s;
        }
        String s1 = typedArray0.getString(1);
        if(s1 != null) {
            this.a = l.createNodesFromPathData(s1);
        }
        this.c = w.getNamedInt(typedArray0, xmlPullParser0, "fillType", 2, 0);
        typedArray0.recycle();
    }

    @Override  // I1.s
    public boolean isClipPath() {
        return true;
    }
}


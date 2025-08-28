package I1;

import B.e;
import android.content.res.Resources.Theme;
import android.graphics.Path;
import android.util.Log;
import androidx.compose.animation.j0;
import x0.k;
import x0.l;

public abstract class s extends r {
    public k[] a;
    public String b;
    public int c;

    public s() {
        super();
        this.a = null;
        this.c = 0;
    }

    public s(s s0) {
        super();
        this.a = null;
        this.c = 0;
        this.b = s0.b;
        this.a = l.deepCopyNodes(s0.a);
    }

    public void applyTheme(Resources.Theme resources$Theme0) {
    }

    public boolean canApplyTheme() {
        return false;
    }

    public k[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public boolean isClipPath() {
        return false;
    }

    public String nodesToString(k[] arr_k) {
        String s = " ";
        for(int v = 0; v < arr_k.length; ++v) {
            StringBuilder stringBuilder0 = j0.s(s);
            stringBuilder0.append(arr_k[v].a);
            stringBuilder0.append(":");
            s = stringBuilder0.toString();
            float[] arr_f = arr_k[v].b;
            for(int v1 = 0; v1 < arr_f.length; ++v1) {
                StringBuilder stringBuilder1 = j0.s(s);
                s = e.h(arr_f[v1], ",", stringBuilder1);
            }
        }
        return s;
    }

    public void printVPath(int v) {
        String s = "";
        for(int v1 = 0; v1 < v; ++v1) {
            s = s + "    ";
        }
        StringBuilder stringBuilder0 = e.x(s, "current path is :");
        stringBuilder0.append(this.b);
        stringBuilder0.append(" pathData is ");
        stringBuilder0.append(this.nodesToString(this.a));
        Log.v("VectorDrawableCompat", stringBuilder0.toString());
    }

    public void setPathData(k[] arr_k) {
        if(!l.canMorph(this.a, arr_k)) {
            this.a = l.deepCopyNodes(arr_k);
            return;
        }
        l.updateNodes(this.a, arr_k);
    }

    public void toPath(Path path0) {
        path0.reset();
        k[] arr_k = this.a;
        if(arr_k != null) {
            k.nodesToPath(arr_k, path0);
        }
    }
}


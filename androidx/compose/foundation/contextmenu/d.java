package androidx.compose.foundation.contextmenu;

public abstract class d {
    public static final int alignPopupAxis(int v, int v1, int v2, boolean z) {
        if(v1 >= v2) {
            return z ? 0 : v2 - v1;
        }
        if(!z) {
            if(v1 <= v) {
                return v - v1;
            }
        }
        else if(v2 - v1 > v) {
            return v;
        }
        if(z) {
            if(v1 <= v) {
                return v - v1;
            }
        }
        else if(v2 - v1 > v) {
            return v;
        }
        return z ? v2 - v1 : 0;
    }

    public static int alignPopupAxis$default(int v, int v1, int v2, boolean z, int v3, Object object0) {
        if((v3 & 8) != 0) {
            z = true;
        }
        return d.alignPopupAxis(v, v1, v2, z);
    }
}


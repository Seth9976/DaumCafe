package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

public final class j {
    public static final String TAG = "ConstraintLayoutStates";
    public final ConstraintLayout a;
    public int b;
    public int c;
    public final SparseArray d;
    public final SparseArray e;
    public u f;

    public j(Context context0, ConstraintLayout constraintLayout0, int v) {
        super();
        this.b = -1;
        this.c = -1;
        this.d = new SparseArray();
        this.e = new SparseArray();
        h h0 = null;
        this.f = null;
        this.a = constraintLayout0;
        XmlResourceParser xmlResourceParser0 = context0.getResources().getXml(v);
        try {
            int v1 = xmlResourceParser0.getEventType();
            while(true) {
                switch(v1) {
                    case 1: {
                        return;
                    }
                    case 2: {
                        switch(xmlResourceParser0.getName()) {
                            case "ConstraintSet": {
                                this.a(context0, xmlResourceParser0);
                                break;
                            }
                            case "State": {
                                h0 = new h(context0, xmlResourceParser0);
                                this.d.put(h0.a, h0);
                                break;
                            }
                            case "StateSet": {
                                break;
                            }
                            case "Variant": {
                                i i0 = new i(context0, xmlResourceParser0);
                                if(h0 != null) {
                                    h0.b.add(i0);
                                }
                                break;
                            }
                            case "layoutDescription": {
                            }
                        }
                        v1 = xmlResourceParser0.next();
                        break;
                    }
                    default: {
                        v1 = xmlResourceParser0.next();
                        break;
                    }
                }
            }
            goto label_31;
        }
        catch(XmlPullParserException xmlPullParserException0) {
        }
        catch(IOException iOException0) {
            goto label_31;
        }
        Log.e("ConstraintLayoutStates", "Error parsing resource: " + v, xmlPullParserException0);
        return;
    label_31:
        Log.e("ConstraintLayoutStates", "Error parsing resource: " + v, iOException0);
    }

    public final void a(Context context0, XmlResourceParser xmlResourceParser0) {
        r r0 = new r();
        int v = xmlResourceParser0.getAttributeCount();
        for(int v1 = 0; v1 < v; ++v1) {
            String s = xmlResourceParser0.getAttributeName(v1);
            String s1 = xmlResourceParser0.getAttributeValue(v1);
            if(s != null && s1 != null && "id".equals(s)) {
                int v2 = s1.contains("/") ? context0.getResources().getIdentifier(s1.substring(s1.indexOf(0x2F) + 1), "id", context0.getPackageName()) : -1;
                if(v2 == -1) {
                    if(s1.length() > 1) {
                        v2 = Integer.parseInt(s1.substring(1));
                    }
                    else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                r0.load(context0, xmlResourceParser0);
                this.e.put(v2, r0);
                return;
            }
        }
    }

    public boolean needsToChange(int v, float f, float f1) {
        int v1 = this.b;
        if(v1 != v) {
            return true;
        }
        Object object0 = v == -1 ? this.d.valueAt(0) : this.d.get(v1);
        return this.c == -1 || !((i)((h)object0).b.get(this.c)).a(f, f1) ? this.c != ((h)object0).findMatch(f, f1) : false;
    }

    public void setOnConstraintsChanged(u u0) {
        this.f = u0;
    }

    public void updateConstraints(int v, float f, float f1) {
        int v1 = this.b;
        ConstraintLayout constraintLayout0 = this.a;
        SparseArray sparseArray0 = this.d;
        if(v1 == v) {
            h h0 = v == -1 ? ((h)sparseArray0.valueAt(0)) : ((h)sparseArray0.get(v1));
            if(this.c != -1 && ((i)h0.b.get(this.c)).a(f, f1)) {
                return;
            }
            int v2 = h0.findMatch(f, f1);
            if(this.c == v2) {
                return;
            }
            r r0 = v2 == -1 ? null : ((i)h0.b.get(v2)).f;
            int v3 = v2 == -1 ? h0.c : ((i)h0.b.get(v2)).e;
            if(r0 == null) {
                return;
            }
            this.c = v2;
            u u0 = this.f;
            if(u0 != null) {
                u0.preLayoutChange(-1, v3);
            }
            r0.applyTo(constraintLayout0);
            u u1 = this.f;
            if(u1 != null) {
                u1.postLayoutChange(-1, v3);
            }
        }
        else {
            this.b = v;
            h h1 = (h)sparseArray0.get(v);
            int v4 = h1.findMatch(f, f1);
            r r1 = v4 == -1 ? h1.d : ((i)h1.b.get(v4)).f;
            int v5 = v4 == -1 ? h1.c : ((i)h1.b.get(v4)).e;
            if(r1 == null) {
                Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + v + ", dim =" + f + ", " + f1);
                return;
            }
            this.c = v4;
            u u2 = this.f;
            if(u2 != null) {
                u2.preLayoutChange(v, v5);
            }
            r1.applyTo(constraintLayout0);
            u u3 = this.f;
            if(u3 != null) {
                u3.postLayoutChange(v, v5);
            }
        }
    }
}


package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import java.util.ArrayList;

public final class h {
    public final int a;
    public final ArrayList b;
    public final int c;
    public final r d;

    public h(Context context0, XmlResourceParser xmlResourceParser0) {
        super();
        this.b = new ArrayList();
        this.c = -1;
        TypedArray typedArray0 = context0.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser0), x.State);
        int v = typedArray0.getIndexCount();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = typedArray0.getIndex(v1);
            if(v2 == x.State_android_id) {
                this.a = typedArray0.getResourceId(v2, this.a);
            }
            else if(v2 == x.State_constraints) {
                int v3 = typedArray0.getResourceId(v2, this.c);
                this.c = v3;
                String s = context0.getResources().getResourceTypeName(v3);
                context0.getResources().getResourceName(v3);
                if("layout".equals(s)) {
                    r r0 = new r();
                    this.d = r0;
                    r0.clone(context0, v3);
                }
            }
        }
        typedArray0.recycle();
    }

    public int findMatch(float f, float f1) {
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.b;
            if(v >= arrayList0.size()) {
                break;
            }
            if(((i)arrayList0.get(v)).a(f, f1)) {
                return v;
            }
        }
        return -1;
    }
}


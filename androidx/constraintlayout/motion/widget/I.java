package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.a;
import androidx.constraintlayout.widget.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public final class i {
    public static final int UNSET = -1;
    public final HashMap a;
    public static final HashMap b;

    static {
        HashMap hashMap0 = new HashMap();
        i.b = hashMap0;
        try {
            hashMap0.put("KeyAttribute", f.class.getConstructor(null));
            hashMap0.put("KeyPosition", k.class.getConstructor(null));
            hashMap0.put("KeyCycle", h.class.getConstructor(null));
            hashMap0.put("KeyTimeCycle", n.class.getConstructor(null));
            hashMap0.put("KeyTrigger", p.class.getConstructor(null));
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            Log.e("KeyFrames", "unable to load", noSuchMethodException0);
        }
    }

    public i() {
        super();
        this.a = new HashMap();
    }

    public i(Context context0, XmlPullParser xmlPullParser0) {
        super();
        f f1;
        this.a = new HashMap();
        try {
            int v = xmlPullParser0.getEventType();
            f f0 = null;
            while(true) {
                if(v == 1) {
                    return;
                }
                switch(v) {
                    case 2: {
                        String s = xmlPullParser0.getName();
                        if(i.b.containsKey(s)) {
                            switch(s) {
                                case "KeyAttribute": {
                                    f1 = new f();
                                    break;
                                }
                                case "KeyCycle": {
                                    f1 = new h();
                                    break;
                                }
                                case "KeyPosition": {
                                    f1 = new k();
                                    break;
                                }
                                case "KeyTimeCycle": {
                                    f1 = new n();
                                    break;
                                }
                                case "KeyTrigger": {
                                    f1 = new p();
                                    break;
                                }
                                default: {
                                    throw new NullPointerException("Key " + s + " not found");
                                }
                            }
                            f1.load(context0, Xml.asAttributeSet(xmlPullParser0));
                            this.addKey(f1);
                            f0 = f1;
                        }
                        else if(!s.equalsIgnoreCase("CustomAttribute")) {
                            if(s.equalsIgnoreCase("CustomMethod") && f0 != null) {
                                HashMap hashMap1 = f0.e;
                                if(hashMap1 != null) {
                                    a.parse(context0, xmlPullParser0, hashMap1);
                                }
                            }
                        }
                        else if(f0 != null) {
                            HashMap hashMap0 = f0.e;
                            if(hashMap0 != null) {
                                a.parse(context0, xmlPullParser0, hashMap0);
                            }
                        }
                        break;
                    }
                    case 3: {
                        if("KeyFrameSet".equals(xmlPullParser0.getName())) {
                            return;
                        }
                    }
                }
                v = xmlPullParser0.next();
            }
        }
        catch(XmlPullParserException xmlPullParserException0) {
        }
        catch(IOException iOException0) {
            Log.e("KeyFrames", "Error parsing XML resource", iOException0);
            return;
        }
        Log.e("KeyFrames", "Error parsing XML resource", xmlPullParserException0);
    }

    public void addAllFrames(s s0) {
        ArrayList arrayList0 = (ArrayList)this.a.get(-1);
        if(arrayList0 != null) {
            s0.w.addAll(arrayList0);
        }
    }

    public void addFrames(s s0) {
        HashMap hashMap0 = this.a;
        ArrayList arrayList0 = (ArrayList)hashMap0.get(s0.c);
        if(arrayList0 != null) {
            s0.w.addAll(arrayList0);
        }
        ArrayList arrayList1 = (ArrayList)hashMap0.get(-1);
        if(arrayList1 != null) {
            for(Object object0: arrayList1) {
                d d0 = (d)object0;
                String s1 = ((e)s0.b.getLayoutParams()).constraintTag;
                if((d0.c == null || s1 == null ? false : s1.matches(d0.c))) {
                    s0.addKey(d0);
                }
            }
        }
    }

    public void addKey(d d0) {
        HashMap hashMap0 = this.a;
        if(!hashMap0.containsKey(d0.b)) {
            hashMap0.put(d0.b, new ArrayList());
        }
        ArrayList arrayList0 = (ArrayList)hashMap0.get(d0.b);
        if(arrayList0 != null) {
            arrayList0.add(d0);
        }
    }

    public ArrayList getKeyFramesForView(int v) {
        return (ArrayList)this.a.get(v);
    }

    public Set getKeys() {
        return this.a.keySet();
    }
}


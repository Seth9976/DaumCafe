package p;

import A0.a;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
import q.p;

public final class k extends MenuInflater {
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;
    public static final Class[] e;
    public static final Class[] f;

    static {
        Class[] arr_class = {Context.class};
        k.e = arr_class;
        k.f = arr_class;
    }

    public k(Context context0) {
        super(context0);
        this.c = context0;
        Object[] arr_object = {context0};
        this.a = arr_object;
        this.b = arr_object;
    }

    public static Object a(Context context0) {
        if(context0 instanceof Activity) {
            return context0;
        }
        return context0 instanceof ContextWrapper ? k.a(((ContextWrapper)context0).getBaseContext()) : context0;
    }

    public final void b(XmlResourceParser xmlResourceParser0, AttributeSet attributeSet0, Menu menu0) {
        j j0 = new j(this, menu0);
        int v = xmlResourceParser0.getEventType();
        do {
            if(v == 2) {
                String s = xmlResourceParser0.getName();
                if(!s.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + s);
                }
                v = xmlResourceParser0.next();
                break;
            }
            v = xmlResourceParser0.next();
        }
        while(v != 1);
        boolean z = false;
        Object object0 = null;
        boolean z1 = false;
        while(!z1) {
            switch(v) {
                case 1: {
                    throw new RuntimeException("Unexpected end of document");
                }
                case 2: {
                    if(!z) {
                        String s1 = xmlResourceParser0.getName();
                        if(s1.equals("group")) {
                            j0.readGroup(attributeSet0);
                        }
                        else if(s1.equals("item")) {
                            j0.readItem(attributeSet0);
                        }
                        else if(s1.equals("menu")) {
                            this.b(xmlResourceParser0, attributeSet0, j0.addSubMenuItem());
                        }
                        else {
                            object0 = s1;
                            z = true;
                        }
                    }
                    break;
                }
                case 3: {
                    String s2 = xmlResourceParser0.getName();
                    if(z && s2.equals(object0)) {
                        z = false;
                        object0 = null;
                    }
                    else if(s2.equals("group")) {
                        j0.resetGroup();
                    }
                    else if(!s2.equals("item")) {
                        if(s2.equals("menu")) {
                            z1 = true;
                        }
                    }
                    else if(!j0.hasAddedItem()) {
                        if(j0.z == null || !j0.z.hasSubMenu()) {
                            j0.addItem();
                        }
                        else {
                            j0.addSubMenuItem();
                        }
                    }
                }
            }
            v = xmlResourceParser0.next();
        }
    }

    @Override  // android.view.MenuInflater
    public void inflate(int v, Menu menu0) {
        XmlResourceParser xmlResourceParser0;
        if(!(menu0 instanceof a)) {
            super.inflate(v, menu0);
            return;
        }
        try {
            try {
                xmlResourceParser0 = null;
                boolean z = false;
                xmlResourceParser0 = this.c.getResources().getLayout(v);
                AttributeSet attributeSet0 = Xml.asAttributeSet(xmlResourceParser0);
                if(menu0 instanceof p && ((p)menu0).isDispatchingItemsChanged()) {
                    ((p)menu0).stopDispatchingItemsChanged();
                    z = true;
                }
                this.b(xmlResourceParser0, attributeSet0, menu0);
                goto label_24;
            }
            catch(XmlPullParserException xmlPullParserException0) {
            }
            catch(IOException iOException0) {
                throw new InflateException("Error inflating menu XML", iOException0);
            }
            throw new InflateException("Error inflating menu XML", xmlPullParserException0);
        }
        catch(Throwable throwable0) {
        }
        if(z) {
            ((p)menu0).startDispatchingItemsChanged();
        }
        if(xmlResourceParser0 != null) {
            xmlResourceParser0.close();
        }
        throw throwable0;
    label_24:
        if(z) {
            ((p)menu0).startDispatchingItemsChanged();
        }
        xmlResourceParser0.close();
    }
}


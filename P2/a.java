package p2;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable.Callback;
import android.view.View;
import java.util.HashMap;
import q2.c;
import q2.i;
import w2.d;

public final class a {
    public final i a;
    public final HashMap b;
    public final HashMap c;
    public final AssetManager d;
    public com.airbnb.lottie.a e;
    public String f;

    public a(Drawable.Callback drawable$Callback0, com.airbnb.lottie.a a0) {
        super();
        this.a = new i();
        this.b = new HashMap();
        this.c = new HashMap();
        this.f = ".ttf";
        this.e = a0;
        if(!(drawable$Callback0 instanceof View)) {
            d.warning("LottieDrawable must be inside of a view for images to work.");
            this.d = null;
            return;
        }
        this.d = ((View)drawable$Callback0).getContext().getAssets();
    }

    public Typeface getTypeface(c c0) {
        int v;
        i i0 = this.a;
        i0.set(c0.getFamily(), c0.getStyle());
        HashMap hashMap0 = this.b;
        Typeface typeface0 = (Typeface)hashMap0.get(i0);
        if(typeface0 != null) {
            return typeface0;
        }
        String s = c0.getFamily();
        HashMap hashMap1 = this.c;
        Typeface typeface1 = (Typeface)hashMap1.get(s);
        if(typeface1 == null) {
            AssetManager assetManager0 = this.d;
            if(c0.getTypeface() == null) {
                typeface1 = Typeface.createFromAsset(assetManager0, "fonts/" + s + this.f);
                hashMap1.put(s, typeface1);
            }
            else {
                typeface1 = c0.getTypeface();
            }
        }
        String s1 = c0.getStyle();
        boolean z = s1.contains("Italic");
        boolean z1 = s1.contains("Bold");
        if(z && z1) {
            v = 3;
        }
        else if(z) {
            v = 2;
        }
        else {
            v = z1 ? 1 : 0;
        }
        if(typeface1.getStyle() != v) {
            typeface1 = Typeface.create(typeface1, v);
        }
        hashMap0.put(i0, typeface1);
        return typeface1;
    }

    public void setDefaultFontFileExtension(String s) {
        this.f = s;
    }

    public void setDelegate(com.airbnb.lottie.a a0) {
        this.e = a0;
    }
}


package androidx.constraintlayout.core.state;

import androidx.compose.ui.contentcapture.a;
import androidx.constraintlayout.core.parser.c;
import androidx.constraintlayout.core.parser.e;
import androidx.constraintlayout.core.widgets.ConstraintAnchor.Type;
import java.util.HashMap;
import java.util.Set;
import k0.b;
import m0.H;
import n0.f;

public final class g {
    public final HashMap a;
    public float alpha;
    public int bottom;
    public float interpolatedPos;
    public int left;
    public String name;
    public static float phone_orientation = NaNf;
    public float pivotX;
    public float pivotY;
    public int right;
    public float rotationX;
    public float rotationY;
    public float rotationZ;
    public float scaleX;
    public float scaleY;
    public int top;
    public float translationX;
    public float translationY;
    public float translationZ;
    public int visibility;
    public f widget;

    public g() {
        super();
        this.widget = null;
        this.left = 0;
        this.top = 0;
        this.right = 0;
        this.bottom = 0;
        this.pivotX = NaNf;
        this.pivotY = NaNf;
        this.rotationX = NaNf;
        this.rotationY = NaNf;
        this.rotationZ = NaNf;
        this.translationX = NaNf;
        this.translationY = NaNf;
        this.translationZ = NaNf;
        this.scaleX = NaNf;
        this.scaleY = NaNf;
        this.alpha = NaNf;
        this.interpolatedPos = NaNf;
        this.visibility = 0;
        this.a = new HashMap();
        this.name = null;
    }

    public g(g g0) {
        super();
        this.widget = null;
        this.left = 0;
        this.top = 0;
        this.right = 0;
        this.bottom = 0;
        this.pivotX = NaNf;
        this.pivotY = NaNf;
        this.rotationX = NaNf;
        this.rotationY = NaNf;
        this.rotationZ = NaNf;
        this.translationX = NaNf;
        this.translationY = NaNf;
        this.translationZ = NaNf;
        this.scaleX = NaNf;
        this.scaleY = NaNf;
        this.alpha = NaNf;
        this.interpolatedPos = NaNf;
        this.visibility = 0;
        this.a = new HashMap();
        this.name = null;
        this.widget = g0.widget;
        this.left = g0.left;
        this.top = g0.top;
        this.right = g0.right;
        this.bottom = g0.bottom;
        this.updateAttributes(g0);
    }

    public g(f f0) {
        super();
        this.widget = null;
        this.left = 0;
        this.top = 0;
        this.right = 0;
        this.bottom = 0;
        this.pivotX = NaNf;
        this.pivotY = NaNf;
        this.rotationX = NaNf;
        this.rotationY = NaNf;
        this.rotationZ = NaNf;
        this.translationX = NaNf;
        this.translationY = NaNf;
        this.translationZ = NaNf;
        this.scaleX = NaNf;
        this.scaleY = NaNf;
        this.alpha = NaNf;
        this.interpolatedPos = NaNf;
        this.visibility = 0;
        this.a = new HashMap();
        this.name = null;
        this.widget = f0;
    }

    public static void a(float f, String s, StringBuilder stringBuilder0) {
        if(Float.isNaN(f)) {
            return;
        }
        stringBuilder0.append(s);
        stringBuilder0.append(": ");
        stringBuilder0.append(f);
        stringBuilder0.append(",\n");
    }

    public void addCustomColor(String s, int v) {
        this.setCustomAttribute(s, 902, v);
    }

    public void addCustomFloat(String s, float f) {
        this.setCustomAttribute(s, 901, f);
    }

    public static void b(int v, String s, StringBuilder stringBuilder0) {
        a.A(v, s, ": ", ",\n", stringBuilder0);
    }

    public static float c(float f, float f1, float f2, float f3) {
        boolean z = Float.isNaN(f);
        boolean z1 = Float.isNaN(f1);
        if(z && z1) {
            return NaNf;
        }
        if(z) {
            f = f2;
        }
        if(z1) {
            f1 = f2;
        }
        return (f1 - f) * f3 + f;
    }

    public float centerX() {
        return ((float)(this.right - this.left)) / 2.0f + ((float)this.left);
    }

    public float centerY() {
        return ((float)(this.bottom - this.top)) / 2.0f + ((float)this.top);
    }

    public boolean containsCustom(String s) {
        return this.a.containsKey(s);
    }

    public b getCustomAttribute(String s) {
        return (b)this.a.get(s);
    }

    public Set getCustomAttributeNames() {
        return this.a.keySet();
    }

    // 去混淆评级： 低(20)
    public int getCustomColor(String s) {
        return this.a.containsKey(s) ? ((b)this.a.get(s)).getColorValue() : -21880;
    }

    // 去混淆评级： 低(20)
    public float getCustomFloat(String s) {
        return this.a.containsKey(s) ? ((b)this.a.get(s)).getFloatValue() : NaNf;
    }

    public String getId() {
        return this.widget == null ? "unknown" : this.widget.stringId;
    }

    public H getMotionProperties() [...] // Inlined contents

    public int height() {
        return Math.max(0, this.bottom - this.top);
    }

    public static void interpolate(int v, int v1, g g0, g g1, g g2, androidx.constraintlayout.core.state.f f0, float f1) {
        float f8;
        int v18;
        int v17;
        int v16;
        int v15;
        int v14;
        int v13;
        float f6;
        float f5;
        float f4;
        int v12;
        int v11;
        int v10;
        int v2 = g1.left;
        int v3 = g1.top;
        int v4 = g2.left;
        int v5 = g2.top;
        int v6 = g2.right - v4;
        int v7 = g1.right - v2;
        int v8 = g2.bottom - v5;
        int v9 = g1.bottom - v3;
        float f2 = g1.alpha;
        float f3 = g2.alpha;
        if(g1.visibility == 8) {
            v3 -= (int)(((float)v8) / 2.0f);
            v10 = v2 - ((int)(((float)v6) / 2.0f));
            if(Float.isNaN(f2)) {
                v11 = v8;
                v12 = v6;
                f4 = 0.0f;
            }
            else {
                f4 = f2;
                v12 = v6;
                v11 = v8;
            }
        }
        else {
            v12 = v7;
            f4 = f2;
            v11 = v9;
            v10 = v2;
        }
        if(g2.visibility == 8) {
            v4 -= (int)(((float)v12) / 2.0f);
            v5 -= (int)(((float)v11) / 2.0f);
            v6 = v12;
            v8 = v11;
            if(Float.isNaN(f3)) {
                f3 = 0.0f;
            }
        }
        if(Float.isNaN(f4) && !Float.isNaN(f3)) {
            f4 = 1.0f;
        }
        if(!Float.isNaN(f4) && Float.isNaN(f3)) {
            f3 = 1.0f;
        }
        if(g1.visibility == 4) {
            f5 = f3;
            f6 = 0.0f;
        }
        else {
            f6 = f4;
            f5 = f3;
        }
        float f7 = g2.visibility == 4 ? 0.0f : f5;
        if(g0.widget == null || !f0.hasPositionKeyframes()) {
            v13 = v3;
            f8 = f1;
            v16 = v10;
            v17 = v4;
        }
        else {
            d d0 = f0.findPreviousPosition(g0.widget.stringId, ((int)(100.0f * f1)));
            v13 = v3;
            d d1 = f0.findNextPosition(g0.widget.stringId, ((int)(100.0f * f1)));
            if(d0 == d1) {
                d1 = null;
            }
            if(d0 == null) {
                v14 = v4;
                v15 = 0;
            }
            else {
                v10 = (int)(d0.b * ((float)v));
                v14 = v4;
                v13 = (int)(d0.c * ((float)v1));
                v15 = d0.a;
            }
            v16 = v10;
            if(d1 == null) {
                v18 = 100;
                v17 = v14;
            }
            else {
                v17 = (int)(d1.b * ((float)v));
                v5 = (int)(d1.c * ((float)v1));
                v18 = d1.a;
            }
            f8 = (100.0f * f1 - ((float)v15)) / ((float)(v18 - v15));
        }
        g0.widget = g1.widget;
        int v19 = (int)(((float)(v17 - v16)) * f8 + ((float)v16));
        g0.left = v19;
        int v20 = (int)(f8 * ((float)(v5 - v13)) + ((float)v13));
        g0.top = v20;
        g0.right = v19 + ((int)(((float)v6) * f1 + ((float)v12) * (1.0f - f1)));
        g0.bottom = v20 + ((int)(((float)v8) * f1 + (1.0f - f1) * ((float)v11)));
        g0.pivotX = g.c(g1.pivotX, g2.pivotX, 0.5f, f1);
        g0.pivotY = g.c(g1.pivotY, g2.pivotY, 0.5f, f1);
        g0.rotationX = g.c(g1.rotationX, g2.rotationX, 0.0f, f1);
        g0.rotationY = g.c(g1.rotationY, g2.rotationY, 0.0f, f1);
        g0.rotationZ = g.c(g1.rotationZ, g2.rotationZ, 0.0f, f1);
        g0.scaleX = g.c(g1.scaleX, g2.scaleX, 1.0f, f1);
        g0.scaleY = g.c(g1.scaleY, g2.scaleY, 1.0f, f1);
        g0.translationX = g.c(g1.translationX, g2.translationX, 0.0f, f1);
        g0.translationY = g.c(g1.translationY, g2.translationY, 0.0f, f1);
        g0.translationZ = g.c(g1.translationZ, g2.translationZ, 0.0f, f1);
        g0.alpha = g.c(f6, f7, 1.0f, f1);
        HashMap hashMap0 = g2.a;
        Set set0 = hashMap0.keySet();
        HashMap hashMap1 = g0.a;
        hashMap1.clear();
        for(Object object0: set0) {
            String s = (String)object0;
            HashMap hashMap2 = g1.a;
            if(hashMap2.containsKey(s)) {
                b b0 = (b)hashMap2.get(s);
                b b1 = (b)hashMap0.get(s);
                b b2 = new b(b0);
                hashMap1.put(s, b2);
                if(b0.numberOfInterpolatedValues() == 1) {
                    b2.setValue(g.c(b0.getValueToInterpolate(), b1.getValueToInterpolate(), 0.0f, f1));
                }
                else {
                    int v21 = b0.numberOfInterpolatedValues();
                    float[] arr_f = new float[v21];
                    float[] arr_f1 = new float[v21];
                    b0.getValuesToInterpolate(arr_f);
                    b1.getValuesToInterpolate(arr_f1);
                    for(int v22 = 0; v22 < v21; ++v22) {
                        arr_f[v22] = g.c(arr_f[v22], arr_f1[v22], 0.0f, f1);
                        b2.setValue(arr_f);
                    }
                }
            }
        }
    }

    // 去混淆评级： 中等(90)
    public boolean isDefaultTransform() {
        return Float.isNaN(this.rotationX) && Float.isNaN(this.rotationY) && Float.isNaN(this.rotationZ) && Float.isNaN(this.translationX) && Float.isNaN(this.translationY) && Float.isNaN(this.translationZ) && Float.isNaN(this.scaleX) && Float.isNaN(this.scaleY) && Float.isNaN(this.alpha);
    }

    public StringBuilder serialize(StringBuilder stringBuilder0) {
        return this.serialize(stringBuilder0, false);
    }

    public StringBuilder serialize(StringBuilder stringBuilder0, boolean z) {
        stringBuilder0.append("{\n");
        g.b(this.left, "left", stringBuilder0);
        g.b(this.top, "top", stringBuilder0);
        g.b(this.right, "right", stringBuilder0);
        g.b(this.bottom, "bottom", stringBuilder0);
        g.a(this.pivotX, "pivotX", stringBuilder0);
        g.a(this.pivotY, "pivotY", stringBuilder0);
        g.a(this.rotationX, "rotationX", stringBuilder0);
        g.a(this.rotationY, "rotationY", stringBuilder0);
        g.a(this.rotationZ, "rotationZ", stringBuilder0);
        g.a(this.translationX, "translationX", stringBuilder0);
        g.a(this.translationY, "translationY", stringBuilder0);
        g.a(this.translationZ, "translationZ", stringBuilder0);
        g.a(this.scaleX, "scaleX", stringBuilder0);
        g.a(this.scaleY, "scaleY", stringBuilder0);
        g.a(this.alpha, "alpha", stringBuilder0);
        g.b(this.visibility, "visibility", stringBuilder0);
        g.a(this.interpolatedPos, "interpolatedPos", stringBuilder0);
        if(this.widget != null) {
            ConstraintAnchor.Type[] arr_constraintAnchor$Type = ConstraintAnchor.Type.values();
            for(int v = 0; v < arr_constraintAnchor$Type.length; ++v) {
                ConstraintAnchor.Type constraintAnchor$Type0 = arr_constraintAnchor$Type[v];
                n0.d d0 = this.widget.getAnchor(constraintAnchor$Type0);
                if(d0 != null && d0.mTarget != null) {
                    stringBuilder0.append("Anchor");
                    stringBuilder0.append(constraintAnchor$Type0.name());
                    stringBuilder0.append(": [\'");
                    String s = d0.mTarget.getOwner().stringId;
                    if(s == null) {
                        s = "#PARENT";
                    }
                    stringBuilder0.append(s);
                    stringBuilder0.append("\', \'");
                    stringBuilder0.append(d0.mTarget.getType().name());
                    stringBuilder0.append("\', \'");
                    stringBuilder0.append(d0.mMargin);
                    stringBuilder0.append("\'],\n");
                }
            }
        }
        if(z) {
            g.a(g.phone_orientation, "phone_orientation", stringBuilder0);
        }
        if(z) {
            g.a(g.phone_orientation, "phone_orientation", stringBuilder0);
        }
        HashMap hashMap0 = this.a;
        if(hashMap0.size() != 0) {
            stringBuilder0.append("custom : {\n");
            for(Object object0: hashMap0.keySet()) {
                b b0 = (b)hashMap0.get(((String)object0));
                stringBuilder0.append(((String)object0));
                stringBuilder0.append(": ");
                switch(b0.getType()) {
                    case 900: {
                        stringBuilder0.append(b0.getIntegerValue());
                        stringBuilder0.append(",\n");
                        break;
                    }
                    case 902: {
                        stringBuilder0.append("\'");
                        stringBuilder0.append(b.colorString(b0.getIntegerValue()));
                        stringBuilder0.append("\',\n");
                        break;
                    }
                    case 903: {
                        stringBuilder0.append("\'");
                        stringBuilder0.append(b0.getStringValue());
                        stringBuilder0.append("\',\n");
                        break;
                    }
                    case 904: {
                        stringBuilder0.append("\'");
                        stringBuilder0.append(b0.getBooleanValue());
                        stringBuilder0.append("\',\n");
                        break;
                    }
                    case 901: 
                    case 905: {
                        stringBuilder0.append(b0.getFloatValue());
                        stringBuilder0.append(",\n");
                    }
                }
            }
            stringBuilder0.append("}\n");
        }
        stringBuilder0.append("}\n");
        return stringBuilder0;
    }

    public void setCustomAttribute(String s, int v, float f) {
        HashMap hashMap0 = this.a;
        if(hashMap0.containsKey(s)) {
            ((b)hashMap0.get(s)).setFloatValue(f);
            return;
        }
        hashMap0.put(s, new b(s, v, f));
    }

    public void setCustomAttribute(String s, int v, int v1) {
        HashMap hashMap0 = this.a;
        if(hashMap0.containsKey(s)) {
            ((b)hashMap0.get(s)).setIntValue(v1);
            return;
        }
        hashMap0.put(s, new b(s, v, v1));
    }

    public void setCustomAttribute(String s, int v, String s1) {
        HashMap hashMap0 = this.a;
        if(hashMap0.containsKey(s)) {
            ((b)hashMap0.get(s)).setStringValue(s1);
            return;
        }
        hashMap0.put(s, new b(s, v, s1));
    }

    public void setCustomAttribute(String s, int v, boolean z) {
        HashMap hashMap0 = this.a;
        if(hashMap0.containsKey(s)) {
            ((b)hashMap0.get(s)).setBooleanValue(z);
            return;
        }
        hashMap0.put(s, new b(s, v, z));
    }

    public void setCustomValue(k0.a a0, float[] arr_f) {
    }

    public boolean setValue(String s, c c0) {
        s.getClass();
        switch(s) {
            case "alpha": {
                this.alpha = c0.getFloat();
                return true;
            }
            case "bottom": {
                this.bottom = c0.getInt();
                return true;
            }
            case "custom": {
                int v1 = ((androidx.constraintlayout.core.parser.g)c0).size();
                for(int v = 0; v < v1; ++v) {
                    c c1 = ((androidx.constraintlayout.core.parser.d)((androidx.constraintlayout.core.parser.g)c0).get(v)).getValue();
                    String s1 = c1.content();
                    if(s1.matches("#[0-9a-fA-F]+")) {
                        int v2 = Integer.parseInt(s1.substring(1), 16);
                        this.setCustomAttribute(this.name, 902, v2);
                    }
                    else if(c1 instanceof e) {
                        this.setCustomAttribute(this.name, 901, c1.getFloat());
                    }
                    else {
                        this.setCustomAttribute(this.name, 903, s1);
                    }
                }
                return true;
            }
            case "interpolatedPos": {
                this.interpolatedPos = c0.getFloat();
                return true;
            }
            case "left": {
                this.left = c0.getInt();
                return true;
            }
            case "phone_orientation": {
                g.phone_orientation = c0.getFloat();
                return true;
            }
            case "pivotX": {
                this.pivotX = c0.getFloat();
                return true;
            }
            case "pivotY": {
                this.pivotY = c0.getFloat();
                return true;
            }
            case "right": {
                this.right = c0.getInt();
                return true;
            }
            case "rotationX": {
                this.rotationX = c0.getFloat();
                return true;
            }
            case "rotationY": {
                this.rotationY = c0.getFloat();
                return true;
            }
            case "rotationZ": {
                this.rotationZ = c0.getFloat();
                return true;
            }
            case "scaleX": {
                this.scaleX = c0.getFloat();
                return true;
            }
            case "scaleY": {
                this.scaleY = c0.getFloat();
                return true;
            }
            case "top": {
                this.top = c0.getInt();
                return true;
            }
            case "translationX": {
                this.translationX = c0.getFloat();
                return true;
            }
            case "translationY": {
                this.translationY = c0.getFloat();
                return true;
            }
            case "translationZ": {
                this.translationZ = c0.getFloat();
                return true;
            }
            default: {
                return false;
            }
        }
    }

    public g update() {
        f f0 = this.widget;
        if(f0 != null) {
            this.left = f0.getLeft();
            this.top = this.widget.getTop();
            this.right = this.widget.getRight();
            this.bottom = this.widget.getBottom();
            this.updateAttributes(this.widget.frame);
        }
        return this;
    }

    public g update(f f0) {
        if(f0 == null) {
            return this;
        }
        this.widget = f0;
        this.update();
        return this;
    }

    public void updateAttributes(g g0) {
        if(g0 == null) {
            return;
        }
        this.pivotX = g0.pivotX;
        this.pivotY = g0.pivotY;
        this.rotationX = g0.rotationX;
        this.rotationY = g0.rotationY;
        this.rotationZ = g0.rotationZ;
        this.translationX = g0.translationX;
        this.translationY = g0.translationY;
        this.translationZ = g0.translationZ;
        this.scaleX = g0.scaleX;
        this.scaleY = g0.scaleY;
        this.alpha = g0.alpha;
        this.visibility = g0.visibility;
        HashMap hashMap0 = this.a;
        hashMap0.clear();
        for(Object object0: g0.a.values()) {
            hashMap0.put(((b)object0).getName(), ((b)object0).copy());
        }
    }

    public int width() {
        return Math.max(0, this.right - this.left);
    }
}


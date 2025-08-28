package androidx.compose.ui.graphics.vector;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.s;

public final class c {
    public String a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public List i;
    public List j;

    public c() {
        this(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0x3FF, null);
    }

    public c(String s, float f, float f1, float f2, float f3, float f4, float f5, float f6, List list0, List list1) {
        super();
        this.a = s;
        this.b = f;
        this.c = f1;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
        this.i = list0;
        this.j = list1;
    }

    public c(String s, float f, float f1, float f2, float f3, float f4, float f5, float f6, List list0, List list1, int v, s s1) {
        List list2 = (v & 0x100) == 0 ? list0 : K.getEmptyPath();
        List list3 = (v & 0x200) == 0 ? list1 : new ArrayList();
        this(((v & 1) == 0 ? s : ""), ((v & 2) == 0 ? f : 0.0f), ((v & 4) == 0 ? f1 : 0.0f), ((v & 8) == 0 ? f2 : 0.0f), ((v & 16) == 0 ? f3 : 1.0f), ((v & 0x20) == 0 ? f4 : 1.0f), ((v & 0x40) == 0 ? f5 : 0.0f), ((v & 0x80) == 0 ? f6 : 0.0f), list2, list3);
    }

    public final List getChildren() {
        return this.j;
    }

    public final List getClipPathData() {
        return this.i;
    }

    public final String getName() {
        return this.a;
    }

    public final float getPivotX() {
        return this.c;
    }

    public final float getPivotY() {
        return this.d;
    }

    public final float getRotate() {
        return this.b;
    }

    public final float getScaleX() {
        return this.e;
    }

    public final float getScaleY() {
        return this.f;
    }

    public final float getTranslationX() {
        return this.g;
    }

    public final float getTranslationY() {
        return this.h;
    }

    public final void setChildren(List list0) {
        this.j = list0;
    }

    public final void setClipPathData(List list0) {
        this.i = list0;
    }

    public final void setName(String s) {
        this.a = s;
    }

    public final void setPivotX(float f) {
        this.c = f;
    }

    public final void setPivotY(float f) {
        this.d = f;
    }

    public final void setRotate(float f) {
        this.b = f;
    }

    public final void setScaleX(float f) {
        this.e = f;
    }

    public final void setScaleY(float f) {
        this.f = f;
    }

    public final void setTranslationX(float f) {
        this.g = f;
    }

    public final void setTranslationY(float f) {
        this.h = f;
    }
}


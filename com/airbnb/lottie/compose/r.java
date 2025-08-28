package com.airbnb.lottie.compose;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Typeface;
import com.airbnb.lottie.C;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import x2.d;

public final class r {
    public static final int $stable = 8;
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;
    public final List g;
    public final List h;
    public final List i;
    public final List j;

    public r(List list0) {
        A.checkNotNullParameter(list0, "properties");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(((LottieDynamicProperty)object0).getProperty$lottie_compose_release() instanceof Integer) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = new ArrayList();
        for(Object object1: list0) {
            if(((LottieDynamicProperty)object1).getProperty$lottie_compose_release() instanceof PointF) {
                arrayList1.add(object1);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for(Object object2: list0) {
            if(((LottieDynamicProperty)object2).getProperty$lottie_compose_release() instanceof Float) {
                arrayList2.add(object2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for(Object object3: list0) {
            if(((LottieDynamicProperty)object3).getProperty$lottie_compose_release() instanceof d) {
                arrayList3.add(object3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for(Object object4: list0) {
            if(((LottieDynamicProperty)object4).getProperty$lottie_compose_release() instanceof ColorFilter) {
                arrayList4.add(object4);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for(Object object5: list0) {
            if(((LottieDynamicProperty)object5).getProperty$lottie_compose_release() instanceof Object[]) {
                arrayList5.add(object5);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for(Object object6: list0) {
            if(((LottieDynamicProperty)object6).getProperty$lottie_compose_release() instanceof Typeface) {
                arrayList6.add(object6);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        for(Object object7: list0) {
            if(((LottieDynamicProperty)object7).getProperty$lottie_compose_release() instanceof Bitmap) {
                arrayList7.add(object7);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for(Object object8: list0) {
            if(((LottieDynamicProperty)object8).getProperty$lottie_compose_release() instanceof CharSequence) {
                arrayList8.add(object8);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        for(Object object9: list0) {
            if(((LottieDynamicProperty)object9).getProperty$lottie_compose_release() instanceof Path) {
                arrayList9.add(object9);
            }
        }
        this(arrayList0, arrayList1, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7, arrayList8, arrayList9);
    }

    public r(List list0, List list1, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9) {
        A.checkNotNullParameter(list0, "intProperties");
        A.checkNotNullParameter(list1, "pointFProperties");
        A.checkNotNullParameter(list2, "floatProperties");
        A.checkNotNullParameter(list3, "scaleProperties");
        A.checkNotNullParameter(list4, "colorFilterProperties");
        A.checkNotNullParameter(list5, "intArrayProperties");
        A.checkNotNullParameter(list6, "typefaceProperties");
        A.checkNotNullParameter(list7, "bitmapProperties");
        A.checkNotNullParameter(list8, "charSequenceProperties");
        A.checkNotNullParameter(list9, "pathProperties");
        super();
        this.a = list0;
        this.b = list1;
        this.c = list2;
        this.d = list3;
        this.e = list4;
        this.f = list5;
        this.g = list6;
        this.h = list7;
        this.i = list8;
        this.j = list9;
    }

    public final void addTo$lottie_compose_release(C c0) {
        A.checkNotNullParameter(c0, "drawable");
        for(Object object0: this.a) {
            c0.addValueCallback(((LottieDynamicProperty)object0).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object0).getProperty$lottie_compose_release(), LottieDynamicPropertiesKt.access$toValueCallback(((LottieDynamicProperty)object0).getCallback$lottie_compose_release()));
        }
        for(Object object1: this.b) {
            c0.addValueCallback(((LottieDynamicProperty)object1).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object1).getProperty$lottie_compose_release(), LottieDynamicPropertiesKt.access$toValueCallback(((LottieDynamicProperty)object1).getCallback$lottie_compose_release()));
        }
        for(Object object2: this.c) {
            c0.addValueCallback(((LottieDynamicProperty)object2).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object2).getProperty$lottie_compose_release(), LottieDynamicPropertiesKt.access$toValueCallback(((LottieDynamicProperty)object2).getCallback$lottie_compose_release()));
        }
        for(Object object3: this.d) {
            c0.addValueCallback(((LottieDynamicProperty)object3).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object3).getProperty$lottie_compose_release(), LottieDynamicPropertiesKt.access$toValueCallback(((LottieDynamicProperty)object3).getCallback$lottie_compose_release()));
        }
        for(Object object4: this.e) {
            c0.addValueCallback(((LottieDynamicProperty)object4).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object4).getProperty$lottie_compose_release(), LottieDynamicPropertiesKt.access$toValueCallback(((LottieDynamicProperty)object4).getCallback$lottie_compose_release()));
        }
        for(Object object5: this.f) {
            c0.addValueCallback(((LottieDynamicProperty)object5).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object5).getProperty$lottie_compose_release(), LottieDynamicPropertiesKt.access$toValueCallback(((LottieDynamicProperty)object5).getCallback$lottie_compose_release()));
        }
        for(Object object6: this.g) {
            c0.addValueCallback(((LottieDynamicProperty)object6).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object6).getProperty$lottie_compose_release(), LottieDynamicPropertiesKt.access$toValueCallback(((LottieDynamicProperty)object6).getCallback$lottie_compose_release()));
        }
        for(Object object7: this.h) {
            c0.addValueCallback(((LottieDynamicProperty)object7).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object7).getProperty$lottie_compose_release(), LottieDynamicPropertiesKt.access$toValueCallback(((LottieDynamicProperty)object7).getCallback$lottie_compose_release()));
        }
        for(Object object8: this.i) {
            c0.addValueCallback(((LottieDynamicProperty)object8).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object8).getProperty$lottie_compose_release(), LottieDynamicPropertiesKt.access$toValueCallback(((LottieDynamicProperty)object8).getCallback$lottie_compose_release()));
        }
        for(Object object9: this.j) {
            c0.addValueCallback(((LottieDynamicProperty)object9).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object9).getProperty$lottie_compose_release(), LottieDynamicPropertiesKt.access$toValueCallback(((LottieDynamicProperty)object9).getCallback$lottie_compose_release()));
        }
    }

    public final void removeFrom$lottie_compose_release(C c0) {
        A.checkNotNullParameter(c0, "drawable");
        for(Object object0: this.a) {
            c0.addValueCallback(((LottieDynamicProperty)object0).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object0).getProperty$lottie_compose_release(), null);
        }
        for(Object object1: this.b) {
            c0.addValueCallback(((LottieDynamicProperty)object1).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object1).getProperty$lottie_compose_release(), null);
        }
        for(Object object2: this.c) {
            c0.addValueCallback(((LottieDynamicProperty)object2).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object2).getProperty$lottie_compose_release(), null);
        }
        for(Object object3: this.d) {
            c0.addValueCallback(((LottieDynamicProperty)object3).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object3).getProperty$lottie_compose_release(), null);
        }
        for(Object object4: this.e) {
            c0.addValueCallback(((LottieDynamicProperty)object4).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object4).getProperty$lottie_compose_release(), null);
        }
        for(Object object5: this.f) {
            c0.addValueCallback(((LottieDynamicProperty)object5).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object5).getProperty$lottie_compose_release(), null);
        }
        for(Object object6: this.g) {
            c0.addValueCallback(((LottieDynamicProperty)object6).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object6).getProperty$lottie_compose_release(), null);
        }
        for(Object object7: this.h) {
            c0.addValueCallback(((LottieDynamicProperty)object7).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object7).getProperty$lottie_compose_release(), null);
        }
        for(Object object8: this.i) {
            c0.addValueCallback(((LottieDynamicProperty)object8).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object8).getProperty$lottie_compose_release(), null);
        }
        for(Object object9: this.j) {
            c0.addValueCallback(((LottieDynamicProperty)object9).getKeyPath$lottie_compose_release(), ((LottieDynamicProperty)object9).getProperty$lottie_compose_release(), null);
        }
    }
}


package com.airbnb.lottie.compose;

import U7.l;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import java.util.Arrays;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import q2.e;
import x2.b;

public abstract class LottieDynamicPropertiesKt {
    public static final l access$rememberLottieDynamicProperty$lambda$4(a2 a20) {
        return (l)a20.getValue();
    }

    public static final s access$toValueCallback(l l0) {
        return new s(l0);
    }

    public static final r rememberLottieDynamicProperties(LottieDynamicProperty[] arr_lottieDynamicProperty, o o0, int v) {
        A.checkNotNullParameter(arr_lottieDynamicProperty, "properties");
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0xE86C0321);
        int v1 = Arrays.hashCode(arr_lottieDynamicProperty);
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0x20DF0A1);
        boolean z = ((androidx.compose.runtime.s)o0).changed(v1);
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new r(b0.toList(arr_lottieDynamicProperty));
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        return (r)object0;
    }

    public static final LottieDynamicProperty rememberLottieDynamicProperty(Object object0, Object object1, String[] arr_s, o o0, int v) {
        A.checkNotNullParameter(arr_s, "keyPath");
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0x956531F5);
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0x602B3379);
        boolean z = ((androidx.compose.runtime.s)o0).changed(arr_s);
        Object object2 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(z || object2 == o.Companion.getEmpty()) {
            object2 = new e(((String[])Arrays.copyOf(arr_s, arr_s.length)));
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object2);
        }
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0x602B33AC);
        boolean z1 = ((androidx.compose.runtime.s)o0).changed(((e)object2));
        int v1 = 0;
        boolean z2 = (v & 14 ^ 6) > 4 && ((androidx.compose.runtime.s)o0).changed(object0) || (v & 6) == 4;
        if((v & 0x70 ^ 0x30) > 0x20 && ((androidx.compose.runtime.s)o0).changed(object1) || (v & 0x30) == 0x20) {
            v1 = 1;
        }
        Object object3 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((z1 | z2 | v1) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new LottieDynamicProperty(object0, ((e)object2), object1);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object3);
        }
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        return (LottieDynamicProperty)object3;
    }

    public static final LottieDynamicProperty rememberLottieDynamicProperty(Object object0, String[] arr_s, l l0, o o0, int v) {
        A.checkNotNullParameter(arr_s, "keyPath");
        A.checkNotNullParameter(l0, "callback");
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0x4F63241A);
        int v1 = Arrays.hashCode(arr_s);
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0x602B37C5);
        boolean z = ((androidx.compose.runtime.s)o0).changed(v1);
        Object object1 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(z || object1 == o.Companion.getEmpty()) {
            object1 = new e(((String[])Arrays.copyOf(arr_s, arr_s.length)));
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object1);
        }
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        a2 a20 = N1.rememberUpdatedState(l0, ((androidx.compose.runtime.s)o0), v >> 6 & 14);
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0x602B3842);
        boolean z1 = ((androidx.compose.runtime.s)o0).changed(((e)object1));
        boolean z2 = (v & 14 ^ 6) > 4 && ((androidx.compose.runtime.s)o0).changed(object0) || (v & 6) == 4;
        Object object2 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((z1 | z2) != 0 || object2 == o.Companion.getEmpty()) {
            object2 = new LottieDynamicProperty(object0, ((e)object1), new l(a20) {
                final a2 $callbackState$delegate;

                {
                    this.$callbackState$delegate = a20;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((b)object0));
                }

                public final Object invoke(b b0) {
                    A.checkNotNullParameter(b0, "it");
                    return LottieDynamicPropertiesKt.access$rememberLottieDynamicProperty$lambda$4(this.$callbackState$delegate).invoke(b0);
                }
            });
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object2);
        }
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        return (LottieDynamicProperty)object2;
    }
}


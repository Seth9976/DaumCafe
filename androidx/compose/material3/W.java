package androidx.compose.material3;

import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.b;
import androidx.compose.foundation.interaction.f;
import androidx.compose.foundation.interaction.i;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.m;
import androidx.compose.foundation.interaction.r;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import g0.j;
import kotlin.collections.s0;
import kotlin.jvm.internal.s;

public final class w {
    public static final int $stable;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public w(float f, float f1, float f2, float f3, float f4, float f5, s s0) {
        super();
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
    }

    public static final float access$getDraggedElevation$p(w w0) {
        return w0.e;
    }

    public static final float access$getFocusedElevation$p(w w0) {
        return w0.c;
    }

    public static final float access$getHoveredElevation$p(w w0) {
        return w0.d;
    }

    public static final float access$getPressedElevation$p(w w0) {
        return w0.b;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || !(object0 instanceof w) || !j.equals-impl0(this.a, ((w)object0).a)) {
            return false;
        }
        if(!j.equals-impl0(this.b, ((w)object0).b)) {
            return false;
        }
        if(!j.equals-impl0(this.c, ((w)object0).c)) {
            return false;
        }
        return j.equals-impl0(this.d, ((w)object0).d) ? j.equals-impl0(this.f, ((w)object0).f) : false;
    }

    @Override
    public int hashCode() {
        return j.hashCode-impl(this.f) + j0.b(this.d, j0.b(this.c, j0.b(this.b, j.hashCode-impl(this.a) * 0x1F, 0x1F), 0x1F), 0x1F);
    }

    public final a2 shadowElevation$material3_release(boolean z, m m0, o o0, int v) {
        androidx.compose.runtime.s s0 = (androidx.compose.runtime.s)o0;
        s0.startReplaceGroup(0x96E3690B);
        s0.startReplaceGroup(-734838460);
        float f = this.a;
        if(m0 == null) {
            Object object0 = s0.rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = S1.mutableStateOf$default(j.box-impl(f), null, 2, null);
                s0.updateRememberedValue(object0);
            }
            s0.endReplaceGroup();
            s0.endReplaceGroup();
            return (D0)object0;
        }
        s0.endReplaceGroup();
        Object object1 = s0.rememberedValue();
        n n0 = o.Companion;
        if(object1 == n0.getEmpty()) {
            object1 = N1.mutableStateListOf();
            s0.updateRememberedValue(object1);
        }
        int v1 = 1;
        boolean z1 = (v & 0x70 ^ 0x30) > 0x20 && s0.changed(m0) || (v & 0x30) == 0x20;
        Object object2 = s0.rememberedValue();
        if(z1 || object2 == n0.getEmpty()) {
            object2 = new CardElevation.animateElevation.1.1(m0, ((SnapshotStateList)object1), null);
            s0.updateRememberedValue(object2);
        }
        EffectsKt.LaunchedEffect(m0, ((p)object2), s0, (v & 0x3FE) >> 3 & 14);
        Object object3 = s0.lastOrNull(((SnapshotStateList)object1));
        if(!z) {
            f = this.f;
        }
        else if(((l)object3) instanceof r) {
            f = this.b;
        }
        else if(((l)object3) instanceof i) {
            f = this.d;
        }
        else if(((l)object3) instanceof f) {
            f = this.c;
        }
        else if(((l)object3) instanceof b) {
            f = this.e;
        }
        Object object4 = s0.rememberedValue();
        if(object4 == n0.getEmpty()) {
            object4 = new Animatable(j.box-impl(f), H0.getVectorConverter(j.Companion), null, null, 12, null);
            s0.updateRememberedValue(object4);
        }
        j j0 = j.box-impl(f);
        boolean z2 = s0.changedInstance(((Animatable)object4));
        boolean z3 = s0.changed(f);
        int v2 = ((v & 14 ^ 6) <= 4 || !s0.changed(z)) && (v & 6) != 4 ? 0 : 1;
        if(((v & 0x380 ^ 0x180) <= 0x100 || !s0.changed(this)) && (v & 0x180) != 0x100) {
            v1 = 0;
        }
        boolean z4 = s0.changedInstance(((l)object3));
        Object object5 = s0.rememberedValue();
        if((z2 | z3 | v2 | v1 | z4) != 0 || object5 == n0.getEmpty()) {
            CardElevation.animateElevation.2.1 cardElevation$animateElevation$2$10 = new CardElevation.animateElevation.2.1(((Animatable)object4), f, z, this, ((l)object3), null);
            s0.updateRememberedValue(cardElevation$animateElevation$2$10);
            object5 = cardElevation$animateElevation$2$10;
        }
        EffectsKt.LaunchedEffect(j0, ((p)object5), s0, 0);
        s0.endReplaceGroup();
        return ((Animatable)object4).asState();
    }
}


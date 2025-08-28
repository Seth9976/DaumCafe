package androidx.compose.material3;

import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.f;
import androidx.compose.foundation.interaction.i;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.m;
import androidx.compose.foundation.interaction.r;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import g0.j;
import kotlin.collections.s0;
import kotlin.jvm.internal.s;

public final class q {
    public static final int $stable;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public q(float f, float f1, float f2, float f3, float f4, s s0) {
        super();
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    public static final float access$getFocusedElevation$p(q q0) {
        return q0.c;
    }

    public static final float access$getHoveredElevation$p(q q0) {
        return q0.d;
    }

    public static final float access$getPressedElevation$p(q q0) {
        return q0.b;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || !(object0 instanceof q) || !j.equals-impl0(this.a, ((q)object0).a)) {
            return false;
        }
        if(!j.equals-impl0(this.b, ((q)object0).b)) {
            return false;
        }
        if(!j.equals-impl0(this.c, ((q)object0).c)) {
            return false;
        }
        return j.equals-impl0(this.d, ((q)object0).d) ? j.equals-impl0(this.e, ((q)object0).e) : false;
    }

    @Override
    public int hashCode() {
        return j.hashCode-impl(this.e) + j0.b(this.d, j0.b(this.c, j0.b(this.b, j.hashCode-impl(this.a) * 0x1F, 0x1F), 0x1F), 0x1F);
    }

    public final a2 shadowElevation$material3_release(boolean z, m m0, o o0, int v) {
        float f;
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = N1.mutableStateListOf();
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        int v1 = 1;
        boolean z1 = (v & 0x70 ^ 0x30) > 0x20 && ((androidx.compose.runtime.s)o0).changed(m0) || (v & 0x30) == 0x20;
        Object object1 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(z1 || object1 == n0.getEmpty()) {
            object1 = new ButtonElevation.animateElevation.1.1(m0, ((SnapshotStateList)object0), null);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object1);
        }
        EffectsKt.LaunchedEffect(m0, ((p)object1), ((androidx.compose.runtime.s)o0), (v & 0x3FE) >> 3 & 14);
        Object object2 = s0.lastOrNull(((SnapshotStateList)object0));
        if(!z) {
            f = this.e;
        }
        else if(((l)object2) instanceof r) {
            f = this.b;
        }
        else if(((l)object2) instanceof i) {
            f = this.d;
        }
        else {
            f = ((l)object2) instanceof f ? this.c : this.a;
        }
        Object object3 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(object3 == n0.getEmpty()) {
            object3 = new Animatable(j.box-impl(f), H0.getVectorConverter(j.Companion), null, null, 12, null);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object3);
        }
        j j0 = j.box-impl(f);
        boolean z2 = ((androidx.compose.runtime.s)o0).changedInstance(((Animatable)object3));
        boolean z3 = ((androidx.compose.runtime.s)o0).changed(f);
        int v2 = ((v & 14 ^ 6) <= 4 || !((androidx.compose.runtime.s)o0).changed(z)) && (v & 6) != 4 ? 0 : 1;
        if(((v & 0x380 ^ 0x180) <= 0x100 || !((androidx.compose.runtime.s)o0).changed(this)) && (v & 0x180) != 0x100) {
            v1 = 0;
        }
        boolean z4 = ((androidx.compose.runtime.s)o0).changedInstance(((l)object2));
        Object object4 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((z2 | z3 | v2 | v1 | z4) != 0 || object4 == n0.getEmpty()) {
            ButtonElevation.animateElevation.2.1 buttonElevation$animateElevation$2$10 = new ButtonElevation.animateElevation.2.1(((Animatable)object3), f, z, this, ((l)object2), null);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(buttonElevation$animateElevation$2$10);
            object4 = buttonElevation$animateElevation$2$10;
        }
        EffectsKt.LaunchedEffect(j0, ((p)object4), ((androidx.compose.runtime.s)o0), 0);
        return ((Animatable)object3).asState();
    }
}


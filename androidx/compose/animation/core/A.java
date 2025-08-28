package androidx.compose.animation.core;

import kotlin.jvm.internal.u;

public abstract class a {
    public static final i a;
    public static final j b;
    public static final k c;
    public static final l d;
    public static final i e;
    public static final j f;
    public static final k g;
    public static final l h;

    static {
        a.a = n.AnimationVector(Infinityf);
        a.b = n.AnimationVector(Infinityf, Infinityf);
        a.c = n.AnimationVector(Infinityf, Infinityf, Infinityf);
        a.d = n.AnimationVector(Infinityf, Infinityf, Infinityf, Infinityf);
        a.e = n.AnimationVector(-Infinityf);
        a.f = n.AnimationVector(-Infinityf, -Infinityf);
        a.g = n.AnimationVector(-Infinityf, -Infinityf, -Infinityf);
        a.h = n.AnimationVector(-Infinityf, -Infinityf, -Infinityf, -Infinityf);
    }

    public static final Animatable Animatable(float f, float f1) {
        return new Animatable(f, H0.getVectorConverter(u.INSTANCE), f1, null, 8, null);
    }

    public static Animatable Animatable$default(float f, float f1, int v, Object object0) {
        if((v & 2) != 0) {
            f1 = 0.01f;
        }
        return a.Animatable(f, f1);
    }

    public static final i access$getNegativeInfinityBounds1D$p() {
        return a.e;
    }

    public static final j access$getNegativeInfinityBounds2D$p() {
        return a.f;
    }

    public static final k access$getNegativeInfinityBounds3D$p() {
        return a.g;
    }

    public static final l access$getNegativeInfinityBounds4D$p() {
        return a.h;
    }

    public static final i access$getPositiveInfinityBounds1D$p() {
        return a.a;
    }

    public static final j access$getPositiveInfinityBounds2D$p() {
        return a.b;
    }

    public static final k access$getPositiveInfinityBounds3D$p() {
        return a.c;
    }

    public static final l access$getPositiveInfinityBounds4D$p() {
        return a.d;
    }
}


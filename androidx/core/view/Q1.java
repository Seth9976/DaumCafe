package androidx.core.view;

import android.graphics.Insets;
import android.os.CancellationSignal;
import android.view.WindowInsets.Builder;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation.Bounds;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;

public abstract class q1 {
    public static void A(WindowInsetsController windowInsetsController0) {
        windowInsetsController0.setSystemBarsAppearance(0, 0);
    }

    public static int B() {
        return 0x20;
    }

    public static int C() {
        return 0x40;
    }

    public static int D() {
        return 0x80;
    }

    public static int b() {
        return 1;
    }

    public static int c(WindowInsetsController windowInsetsController0) {
        return windowInsetsController0.getSystemBarsAppearance();
    }

    public static Insets d(WindowInsets windowInsets0, int v) {
        return windowInsets0.getInsetsIgnoringVisibility(v);
    }

    public static WindowInsets f() {
        return WindowInsets.CONSUMED;
    }

    public static WindowInsetsAnimation.Bounds g(Insets insets0, Insets insets1) {
        return new WindowInsetsAnimation.Bounds(insets0, insets1);
    }

    public static WindowInsetsAnimation h(Object object0) {
        return (WindowInsetsAnimation)object0;
    }

    public static void k(WindowInsets.Builder windowInsets$Builder0, int v, Insets insets0) {
        windowInsets$Builder0.setInsets(v, insets0);
    }

    public static void l(WindowInsets.Builder windowInsets$Builder0, int v, boolean z) {
        windowInsets$Builder0.setVisible(v, z);
    }

    public static void m(WindowInsetsController windowInsetsController0) {
        windowInsetsController0.setSystemBarsAppearance(0, 8);
    }

    public static void n(WindowInsetsController windowInsetsController0, int v) {
        windowInsetsController0.setSystemBarsBehavior(v);
    }

    public static void o(WindowInsetsController windowInsetsController0, int v, long v1, Interpolator interpolator0, CancellationSignal cancellationSignal0, O1 o10) {
        windowInsetsController0.controlWindowInsetsAnimation(v, v1, interpolator0, cancellationSignal0, o10);
    }

    public static void p(WindowInsetsController windowInsetsController0, i0 i00) {
        windowInsetsController0.addOnControllableInsetsChangedListener(i00);
    }

    public static boolean q(WindowInsets windowInsets0, int v) {
        return windowInsets0.isVisible(v);
    }

    public static int s() {
        return 2;
    }

    public static void v(WindowInsets.Builder windowInsets$Builder0, int v, Insets insets0) {
        windowInsets$Builder0.setInsetsIgnoringVisibility(v, insets0);
    }

    public static void w(WindowInsetsController windowInsetsController0) {
        windowInsetsController0.setSystemBarsAppearance(16, 16);
    }

    public static int x() {
        return 4;
    }

    public static void y(WindowInsetsController windowInsetsController0) {
        windowInsetsController0.setSystemBarsAppearance(0, 16);
    }

    public static int z() {
        return 16;
    }
}


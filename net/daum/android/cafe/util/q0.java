package net.daum.android.cafe.util;

import android.os.Build.VERSION;

public abstract class q0 {
    public static boolean isBelowTiramisu() {
        return Build.VERSION.SDK_INT < 33;
    }

    public static boolean isQOrAbove() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static boolean isROrAbove() [...] // Inlined contents

    public static boolean isTiramisuOrAbove() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public static boolean isUOrAbove() {
        return Build.VERSION.SDK_INT >= 34;
    }
}


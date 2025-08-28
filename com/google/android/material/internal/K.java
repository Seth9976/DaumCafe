package com.google.android.material.internal;

import android.view.Window;
import androidx.core.view.i1;
import d5.b;

public abstract class k {
    public static void applyEdgeToEdge(Window window0, boolean z) {
        k.applyEdgeToEdge(window0, z, null, null);
    }

    public static void applyEdgeToEdge(Window window0, boolean z, Integer integer0, Integer integer1) {
        boolean z1 = false;
        boolean z2 = integer0 == null || ((int)integer0) == 0;
        boolean z3 = integer1 == null || ((int)integer1) == 0;
        if(z2 || z3) {
            int v = b.getColor(window0.getContext(), 0x1010031, 0xFF000000);
            if(z2) {
                integer0 = v;
            }
            if(z3) {
                integer1 = v;
            }
        }
        i1.setDecorFitsSystemWindows(window0, !z);
        int v1 = z ? 0 : b.getColor(window0.getContext(), 0x1010451, 0xFF000000);
        int v2 = z ? 0 : b.getColor(window0.getContext(), 0x1010452, 0xFF000000);
        window0.setStatusBarColor(v1);
        window0.setNavigationBarColor(v2);
        boolean z4 = b.isColorLight(((int)integer0));
        k.setLightStatusBar(window0, b.isColorLight(v1) || v1 == 0 && z4);
        boolean z5 = b.isColorLight(((int)integer1));
        if(b.isColorLight(v2) || v2 == 0 && z5) {
            z1 = true;
        }
        k.setLightNavigationBar(window0, z1);
    }

    public static void setLightNavigationBar(Window window0, boolean z) {
        i1.getInsetsController(window0, window0.getDecorView()).setAppearanceLightNavigationBars(z);
    }

    public static void setLightStatusBar(Window window0, boolean z) {
        i1.getInsetsController(window0, window0.getDecorView()).setAppearanceLightStatusBars(z);
    }
}


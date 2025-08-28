package y4;

import android.os.Build.VERSION;
import androidx.core.os.b;

public abstract class m {
    public static boolean isAtLeastHoneycomb() {
        return true;
    }

    public static boolean isAtLeastHoneycombMR1() {
        return true;
    }

    public static boolean isAtLeastIceCreamSandwich() [...] // Inlined contents

    public static boolean isAtLeastIceCreamSandwichMR1() {
        return true;
    }

    public static boolean isAtLeastJellyBean() [...] // Inlined contents

    public static boolean isAtLeastJellyBeanMR1() {
        return true;
    }

    public static boolean isAtLeastJellyBeanMR2() [...] // Inlined contents

    public static boolean isAtLeastKitKat() [...] // Inlined contents

    public static boolean isAtLeastKitKatWatch() [...] // Inlined contents

    public static boolean isAtLeastLollipop() [...] // Inlined contents

    public static boolean isAtLeastLollipopMR1() {
        return true;
    }

    public static boolean isAtLeastM() {
        return true;
    }

    public static boolean isAtLeastN() [...] // Inlined contents

    public static boolean isAtLeastO() [...] // Inlined contents

    public static boolean isAtLeastP() [...] // Inlined contents

    public static boolean isAtLeastQ() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static boolean isAtLeastR() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static boolean isAtLeastS() {
        return Build.VERSION.SDK_INT >= 0x1F;
    }

    public static boolean isAtLeastSv2() {
        return Build.VERSION.SDK_INT >= 0x20;
    }

    public static boolean isAtLeastT() {
        return Build.VERSION.SDK_INT >= 33 || Build.VERSION.CODENAME.charAt(0) == 84;
    }

    public static boolean isAtLeastU() {
        return m.isAtLeastT() ? b.isAtLeastU() : false;
    }
}


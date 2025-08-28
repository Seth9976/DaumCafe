package W1;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.z;

public abstract class s {
    public static final String a;

    static {
        s.a = z.tagWithPrefix("PackageManagerHelper");
    }

    public static boolean isComponentExplicitlyEnabled(Context context0, Class class0) {
        int v = context0.getPackageManager().getComponentEnabledSetting(new ComponentName(context0, class0.getName()));
        return v != 0 && v == 1;
    }

    public static boolean isComponentExplicitlyEnabled(Context context0, String s) {
        return context0.getPackageManager().getComponentEnabledSetting(new ComponentName(context0, s)) == 1;
    }

    public static void setComponentEnabled(Context context0, Class class0, boolean z) {
        String s1;
        String s = "disabled";
        try {
            s1 = s.a;
            int v = context0.getPackageManager().getComponentEnabledSetting(new ComponentName(context0, class0.getName()));
            if(z == (v != 0 && v == 1)) {
                z.get().debug(s1, "Skipping component enablement for " + class0.getName());
                return;
            }
            context0.getPackageManager().setComponentEnabledSetting(new ComponentName(context0, class0.getName()), (z ? 1 : 2), 1);
            z.get().debug(s1, class0.getName() + " " + (z ? "enabled" : "disabled"));
            return;
        }
        catch(Exception exception0) {
        }
        z z1 = z.get();
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(class0.getName());
        stringBuilder0.append("could not be ");
        if(z) {
            s = "enabled";
        }
        stringBuilder0.append(s);
        z1.debug(s1, stringBuilder0.toString(), exception0);
    }
}


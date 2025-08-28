package r;

import android.widget.TextView;

public abstract class i0 {
    public static int a(TextView textView0) {
        return textView0.getAutoSizeStepGranularity();
    }

    public static void b(TextView textView0, int v, int v1, int v2, int v3) {
        textView0.setAutoSizeTextTypeUniformWithConfiguration(v, v1, v2, v3);
    }

    public static void c(TextView textView0, int[] arr_v, int v) {
        textView0.setAutoSizeTextTypeUniformWithPresetSizes(arr_v, v);
    }

    public static boolean d(TextView textView0, String s) {
        return textView0.setFontVariationSettings(s);
    }
}


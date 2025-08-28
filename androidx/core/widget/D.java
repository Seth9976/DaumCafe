package androidx.core.widget;

public interface d {
    @Deprecated
    public static final boolean PLATFORM_SUPPORTS_AUTOSIZE;

    static {
        d.PLATFORM_SUPPORTS_AUTOSIZE = true;
    }

    int getAutoSizeMaxTextSize();

    int getAutoSizeMinTextSize();

    int getAutoSizeStepGranularity();

    int[] getAutoSizeTextAvailableSizes();

    int getAutoSizeTextType();

    void setAutoSizeTextTypeUniformWithConfiguration(int arg1, int arg2, int arg3, int arg4);

    void setAutoSizeTextTypeUniformWithPresetSizes(int[] arg1, int arg2);

    void setAutoSizeTextTypeWithDefaults(int arg1);
}


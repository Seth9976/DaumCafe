package r;

import android.view.textclassifier.TextClassifier;

public interface l0 {
    int getAutoSizeMaxTextSize();

    int getAutoSizeMinTextSize();

    int getAutoSizeStepGranularity();

    int[] getAutoSizeTextAvailableSizes();

    int getAutoSizeTextType();

    TextClassifier getTextClassifier();

    void setAutoSizeTextTypeUniformWithConfiguration(int arg1, int arg2, int arg3, int arg4);

    void setAutoSizeTextTypeUniformWithPresetSizes(int[] arg1, int arg2);

    void setAutoSizeTextTypeWithDefaults(int arg1);

    void setFirstBaselineToTopHeight(int arg1);

    void setLastBaselineToBottomHeight(int arg1);

    void setLineHeight(int arg1, float arg2);

    void setTextClassifier(TextClassifier arg1);
}


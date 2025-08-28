package r;

import android.view.textclassifier.TextClassifier;
import androidx.appcompat.widget.AppCompatTextView;

public abstract class m0 implements l0 {
    public final AppCompatTextView a;

    public m0(AppCompatTextView appCompatTextView0) {
        super();
        this.a = appCompatTextView0;
    }

    @Override  // r.l0
    public int getAutoSizeMaxTextSize() {
        return this.a.super.getAutoSizeMaxTextSize();
    }

    @Override  // r.l0
    public int getAutoSizeMinTextSize() {
        return this.a.super.getAutoSizeMinTextSize();
    }

    @Override  // r.l0
    public int getAutoSizeStepGranularity() {
        return this.a.super.getAutoSizeStepGranularity();
    }

    @Override  // r.l0
    public int[] getAutoSizeTextAvailableSizes() {
        return this.a.super.getAutoSizeTextAvailableSizes();
    }

    @Override  // r.l0
    public int getAutoSizeTextType() {
        return this.a.super.getAutoSizeTextType();
    }

    @Override  // r.l0
    public TextClassifier getTextClassifier() {
        return this.a.super.getTextClassifier();
    }

    @Override  // r.l0
    public void setAutoSizeTextTypeUniformWithConfiguration(int v, int v1, int v2, int v3) {
        this.a.super.setAutoSizeTextTypeUniformWithConfiguration(v, v1, v2, v3);
    }

    @Override  // r.l0
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] arr_v, int v) {
        this.a.super.setAutoSizeTextTypeUniformWithPresetSizes(arr_v, v);
    }

    @Override  // r.l0
    public void setAutoSizeTextTypeWithDefaults(int v) {
        this.a.super.setAutoSizeTextTypeWithDefaults(v);
    }

    @Override  // r.l0
    public void setFirstBaselineToTopHeight(int v) {
    }

    @Override  // r.l0
    public void setLastBaselineToBottomHeight(int v) {
    }

    @Override  // r.l0
    public void setLineHeight(int v, float f) {
    }

    @Override  // r.l0
    public void setTextClassifier(TextClassifier textClassifier0) {
        this.a.super.setTextClassifier(textClassifier0);
    }
}


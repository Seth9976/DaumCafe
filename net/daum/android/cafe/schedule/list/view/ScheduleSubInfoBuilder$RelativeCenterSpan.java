package net.daum.android.cafe.schedule.list.view;

import android.text.TextPaint;
import android.text.style.RelativeSizeSpan;

class ScheduleSubInfoBuilder.RelativeCenterSpan extends RelativeSizeSpan {
    public final float b;

    public ScheduleSubInfoBuilder.RelativeCenterSpan(float f, float f1) {
        super(f);
        this.b = f1;
    }

    @Override  // android.text.style.RelativeSizeSpan
    public void updateDrawState(TextPaint textPaint0) {
        textPaint0.baselineShift += (int)(textPaint0.ascent() * this.b);
        super.updateDrawState(textPaint0);
    }

    @Override  // android.text.style.RelativeSizeSpan
    public void updateMeasureState(TextPaint textPaint0) {
        textPaint0.baselineShift += (int)(textPaint0.ascent() * this.b);
        super.updateMeasureState(textPaint0);
    }
}


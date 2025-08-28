package b0;

import android.os.Build.VERSION;
import android.text.StaticLayout.Builder;
import android.text.StaticLayout;

public final class v implements A {
    public v() {
        super();
    }

    @Override  // b0.A
    public StaticLayout create(B b0) {
        StaticLayout.Builder staticLayout$Builder0 = StaticLayout.Builder.obtain(b0.getText(), b0.getStart(), b0.getEnd(), b0.getPaint(), b0.getWidth());
        staticLayout$Builder0.setTextDirection(b0.getTextDir());
        staticLayout$Builder0.setAlignment(b0.getAlignment());
        staticLayout$Builder0.setMaxLines(b0.getMaxLines());
        staticLayout$Builder0.setEllipsize(b0.getEllipsize());
        staticLayout$Builder0.setEllipsizedWidth(b0.getEllipsizedWidth());
        staticLayout$Builder0.setLineSpacing(b0.getLineSpacingExtra(), b0.getLineSpacingMultiplier());
        staticLayout$Builder0.setIncludePad(b0.getIncludePadding());
        staticLayout$Builder0.setBreakStrategy(b0.getBreakStrategy());
        staticLayout$Builder0.setHyphenationFrequency(b0.getHyphenationFrequency());
        staticLayout$Builder0.setIndents(b0.getLeftIndents(), b0.getRightIndents());
        int v = Build.VERSION.SDK_INT;
        w.setJustificationMode(staticLayout$Builder0, b0.getJustificationMode());
        x.setUseLineSpacingFromFallbacks(staticLayout$Builder0, b0.getUseFallbackLineSpacing());
        if(v >= 33) {
            y.setLineBreakConfig(staticLayout$Builder0, b0.getLineBreakStyle(), b0.getLineBreakWordStyle());
        }
        return staticLayout$Builder0.build();
    }

    @Override  // b0.A
    public boolean isFallbackLineSpacingEnabled(StaticLayout staticLayout0, boolean z) {
        return Build.VERSION.SDK_INT < 33 ? z : y.isFallbackLineSpacingEnabled(staticLayout0);
    }
}


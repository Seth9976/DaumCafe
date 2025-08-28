package b0;

import android.text.BoringLayout.Metrics;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;

public final class q {
    public static final int $stable = 8;
    public final CharSequence a;
    public final TextPaint b;
    public final int c;
    public float d;
    public float e;
    public BoringLayout.Metrics f;
    public boolean g;

    public q(CharSequence charSequence0, TextPaint textPaint0, int v) {
        super();
        this.a = charSequence0;
        this.b = textPaint0;
        this.c = v;
        this.d = NaNf;
        this.e = NaNf;
    }

    public final BoringLayout.Metrics getBoringMetrics() {
        if(!this.g) {
            TextDirectionHeuristic textDirectionHeuristic0 = G.getTextDirectionHeuristic(this.c);
            this.f = d.INSTANCE.measure(this.a, this.b, textDirectionHeuristic0);
            this.g = true;
        }
        return this.f;
    }

    public final float getMaxIntrinsicWidth() {
        if(!Float.isNaN(this.d)) {
            return this.d;
        }
        BoringLayout.Metrics boringLayout$Metrics0 = this.getBoringMetrics();
        float f = (float)(boringLayout$Metrics0 == null ? -1 : boringLayout$Metrics0.width);
        TextPaint textPaint0 = this.b;
        CharSequence charSequence0 = this.a;
        if(Float.compare(f, 0.0f) < 0) {
            f = (float)Math.ceil(Layout.getDesiredWidth(charSequence0, 0, charSequence0.length(), textPaint0));
        }
        if(r.access$shouldIncreaseMaxIntrinsic(f, charSequence0, textPaint0)) {
            f += 0.5f;
        }
        this.d = f;
        return f;
    }

    public final float getMinIntrinsicWidth() {
        if(!Float.isNaN(this.e)) {
            return this.e;
        }
        float f = r.minIntrinsicWidth(this.a, this.b);
        this.e = f;
        return f;
    }
}


package V0;

import android.text.TextPaint;
import x0.j;

public final class i implements o {
    public final TextPaint a;
    public static final ThreadLocal b;

    static {
        i.b = new ThreadLocal();
    }

    public i() {
        super();
        TextPaint textPaint0 = new TextPaint();
        this.a = textPaint0;
        textPaint0.setTextSize(10.0f);
    }

    @Override  // V0.o
    public boolean hasGlyph(CharSequence charSequence0, int v, int v1, int v2) {
        ThreadLocal threadLocal0 = i.b;
        if(threadLocal0.get() == null) {
            threadLocal0.set(new StringBuilder());
        }
        StringBuilder stringBuilder0 = (StringBuilder)threadLocal0.get();
        stringBuilder0.setLength(0);
        while(v < v1) {
            stringBuilder0.append(charSequence0.charAt(v));
            ++v;
        }
        return j.hasGlyph(this.a, stringBuilder0.toString());
    }
}


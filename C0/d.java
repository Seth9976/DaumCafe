package c0;

import android.text.TextPaint;
import androidx.compose.ui.platform.f1;

public final class d extends c {
    public static final int $stable = 8;
    public final CharSequence a;
    public final TextPaint b;

    public d(CharSequence charSequence0, TextPaint textPaint0) {
        super();
        this.a = charSequence0;
        this.b = textPaint0;
    }

    @Override  // c0.c
    public int next(int v) {
        int v1 = this.a.length();
        return f1.w(this.b, this.a, v1, v);
    }

    @Override  // c0.c
    public int previous(int v) {
        int v1 = this.a.length();
        return f1.b(this.b, this.a, v1, v);
    }
}


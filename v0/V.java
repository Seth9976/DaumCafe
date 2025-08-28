package V0;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.F;
import androidx.lifecycle.i;
import androidx.lifecycle.y;

public final class v implements i {
    public final y b;
    public final EmojiCompatInitializer c;

    public v(EmojiCompatInitializer emojiCompatInitializer0, y y0) {
        super();
        this.c = emojiCompatInitializer0;
        this.b = y0;
    }

    @Override  // androidx.lifecycle.i
    public void onCreate(F f0) {
        i.super.onCreate(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onDestroy(F f0) {
        i.super.onDestroy(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onPause(F f0) {
        i.super.onPause(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onResume(F f0) {
        this.c.getClass();
        c.createAsync(Looper.getMainLooper()).postDelayed(new z(), 500L);  // 初始化器: Ljava/lang/Object;-><init>()V
        this.b.removeObserver(this);
    }

    @Override  // androidx.lifecycle.i
    public void onStart(F f0) {
        i.super.onStart(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onStop(F f0) {
        i.super.onStop(f0);
    }
}


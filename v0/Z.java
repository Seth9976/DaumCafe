package V0;

import androidx.core.os.u;

public final class z implements Runnable {
    @Override
    public void run() {
        try {
            u.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if(V0.u.isConfigured()) {
                V0.u.get().load();
            }
        }
        catch(Throwable throwable0) {
            u.endSection();
            throw throwable0;
        }
        u.endSection();
    }
}


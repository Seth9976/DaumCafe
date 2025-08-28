package com.kakao.tv.player.view.viewmodels;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.F;
import androidx.lifecycle.S;
import androidx.lifecycle.X;
import com.kakao.tv.player.utils.KotlinUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001D\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000B\u001A\u00020\b¢\u0006\u0004\b\u000B\u0010\u0003J\u0017\u0010\u0010\u001A\u00020\b2\u0006\u0010\r\u001A\u00020\fH\u0010¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0012\u001A\u00020\bH\u0010¢\u0006\u0004\b\u0011\u0010\u0003R\u001A\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001A\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001A\u001A\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001A\u0010\u001BR\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u001C8F¢\u0006\u0006\u001A\u0004\b\u001D\u0010\u001E¨\u0006\u001F"}, d2 = {"Lcom/kakao/tv/player/view/viewmodels/KTVToastViewModel;", "Lcom/kakao/tv/player/view/viewmodels/KTVViewModel;", "<init>", "()V", "", "message", "", "duration", "Lkotlin/L;", "showToastMessage", "(Ljava/lang/String;J)V", "removeToastMessage", "Landroidx/lifecycle/F;", "lifecycleOwner", "clearObservers$kakaotv_player_release", "(Landroidx/lifecycle/F;)V", "clearObservers", "clear$kakaotv_player_release", "clear", "Landroidx/lifecycle/X;", "_message", "Landroidx/lifecycle/X;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "removeMessageRunnable", "Ljava/lang/Runnable;", "Landroidx/lifecycle/S;", "getMessage", "()Landroidx/lifecycle/S;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVToastViewModel extends KTVViewModel {
    private final X _message;
    private final Handler handler;
    private final Runnable removeMessageRunnable;

    public KTVToastViewModel() {
        super();
        this._message = KotlinUtils.default(new X(), null);
        this.handler = new Handler(Looper.getMainLooper());
        this.removeMessageRunnable = new Runnable() {
            {
                KTVToastViewModel.this = kTVToastViewModel0;
                super();
            }

            @Override
            public final void run() {
                KTVToastViewModel.access$get_message$p(KTVToastViewModel.this).setValue(null);
            }
        };
    }

    public static final X access$get_message$p(KTVToastViewModel kTVToastViewModel0) {
        return kTVToastViewModel0._message;
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clear$kakaotv_player_release() {
        this.removeToastMessage();
    }

    @Override  // com.kakao.tv.player.view.viewmodels.KTVViewModel
    public void clearObservers$kakaotv_player_release(F f0) {
        A.checkNotNullParameter(f0, "lifecycleOwner");
        this._message.removeObservers(f0);
    }

    public final S getMessage() {
        return this._message;
    }

    public final void removeToastMessage() {
        if(this._message.getValue() == null) {
            return;
        }
        this._message.setValue(null);
        this.handler.removeCallbacks(this.removeMessageRunnable);
    }

    public final void showToastMessage(String s, long v) {
        A.checkNotNullParameter(s, "message");
        this._message.setValue(s);
        this.handler.removeCallbacks(this.removeMessageRunnable);
        this.handler.postDelayed(this.removeMessageRunnable, v);
    }
}


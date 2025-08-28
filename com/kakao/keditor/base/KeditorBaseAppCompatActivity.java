package com.kakao.keditor.base;

import android.os.Bundle;
import androidx.activity.G;
import kotlin.Metadata;
import l.w;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR$\u0010\n\u001A\u0004\u0018\u00010\t8\u0014@\u0014X\u0094\u000E¢\u0006\u0012\n\u0004\b\n\u0010\u000B\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/keditor/base/KeditorBaseAppCompatActivity;", "Ll/w;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/L;", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/activity/G;", "onBackPressedCallback", "Landroidx/activity/G;", "getOnBackPressedCallback", "()Landroidx/activity/G;", "setOnBackPressedCallback", "(Landroidx/activity/G;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public class KeditorBaseAppCompatActivity extends w {
    private G onBackPressedCallback;

    public KeditorBaseAppCompatActivity() {
        super();
    }

    public G getOnBackPressedCallback() {
        return this.onBackPressedCallback;
    }

    @Override  // androidx.fragment.app.O
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        G g0 = this.getOnBackPressedCallback();
        if(g0 != null) {
            this.getOnBackPressedDispatcher().addCallback(this, g0);
        }
    }

    public void setOnBackPressedCallback(G g0) {
        this.onBackPressedCallback = g0;
    }
}


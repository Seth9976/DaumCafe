package androidx.compose.ui.platform;

import android.content.ClipData.Item;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import androidx.compose.ui.text.i;
import kotlin.jvm.internal.A;

public final class q implements x0 {
    public static final int $stable = 8;
    public final ClipboardManager a;

    public q(ClipboardManager clipboardManager0) {
        super();
        this.a = clipboardManager0;
    }

    public q(Context context0) {
        Object object0 = context0.getSystemService("clipboard");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.content.ClipboardManager");
        this(((ClipboardManager)object0));
    }

    @Override  // androidx.compose.ui.platform.x0
    public v0 getClip() {
        ClipData clipData0 = this.a.getPrimaryClip();
        return clipData0 == null ? null : new v0(clipData0);
    }

    @Override  // androidx.compose.ui.platform.x0
    public ClipboardManager getNativeClipboard() {
        return this.a;
    }

    @Override  // androidx.compose.ui.platform.x0
    public i getText() {
        ClipData clipData0 = this.a.getPrimaryClip();
        i i0 = null;
        if(clipData0 != null && clipData0.getItemCount() > 0) {
            ClipData.Item clipData$Item0 = clipData0.getItemAt(0);
            if(clipData$Item0 != null) {
                i0 = clipData$Item0.getText();
            }
            return r.convertToAnnotatedString(i0);
        }
        return null;
    }

    @Override  // androidx.compose.ui.platform.x0
    public boolean hasText() {
        ClipDescription clipDescription0 = this.a.getPrimaryClipDescription();
        return clipDescription0 == null ? false : clipDescription0.hasMimeType("text/*");
    }

    @Override  // androidx.compose.ui.platform.x0
    public void setClip(v0 v00) {
        ClipboardManager clipboardManager0 = this.a;
        if(v00 == null) {
            p0.clearPrimaryClip(clipboardManager0);
            return;
        }
        clipboardManager0.setPrimaryClip(v00.getClipData());
    }

    @Override  // androidx.compose.ui.platform.x0
    public void setText(i i0) {
        ClipData clipData0 = ClipData.newPlainText("plain text", r.convertToCharSequence(i0));
        this.a.setPrimaryClip(clipData0);
    }
}


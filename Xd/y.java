package xd;

import U7.a;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;

public final class y extends Dialog {
    public static final int $stable = 8;
    public final a b;
    public TextView c;
    public ProgressBar d;

    public y(Context context0, a a0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "onCancel");
        super(context0);
        this.b = a0;
    }

    @Override  // android.app.Dialog
    public void onBackPressed() {
        this.b.invoke();
        super.onBackPressed();
    }

    @Override  // android.app.Dialog
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        WindowManager.LayoutParams windowManager$LayoutParams0 = null;
        this.setContentView(View.inflate(this.getContext(), V0.editor_dialog_upload_progress, null), new WindowManager.LayoutParams(-1, -1));
        Window window0 = this.getWindow();
        if(window0 != null) {
            window0.setGravity(17);
        }
        Window window1 = this.getWindow();
        if(window1 != null) {
            window1.setBackgroundDrawable(new ColorDrawable(this.getContext().getColor(0x106000D)));
        }
        Window window2 = this.getWindow();
        if(window2 != null) {
            window2.clearFlags(2);
        }
        this.c = (TextView)this.findViewById(T0.editor_dialog_progress_textview);
        this.d = (ProgressBar)this.findViewById(T0.editor_dialog_progressbar);
        Window window3 = this.getWindow();
        if(window3 != null) {
            windowManager$LayoutParams0 = window3.getAttributes();
        }
        if(windowManager$LayoutParams0 != null) {
            windowManager$LayoutParams0.width = -1;
        }
        if(windowManager$LayoutParams0 != null) {
            windowManager$LayoutParams0.height = -1;
        }
        Window window4 = this.getWindow();
        if(window4 != null) {
            window4.setAttributes(windowManager$LayoutParams0);
        }
        View view0 = this.findViewById(T0.editor_dialog_cancel);
        A.checkNotNullExpressionValue(view0, "findViewById(...)");
        view0.setOnClickListener(new v5.a(this, 6));
    }

    public final void setDownloadProgress(int v, int v1, int v2) {
        ProgressBar progressBar0 = this.d;
        if(progressBar0 != null) {
            progressBar0.setProgress(v1);
        }
        TextView textView0 = this.c;
        if(textView0 != null) {
            String s = this.getContext().getString(Z0.ImageViewerActivity_multi_download_progress_message, new Object[]{v, v2});
            A.checkNotNullExpressionValue(s, "getString(...)");
            textView0.setText(U.fromHtml$default(s, null, 1, null));
        }
    }

    public static void setDownloadProgress$default(y y0, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 100;
        }
        y0.setDownloadProgress(v, v1, v2);
    }

    public final void setProgress(int v, int v1, int v2) {
        ProgressBar progressBar0 = this.d;
        if(progressBar0 != null) {
            progressBar0.setProgress((v * 100 + v1) / v2);
        }
        TextView textView0 = this.c;
        if(textView0 != null) {
            textView0.setText(U.fromHtml$default(j0.n(2, "%d/<font color=\'#909090\'>%d</font> 업로드 중", "format(...)", new Object[]{((int)(v + 1)), v2}), null, 1, null));
        }
    }

    public static void setProgress$default(y y0, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 100;
        }
        y0.setProgress(v, v1, v2);
    }
}


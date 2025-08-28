package ea;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.davemorrissey.labs.subscaleview.ImageSource;
import java.io.File;
import java.util.function.Consumer;
import kotlin.jvm.internal.A;

public final class a implements Consumer {
    public final int b;
    public final c c;

    public a(c c0, int v) {
        this.b = v;
        this.c = c0;
        super();
    }

    @Override
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                Drawable drawable0 = (Drawable)object0;
                this.c.a();
                return;
            }
            case 1: {
                A.checkNotNullParameter(((Integer)object0), "progress");
                this.c.b.progressBar.setProgress(((int)(((Integer)object0))));
                return;
            }
            case 2: {
                A.checkNotNullParameter(((File)object0), "file");
                this.c.getClass();
                ImageSource imageSource0 = ImageSource.uri(Uri.fromFile(((File)object0)));
                A.checkNotNullExpressionValue(imageSource0, "uri(...)");
                A.checkNotNullExpressionValue(this.c.b.pinchPhotoView, "pinchPhotoView");
                this.c.b.pinchPhotoView.setVisibility(0);
                this.c.b.pinchPhotoView.setImage(imageSource0);
                A.checkNotNullExpressionValue(this.c.b.progressBar, "progressBar");
                this.c.b.progressBar.setVisibility(8);
                return;
            }
            case 3: {
                Drawable drawable1 = (Drawable)object0;
                this.c.a();
                return;
            }
            default: {
                A.checkNotNullParameter(((Integer)object0), "progress");
                this.c.b.progressBar.setProgress(((int)(((Integer)object0))));
            }
        }
    }
}


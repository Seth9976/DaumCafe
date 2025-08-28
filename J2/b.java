package j2;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.F;
import kotlin.jvm.internal.A;

public final class b extends a {
    public final ImageView c;

    public b(ImageView imageView0) {
        super();
        this.c = imageView0;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof b && A.areEqual(this.getView(), ((b)object0).getView());
    }

    @Override  // j2.a
    public Drawable getDrawable() {
        return this.getView().getDrawable();
    }

    @Override  // j2.a
    public View getView() {
        return this.getView();
    }

    public ImageView getView() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.getView().hashCode();
    }

    @Override  // j2.a
    public void onCreate(F f0) {
        super.onCreate(f0);
    }

    @Override  // j2.a
    public void onDestroy(F f0) {
        super.onDestroy(f0);
    }

    @Override  // j2.a
    public void onPause(F f0) {
        super.onPause(f0);
    }

    @Override  // j2.a
    public void onResume(F f0) {
        super.onResume(f0);
    }

    @Override  // j2.a
    public void setDrawable(Drawable drawable0) {
        this.getView().setImageDrawable(drawable0);
    }
}


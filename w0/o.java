package W0;

import V0.u;
import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;

public final class o implements TransformationMethod {
    public final TransformationMethod b;

    public o(TransformationMethod transformationMethod0) {
        super();
        this.b = transformationMethod0;
    }

    public TransformationMethod getOriginalTransformationMethod() {
        return this.b;
    }

    @Override  // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence0, View view0) {
        if(view0.isInEditMode()) {
            return charSequence0;
        }
        TransformationMethod transformationMethod0 = this.b;
        if(transformationMethod0 != null) {
            charSequence0 = transformationMethod0.getTransformation(charSequence0, view0);
        }
        return charSequence0 == null || u.get().getLoadState() != 1 ? charSequence0 : u.get().process(charSequence0);
    }

    @Override  // android.text.method.TransformationMethod
    public void onFocusChanged(View view0, CharSequence charSequence0, boolean z, int v, Rect rect0) {
        TransformationMethod transformationMethod0 = this.b;
        if(transformationMethod0 != null) {
            transformationMethod0.onFocusChanged(view0, charSequence0, z, v, rect0);
        }
    }
}


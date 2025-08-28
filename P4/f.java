package P4;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

public final class f extends Property {
    public final Matrix a;

    public f() {
        super(Matrix.class, "imageMatrixProperty");
        this.a = new Matrix();
    }

    public Matrix get(ImageView imageView0) {
        Matrix matrix0 = imageView0.getImageMatrix();
        this.a.set(matrix0);
        return this.a;
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
        return this.get(((ImageView)object0));
    }

    public void set(ImageView imageView0, Matrix matrix0) {
        imageView0.setImageMatrix(matrix0);
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(((ImageView)object0), ((Matrix)object1));
    }
}


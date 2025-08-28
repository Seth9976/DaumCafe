package W0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

public final class i extends j {
    public final TextView a;
    public final f b;
    public boolean c;

    public i(TextView textView0) {
        super();
        this.a = textView0;
        this.c = true;
        this.b = new f(textView0);
    }

    @Override  // W0.j
    public final InputFilter[] a(InputFilter[] arr_inputFilter) {
        f f0;
        if(!this.c) {
            SparseArray sparseArray0 = new SparseArray(1);
            for(int v1 = 0; v1 < arr_inputFilter.length; ++v1) {
                InputFilter inputFilter0 = arr_inputFilter[v1];
                if(inputFilter0 instanceof f) {
                    sparseArray0.put(v1, inputFilter0);
                }
            }
            if(sparseArray0.size() != 0) {
                InputFilter[] arr_inputFilter1 = new InputFilter[arr_inputFilter.length - sparseArray0.size()];
                int v2 = 0;
                for(int v = 0; v < arr_inputFilter.length; ++v) {
                    if(sparseArray0.indexOfKey(v) < 0) {
                        arr_inputFilter1[v2] = arr_inputFilter[v];
                        ++v2;
                    }
                }
                return arr_inputFilter1;
            }
            return arr_inputFilter;
        }
        int v3 = 0;
        while(true) {
            f0 = this.b;
            if(v3 >= arr_inputFilter.length) {
                break;
            }
            if(arr_inputFilter[v3] != f0) {
                ++v3;
                continue;
            }
            return arr_inputFilter;
        }
        InputFilter[] arr_inputFilter2 = new InputFilter[arr_inputFilter.length + 1];
        System.arraycopy(arr_inputFilter, 0, arr_inputFilter2, 0, arr_inputFilter.length);
        arr_inputFilter2[arr_inputFilter.length] = f0;
        return arr_inputFilter2;
    }

    @Override  // W0.j
    public final void b(boolean z) {
        if(z) {
            this.d();
        }
    }

    @Override  // W0.j
    public final void c(boolean z) {
        this.c = z;
        this.d();
        InputFilter[] arr_inputFilter = this.a(this.a.getFilters());
        this.a.setFilters(arr_inputFilter);
    }

    @Override  // W0.j
    public final void d() {
        TransformationMethod transformationMethod0 = this.e(this.a.getTransformationMethod());
        this.a.setTransformationMethod(transformationMethod0);
    }

    @Override  // W0.j
    public final TransformationMethod e(TransformationMethod transformationMethod0) {
        if(this.c) {
            return !(transformationMethod0 instanceof o) && !(transformationMethod0 instanceof PasswordTransformationMethod) ? new o(transformationMethod0) : transformationMethod0;
        }
        return transformationMethod0 instanceof o ? ((o)transformationMethod0).getOriginalTransformationMethod() : transformationMethod0;
    }

    @Override  // W0.j
    public boolean isEnabled() {
        return this.c;
    }
}


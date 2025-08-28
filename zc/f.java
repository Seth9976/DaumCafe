package Zc;

import android.widget.NumberPicker.OnValueChangeListener;
import android.widget.NumberPicker;
import androidx.compose.runtime.D0;

public final class f implements NumberPicker.OnValueChangeListener {
    public final int a;
    public final int b;
    public final int c;
    public final D0 d;
    public final D0 e;
    public final D0 f;

    public f(int v, int v1, D0 d00, D0 d01, D0 d02, int v2) {
        this.a = v2;
        this.b = v;
        this.c = v1;
        this.d = d00;
        this.e = d01;
        this.f = d02;
        super();
    }

    @Override  // android.widget.NumberPicker$OnValueChangeListener
    public final void onValueChange(NumberPicker numberPicker0, int v, int v1) {
        if(this.a != 0) {
            this.d.setValue(v1);
            boolean z = ((Number)this.e.getValue()).intValue() != this.b || v1 != this.c;
            this.f.setValue(Boolean.valueOf(z));
            return;
        }
        this.d.setValue(v1);
        boolean z1 = v1 != this.b || ((Number)this.e.getValue()).intValue() != this.c;
        this.f.setValue(Boolean.valueOf(z1));
    }
}


package x9;

import Ib.U1;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.function.Supplier;

public final class k implements Supplier {
    public final U1 a;

    public k(ViewGroup viewGroup0) {
        super();
        this.a = U1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
    }

    public View get() {
        return this.a.getRoot();
    }

    @Override
    public Object get() {
        return this.get();
    }

    public void setText(int v) {
        this.a.digitNumber.setText(String.valueOf(v));
    }
}


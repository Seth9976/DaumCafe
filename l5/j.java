package L5;

import java.io.InputStream;

public final class j implements m {
    public boolean a;
    public final StringBuilder b;

    public j(StringBuilder stringBuilder0) {
        super();
        this.b = stringBuilder0;
        this.a = true;
    }

    @Override  // L5.m
    public void read(InputStream inputStream0, int v) {
        StringBuilder stringBuilder0 = this.b;
        if(this.a) {
            this.a = false;
        }
        else {
            stringBuilder0.append(", ");
        }
        stringBuilder0.append(v);
    }
}


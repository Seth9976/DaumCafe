package retrofit2;

import java.util.Optional;
import okhttp3.H0;

public final class I implements s {
    public final s a;

    public I(s s0) {
        super();
        this.a = s0;
    }

    @Override  // retrofit2.s
    public Object convert(Object object0) {
        return this.convert(((H0)object0));
    }

    public Optional convert(H0 h00) {
        return Optional.ofNullable(this.a.convert(h00));
    }
}


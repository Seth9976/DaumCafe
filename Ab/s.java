package Ab;

import com.airbnb.lottie.i;
import com.airbnb.lottie.r;
import java.util.concurrent.Callable;

public final class s implements Callable {
    public final int b;
    public final int c;
    public final Object d;

    public s(Object object0, int v, int v1) {
        this.b = v1;
        this.d = object0;
        this.c = v;
        super();
    }

    @Override
    public final Object call() {
        if(this.b != 0) {
            i i0 = (i)this.d;
            return i0.k ? r.fromRawResSync(i0.getContext(), this.c) : r.fromRawResSync(i0.getContext(), this.c, null);
        }
        return ((u)this.d).a.getTempWriteArticles(this.c);
    }
}


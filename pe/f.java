package pe;

import retrofit2.d0;

public final class f {
    public final d0 a;
    public final Throwable b;

    public f(d0 d00, Throwable throwable0) {
        super();
        this.a = d00;
        this.b = throwable0;
    }

    public static f error(Throwable throwable0) {
        if(throwable0 == null) {
            throw new NullPointerException("error == null");
        }
        return new f(null, throwable0);
    }

    public Throwable error() {
        return this.b;
    }

    public boolean isError() {
        return this.b != null;
    }

    public static f response(d0 d00) {
        if(d00 == null) {
            throw new NullPointerException("response == null");
        }
        return new f(d00, null);
    }

    public d0 response() {
        return this.a;
    }
}


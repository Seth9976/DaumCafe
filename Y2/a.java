package y2;

import android.content.Context;

public final class a {
    public final Context a;

    public a(Context context0) {
        super();
        this.a = context0;
    }

    public b build() {
        Context context0 = this.a;
        if(context0 == null) {
            throw new IllegalArgumentException("Please provide a valid Context.");
        }
        return new d(context0);
    }
}


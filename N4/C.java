package n4;

import android.net.Uri.Builder;
import android.net.Uri;
import java.util.HashMap;

public final class c extends Thread {
    public final HashMap b;

    public c(HashMap hashMap0) {
        this.b = hashMap0;
        super();
    }

    @Override
    public final void run() {
        Uri.Builder uri$Builder0 = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        HashMap hashMap0 = this.b;
        for(Object object0: hashMap0.keySet()) {
            uri$Builder0.appendQueryParameter(((String)object0), ((String)hashMap0.get(((String)object0))));
        }
        e.zza(uri$Builder0.build().toString());
    }
}


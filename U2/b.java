package u2;

import java.net.HttpURLConnection;
import java.net.URL;

public final class b implements e {
    public b() {
        super();
    }

    @Override  // u2.e
    public c fetchSync(String s) {
        HttpURLConnection httpURLConnection0 = (HttpURLConnection)new URL(s).openConnection();
        httpURLConnection0.setRequestMethod("GET");
        httpURLConnection0.connect();
        return new a(httpURLConnection0);
    }
}


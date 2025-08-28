package n4;

import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public abstract class e {
    public static final void zza(String s) {
        try {
            HttpURLConnection httpURLConnection0 = (HttpURLConnection)new URL(s).openConnection();
            try {
                int v = httpURLConnection0.getResponseCode();
                if(v < 200 || v >= 300) {
                    Log.w("HttpUrlPinger", "Received non-success response code " + v + " from pinging URL: " + s);
                }
            }
            catch(Throwable throwable0) {
                httpURLConnection0.disconnect();
                throw throwable0;
            }
            httpURLConnection0.disconnect();
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            Log.w("HttpUrlPinger", "Error while parsing ping URL: " + s + ". " + indexOutOfBoundsException0.getMessage(), indexOutOfBoundsException0);
        }
        catch(IOException | RuntimeException iOException0) {
            Log.w("HttpUrlPinger", "Error while pinging URL: " + s + ". " + iOException0.getMessage(), iOException0);
        }
    }
}


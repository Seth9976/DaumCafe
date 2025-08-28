package u2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import jeb.synthetic.TWR;
import w2.d;

public final class a implements c {
    public final HttpURLConnection b;

    public a(HttpURLConnection httpURLConnection0) {
        super();
        this.b = httpURLConnection0;
    }

    @Override  // u2.c
    public InputStream bodyByteStream() {
        return this.b.getInputStream();
    }

    @Override
    public void close() {
        this.b.disconnect();
    }

    @Override  // u2.c
    public String contentType() {
        return this.b.getContentType();
    }

    @Override  // u2.c
    public String error() {
        try {
            HttpURLConnection httpURLConnection0 = this.b;
            if(this.isSuccessful()) {
                return null;
            }
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("Unable to fetch ");
            stringBuilder0.append(httpURLConnection0.getURL());
            stringBuilder0.append(". Failed with ");
            stringBuilder0.append(httpURLConnection0.getResponseCode());
            stringBuilder0.append("\n");
            BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(httpURLConnection0.getErrorStream()));
            StringBuilder stringBuilder1 = new StringBuilder();
            try {
                String s;
                while((s = bufferedReader0.readLine()) != null) {
                    stringBuilder1.append(s);
                    stringBuilder1.append('\n');
                }
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(bufferedReader0, throwable0);
                throw throwable0;
            }
            try {
                bufferedReader0.close();
            }
            catch(Exception unused_ex) {
            }
            stringBuilder0.append(stringBuilder1.toString());
            return stringBuilder0.toString();
        }
        catch(IOException iOException0) {
            d.warning("get error failed ", iOException0);
            return iOException0.getMessage();
        }
    }

    @Override  // u2.c
    public boolean isSuccessful() {
        try {
            if(this.b.getResponseCode() / 100 == 2) {
                return true;
            }
        }
        catch(IOException unused_ex) {
        }
        return false;
    }
}


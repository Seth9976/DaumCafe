package yc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import java.util.Iterator;
import net.daum.android.cafe.util.z;

public final class j extends f {
    @SuppressLint({"NewApi"})
    public static Uri convertUriKakaoToDaum(Uri uri0) {
        if(uri0 != null) {
            StringBuilder stringBuilder0 = new StringBuilder("daumcafe://");
            String s = uri0.getQueryParameter("action");
            if(z.isEmpty(s)) {
                return null;
            }
            stringBuilder0.append(s);
            stringBuilder0.append("?");
            Iterator iterator0 = uri0.getQueryParameterNames().iterator();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                String s1 = (String)object0;
                if(!"action".equals(s1)) {
                    stringBuilder0.append(s1);
                    stringBuilder0.append("=");
                    stringBuilder0.append(uri0.getQueryParameter(s1));
                    if(iterator0.hasNext()) {
                        stringBuilder0.append("&");
                    }
                }
            }
            return Uri.parse(stringBuilder0.toString());
        }
        return null;
    }

    @Override  // yc.f
    public void startActivityByScheme(Context context0) {
    }
}


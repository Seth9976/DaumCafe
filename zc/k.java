package zc;

import android.content.Context;
import android.net.Uri;
import androidx.compose.ui.contentcapture.a;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.model.CafeInitialData;
import yc.f;
import yc.o;

public final class k implements l {
    public static final Pattern PATTERN = null;
    public final Uri a;
    public static final String schemeFormat = "daumcafe://popular?grpcode=%s&fldid=%s&dataid=%s";

    static {
        k.PATTERN = Pattern.compile("http(s)?://(m.)?cafe.daum.net/([A-Za-z0-9.-]+)/([A-Za-z0-9.-]+)/(\\d+)", 2);
    }

    public k(Uri uri0) {
        super();
        this.a = uri0;
    }

    @Override  // zc.l
    public CafeInitialData getCafeInitData() {
        Matcher matcher0 = k.PATTERN.matcher(this.a.toString());
        if(matcher0.find()) {
            String s = matcher0.group(3);
            String s1 = matcher0.group(4);
            String s2 = matcher0.group(5);
            return new CafeInitialData(CafeFragmentType.ARTICLE_FROM_SCHEME, s, s1, s2);
        }
        return new CafeInitialData();
    }

    @Override  // zc.l
    public f getCafeScheme() {
        f f0 = new o();
        Matcher matcher0 = k.PATTERN.matcher(this.a.toString());
        if(matcher0.find()) {
            String s = matcher0.group(3);
            String s1 = matcher0.group(4);
            String s2 = matcher0.group(5);
            StringBuilder stringBuilder0 = a.w("daumcafe://popular?grpcode=", s, "&fldid=", s1, "&dataid=");
            stringBuilder0.append(s2);
            return f.getCafeScheme(Uri.parse(stringBuilder0.toString()));
        }
        return f0;
    }

    @Override  // zc.l
    public boolean matches() {
        return true;
    }

    @Override  // zc.l
    public void startScheme(Context context0) {
        this.getCafeScheme().startActivityByScheme(context0);
    }

    @Override  // zc.l
    public boolean useNewActivity() {
        return true;
    }
}


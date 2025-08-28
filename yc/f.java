package yc;

import android.content.Context;
import android.net.Uri;
import androidx.compose.ui.contentcapture.a;
import java.util.Arrays;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.dao.base.TableServerType;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.CafeInitialData;
import zc.i;

public abstract class f {
    public static final String CAFE_APP = "cafeapp";
    public static final String CATEGORY_ID = "categoryid";
    public static final String CATEGORY_TYPE = "categorytype";
    public static final String CMTDATAID = "cmtdataid";
    public static final String COMMENTID = "commentid";
    public static final String DATAID = "dataid";
    public static final String DATANUM = "datanum";
    public static final String FLDID = "fldid";
    public static final String GRPCODE = "grpcode";
    public static final String HOST_CAFEHOME = "cafehome";
    public static final String HOST_TABLE_COMMENTS = "tablecomments";
    public static final String HOST_TABLE_EXPLORE = "tableexplorer";
    public static final String HOST_TABLE_FAVORITEPOST = "tablefavoritepost";
    public static final String HOST_TABLE_HOME = "tablehome";
    public static final String HOST_TABLE_OPENSEARCH = "tableopensearch";
    public static final String HOST_TABLE_POPULAR = "tablepopular";
    public static final String HOST_TABLE_POPULAR_POST = "tablepopularpost";
    public static final String HOST_TABLE_POST = "tablepost";
    public static final String HOST_TABLE_SHOT = "tableshot";
    public static final String INTENT_ACTION_NAME = "net.daum.android.cafe.RUN_SHORTCUT";
    public static final String INTENT_URI_ACTION = "action";
    public static final String INTENT_URI_CAFE_FAVORITE_ARTICLE = "cafefavoritearticle";
    public static final String INTENT_URI_OPEN_SEARCH = "opensearch";
    public static final String INTENT_URI_POPULAR = "popular";
    public static final String KEYWORD = "keyword";
    public static final String POSTID = "postid";
    public static final String SCHEME = "daumcafe";
    public static final String SEARCH_CTX = "searchCtx";
    public static final String SEARCH_QUERY = "q";
    public static final String SEARCH_TOP = "searchtop";
    public static final String SEARCH_TYPE = "type";
    public static final String SHOT = "shot";
    public static final String SNS = "sns";
    public static final String SORT = "sort";
    public static final String SVC = "svc";
    public static final String SVC_CAFE_FAVORITE_ARTICLE = "cafefavoritearticle";
    public static final String SVC_POPULAR = "popular";
    public static final String TABLECATEGORYID = "categoryid";
    public static final String TABLEID = "tableid";
    public static final String TABLE_PREFIX = "table";
    public static final String TREND = "trend";
    public final Uri a;

    public f(Uri uri0) {
        super();
        this.a = uri0;
    }

    public static String a(Uri uri0, String s) {
        try {
            String s1 = uri0.getQueryParameter(s);
            if(s1 != null) {
                return s1;
            }
        }
        catch(Exception unused_ex) {
        }
        return "";
    }

    public static Uri getArticleSchemeUrl(Article article0) {
        String s = article0.getCafeInfo().getGrpcode();
        String s1 = article0.getFldid();
        String s2 = article0.getDataidToString();
        if(article0.isMemo()) {
            return Uri.parse(("daumcafe://folder?grpcode=" + s + "&fldid=" + s1));
        }
        StringBuilder stringBuilder0 = a.w("daumcafe://article?grpcode=", s, "&fldid=", s1, "&dataid=");
        stringBuilder0.append(s2);
        return Uri.parse(stringBuilder0.toString());
    }

    public CafeInitialData getCafeInitData() {
        return null;
    }

    public static f getCafeScheme(Uri uri0) {
        if(uri0 == null) {
            return new o();
        }
        f f0 = new o(uri0);  // 初始化器: Lyc/f;-><init>(Landroid/net/Uri;)V
        if("daumcafe".equals(uri0.getScheme())) {
            String s = uri0.getHost();
            if(s == null) {
                return new o();
            }
            switch(s) {
                case "article": {
                    return new b(uri0);  // 初始化器: Lyc/f;-><init>(Landroid/net/Uri;)V
                }
                case "bookmarks": {
                    return new c(uri0);
                }
                case "cafefavoritearticle": {
                    return new d(uri0);
                }
                case "cafehome": {
                    return new e(uri0);  // 初始化器: Lyc/f;-><init>(Landroid/net/Uri;)V
                }
                case "comments": {
                    return new g(uri0);
                }
                case "favorite": {
                    return new v(uri0);  // 初始化器: Lyc/f;-><init>(Landroid/net/Uri;)V
                }
                case "folder": {
                    return new h(uri0);  // 初始化器: Lyc/f;-><init>(Landroid/net/Uri;)V
                }
                case "internal": {
                    return new u(uri0);
                }
                case "keyword": {
                    return new k(uri0);  // 初始化器: Lyc/f;-><init>(Landroid/net/Uri;)V
                }
                case "mycafe": {
                    return new l(uri0);
                }
                case "myfeed": {
                    return new m(uri0);
                }
                case "mynews": {
                    return new n(uri0);
                }
                case "ocafe": {
                    return new s(uri0);
                }
                case "open": {
                    return new yc.a(null);  // 初始化器: Lyc/f;-><init>(Landroid/net/Uri;)V
                }
                case "opensearch": {
                    return new v(uri0);  // 初始化器: Lyc/f;-><init>(Landroid/net/Uri;)V
                }
                case "popular": {
                    return new x(uri0);
                }
                case "profile": {
                    return new y(uri0);  // 初始化器: Lyc/f;-><init>(Landroid/net/Uri;)V
                }
                case "schedule": {
                    return new z(uri0);  // 初始化器: Lyc/f;-><init>(Landroid/net/Uri;)V
                }
                case "searcharticle": {
                    return new v(uri0);  // 初始化器: Lyc/f;-><init>(Landroid/net/Uri;)V
                }
                case "searchtop": {
                    return new A(uri0);
                }
                case "tablecomments": {
                    return new w(uri0);
                }
                case "tableexplorer": {
                    return new w(uri0);
                }
                case "tablefavoritepost": {
                    return new w(uri0);
                }
                case "tablehome": {
                    return new w(uri0);
                }
                case "tableopensearch": {
                    return new w(uri0);
                }
                case "tablepopular": {
                    return new w(uri0);
                }
                case "tablepopularpost": {
                    return new w(uri0);
                }
                case "tablepost": {
                    return new w(uri0);
                }
                case "tableshot": {
                    return new w(uri0);
                }
                case "write": {
                    return new C(uri0);  // 初始化器: Lyc/f;-><init>(Landroid/net/Uri;)V
                }
                default: {
                    return f0;
                }
            }
        }
        if(f.isOcafeHttpScheme(uri0)) {
            return new q(uri0);
        }
        if(!i.PATTERN.matcher(uri0.toString()).find() && !f.isHttpScheme(uri0)) {
            return MainApplication.getInstance().getApplicationContext().getString(Z0.kakao_extra_scheme).equals(uri0.getScheme()) && MainApplication.getInstance().getApplicationContext().getString(Z0.kakaolink_host).equals(uri0.getHost()) ? new j(j.convertUriKakaoToDaum(uri0)) : f0;  // 初始化器: Lyc/f;-><init>(Landroid/net/Uri;)V
        }
        return new yc.i(uri0);
    }

    public void goAppHomeWithScheme(Context context0) {
        context0.startActivity(HomeMainActivity.newIntentForScheme(context0, this.a));
    }

    public boolean isHandleableSchemeUrl() {
        return true;
    }

    // 去混淆评级： 低(20)
    public static boolean isHttpScheme(Uri uri0) {
        return uri0 != null && ("m.cafe.daum.net".equals(uri0.getHost()) || "cafe.daum.net".equals(uri0.getHost()));
    }

    // 去混淆评级： 低(20)
    public static boolean isOcafeHttpScheme(Uri uri0) {
        return uri0 != null && Arrays.stream(TableServerType.values()).anyMatch(new com.kakao.kandinsky.core.filter.gl.a(uri0, 5)) && q.isAcceptablePath(uri0);
    }

    public static boolean isUriScheme(Uri uri0) {
        return f.getCafeScheme(uri0).isHandleableSchemeUrl();
    }

    public abstract void startActivityByScheme(Context arg1);

    // 去混淆评级： 低(30)
    public static boolean useCurrentActivityScheme(f f0) {
        return f0 instanceof e || f0 instanceof h || f0 instanceof b;
    }
}


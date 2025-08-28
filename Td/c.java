package td;

import android.net.Uri;
import kotlin.jvm.internal.s;
import kotlin.text.M;
import kotlin.text.N;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewType;

public final class c {
    public c(s s0) {
        super();
    }

    public final boolean isTableScheme(Uri uri0) {
        if(N.equals((uri0 == null ? null : uri0.getScheme()), "daumcafe", true) && uri0 != null) {
            String s = uri0.getHost();
            return s != null && N.startsWith(s, "table", true);
        }
        return false;
    }

    public final i of(Uri uri0) {
        i i0 = null;
        if(uri0 == null) {
            return null;
        }
        String s = uri0.getHost();
        if(s != null) {
            String s1 = "";
            long v = 0L;
            switch(s) {
                case "tablecomments": {
                    String s8 = uri0.getQueryParameter("tableid");
                    if(s8 != null) {
                        Long long2 = M.toLongOrNull(s8);
                        if(long2 != null) {
                            v = (long)long2;
                        }
                    }
                    String s9 = uri0.getQueryParameter("postid");
                    return s9 == null ? new b(uri0, v, "", uri0.getQueryParameter("commentid")) : new b(uri0, v, s9, uri0.getQueryParameter("commentid"));
                }
                case "tableexplorer": {
                    String s7 = uri0.getQueryParameter("categoryid");
                    if(s7 != null) {
                        i0 = M.toIntOrNull(s7);
                    }
                    return new d(uri0, ((Integer)i0));
                }
                case "tablefavoritepost": 
                case "tableopensearch": 
                case "tablepopularpost": 
                case "tablepost": {
                    String s3 = uri0.getQueryParameter("tableid");
                    if(s3 != null) {
                        Long long1 = M.toLongOrNull(s3);
                        if(long1 != null) {
                            v = (long)long1;
                        }
                    }
                    String s4 = uri0.getQueryParameter("postid");
                    String s5 = uri0.getHost();
                    return new f(uri0, v, (s4 == null ? "" : s4), OtablePostViewType.Companion.find(s5));
                }
                case "tablehome": {
                    String s2 = uri0.getQueryParameter("tableid");
                    if(s2 != null) {
                        Long long0 = M.toLongOrNull(s2);
                        if(long0 != null) {
                            v = (long)long0;
                        }
                    }
                    return new h(uri0, v);
                }
                case "tablepopular": {
                    return new e(uri0);
                }
                case "tableshot": {
                    String s6 = uri0.getQueryParameter("shot");
                    if(s6 != null) {
                        s1 = s6;
                    }
                    return new g(uri0, s1, uri0.getQueryParameter("sort"));
                }
                default: {
                    return null;
                }
            }
        }
        return null;
    }
}


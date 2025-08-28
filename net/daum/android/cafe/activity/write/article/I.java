package net.daum.android.cafe.activity.write.article;

import Ab.u;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.activity.write.article.draftlist.DraftListActivity;

public final class i implements DialogInterface.OnClickListener {
    public final int b;
    public final CafeWriteArticleActivity c;

    public i(CafeWriteArticleActivity cafeWriteArticleActivity0, int v) {
        this.b = v;
        this.c = cafeWriteArticleActivity0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        CafeWriteArticleActivity cafeWriteArticleActivity0 = this.c;
        switch(this.b) {
            case 0: {
                cafeWriteArticleActivity0.m(true);
                dialogInterface0.dismiss();
                return;
            }
            case 1: {
                dialogInterface0.dismiss();
                cafeWriteArticleActivity0.finish();
                return;
            }
            case 2: {
                dialogInterface0.dismiss();
                switch(v) {
                    case 0: {
                        cafeWriteArticleActivity0.getClass();
                        String s = cafeWriteArticleActivity0.l().getCafeInfo().getGrpid();
                        A.checkNotNullExpressionValue(s, "getGrpid(...)");
                        DraftListActivity.Companion.startForResult(cafeWriteArticleActivity0, s);
                        return;
                    }
                    case 1: {
                        u u0 = cafeWriteArticleActivity0.z;
                        if(u0 == null) {
                            A.throwUninitializedPropertyAccessException("oldDraftManager");
                            u0 = null;
                        }
                        u0.startTempWriteArticleListActivity();
                        return;
                    }
                    default: {
                        return;
                    }
                }
            }
            case 3: {
                dialogInterface0.dismiss();
                cafeWriteArticleActivity0.finish();
                return;
            }
            case 4: {
                WebBrowserActivity.Companion.intent(cafeWriteArticleActivity0).type(WebBrowserType.Default).url("https://cafe.daum.net/supporters/MbmU/262").start();
                dialogInterface0.dismiss();
                return;
            }
            default: {
                dialogInterface0.dismiss();
                cafeWriteArticleActivity0.finish();
            }
        }
    }
}


package Ca;

import U7.a;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.sqlite.db.framework.d;
import bc.b;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.ViewRequest.RequestFocusToFirstTextItem;
import java.lang.reflect.Method;
import java.util.HashSet;
import kotlin.L;
import kotlin.text.CharDirectionality;
import net.daum.android.cafe.activity.setting.history.article.k;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.log.Logger.Tag;
import net.daum.android.cafe.util.Y;

public final class c implements a {
    public final int b;

    public c(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                return L.INSTANCE;
            }
            case 1: {
                return L.INSTANCE;
            }
            case 2: {
                return v.getCafeApi();
            }
            case 3: {
                return new RetrofitManager();
            }
            case 4: {
                return L.INSTANCE;
            }
            case 5: {
                return L.INSTANCE;
            }
            case 6: {
                return L.INSTANCE;
            }
            case 7: {
                return L.INSTANCE;
            }
            case 8: {
                return L.INSTANCE;
            }
            case 9: {
                return L.INSTANCE;
            }
            case 10: {
                return L.INSTANCE;
            }
            case 11: {
                return L.INSTANCE;
            }
            case 12: {
                return L.INSTANCE;
            }
            case 13: {
                return true;
            }
            case 14: {
                try {
                    Method method0 = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    method0.setAccessible(true);
                    return method0;
                }
                catch(Throwable unused_ex) {
                    return null;
                }
            }
            case 15: {
                try {
                    Method method1 = androidx.sqlite.db.framework.c.access$getGetThreadSessionMethod(d.Companion);
                    if(method1 != null) {
                        Class class0 = method1.getReturnType();
                        if(class0 != null) {
                            return class0.getDeclaredMethod("beginTransaction", Integer.TYPE, SQLiteTransactionListener.class, Integer.TYPE, CancellationSignal.class);
                        }
                    }
                }
                catch(Throwable unused_ex) {
                }
                return null;
            }
            case 16: {
                bc.a.INSTANCE.getClass();
                b b0 = new b();
                b0.setDefaultTag(Logger.Tag.DEFAULT.getTag());
                b0.setDebuggable(false);
                b0.setLoggerLevel(3);
                b0.setStackPrefix("net.daum.android.cafe");
                HashSet hashSet0 = new HashSet();
                hashSet0.add(bc.a.class.getName());
                b0.setIgnoreSet(hashSet0);
                HashSet hashSet1 = new HashSet();
                hashSet1.add(Logger.Tag.LIFE_CYCLE);
                hashSet1.add(Logger.Tag.TIARA);
                b0.setIgnoreTag(hashSet1);
                return b0.build();
            }
            case 17: {
                return CharDirectionality.a();
            }
            case 18: {
                t.click$default(Section.top, Page.hot_article, Layer.ad_na_banner_2, null, null, null, 56, null);
                return L.INSTANCE;
            }
            case 19: {
                t.click$default(Section.top, Page.hot_article, Layer.ad_na_banner_1, null, null, null, 56, null);
                return L.INSTANCE;
            }
            case 20: {
                return new Oa.a();
            }
            case 21: {
                return Y.getInstance();
            }
            case 22: {
                return k.Companion.getFactory();
            }
            case 23: {
                KeEvent.INSTANCE.postInScope(RequestFocusToFirstTextItem.INSTANCE);
                return L.INSTANCE;
            }
            case 24: {
                return "ke_config_cafe.json";
            }
            case 25: {
                return tb.c.INSTANCE;
            }
            case 26: {
                Log.d("trend", "click errorView");
                return L.INSTANCE;
            }
            case 27: {
                return L.INSTANCE;
            }
            case 28: {
                return L.INSTANCE;
            }
            default: {
                return new net.daum.android.cafe.external.editor.b();
            }
        }
    }
}


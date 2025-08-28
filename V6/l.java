package V6;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build.VERSION;
import androidx.profileinstaller.g;
import com.kakao.adfit.n.d;
import com.kakao.emoticon.util.e;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import l.C;
import l.y;
import l.z;
import s0.s;

public final class l implements Runnable {
    public final int b;
    public final Context c;

    public l(Context context0, int v) {
        this.b = v;
        this.c = context0;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                String s = this.c.getPackageName();
                e.goToEmoticonStoreAlert(this.c, s, "tab");
                return;
            }
            case 1: {
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new l(this.c, 2));
                return;
            }
            case 2: {
                g.writeProfile(this.c);
                return;
            }
            case 3: {
                d.g(this.c);
                return;
            }
            case 4: {
                if(Build.VERSION.SDK_INT >= 33) {
                    Context context0 = this.c;
                    ComponentName componentName0 = new ComponentName(context0, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if(context0.getPackageManager().getComponentEnabledSetting(componentName0) != 1) {
                        if(C.getApplicationLocales().isEmpty()) {
                            String s1 = s.readLocales(context0);
                            Object object0 = context0.getSystemService("locale");
                            if(object0 != null) {
                                z.b(object0, y.a(s1));
                            }
                        }
                        context0.getPackageManager().setComponentEnabledSetting(componentName0, 1, 1);
                    }
                }
                C.g = true;
                return;
            }
            default: {
                C.e(this.c);
            }
        }
    }
}


package androidx.glance.appwidget;

import U7.a;
import android.content.Context;
import androidx.datastore.core.j;
import androidx.glance.state.b;
import b1.w;
import java.io.File;
import kotlin.coroutines.d;

public final class LayoutStateDefinition implements b {
    public static final LayoutStateDefinition INSTANCE;

    static {
        LayoutStateDefinition.INSTANCE = new LayoutStateDefinition();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.state.b
    public Object getDataStore(Context context0, String s, d d0) {
        androidx.glance.appwidget.LayoutStateDefinition.getDataStore.2 layoutStateDefinition$getDataStore$20 = new a(s) {
            final Context $context;
            final String $fileKey;

            {
                this.$context = context0;
                this.$fileKey = s;
                super(0);
            }

            public final File invoke() {
                return androidx.datastore.a.dataStoreFile(this.$context, this.$fileKey);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        return j.create$default(j.INSTANCE, w.INSTANCE, null, null, null, layoutStateDefinition$getDataStore$20, 14, null);
    }

    @Override  // androidx.glance.state.b
    public File getLocation(Context context0, String s) {
        return androidx.datastore.a.dataStoreFile(context0, s);
    }
}


package androidx.glance.state;

import U7.a;
import android.content.Context;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import java.io.File;
import kotlin.coroutines.d;
import kotlinx.coroutines.V;

public final class PreferencesGlanceStateDefinition implements b {
    public static final int $stable = 8;
    public static final PreferencesGlanceStateDefinition INSTANCE;
    public static V a;

    static {
        PreferencesGlanceStateDefinition.INSTANCE = new PreferencesGlanceStateDefinition();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.state.b
    public Object getDataStore(Context context0, String s, d d0) {
        V v0 = PreferencesGlanceStateDefinition.a;
        if(v0 != null) {
            androidx.glance.state.PreferencesGlanceStateDefinition.getDataStore.2.1 preferencesGlanceStateDefinition$getDataStore$2$10 = new a(s) {
                final Context $context;
                final String $fileKey;

                {
                    this.$context = context0;
                    this.$fileKey = s;
                    super(0);
                }

                public final File invoke() {
                    return androidx.datastore.preferences.a.preferencesDataStoreFile(this.$context, this.$fileKey);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            Object object0 = PreferenceDataStoreFactory.create$default(PreferenceDataStoreFactory.INSTANCE, null, null, v0, preferencesGlanceStateDefinition$getDataStore$2$10, 3, null);
            if(object0 != null) {
                return object0;
            }
        }
        androidx.glance.state.PreferencesGlanceStateDefinition.getDataStore.3 preferencesGlanceStateDefinition$getDataStore$30 = new a(s) {
            final Context $context;
            final String $fileKey;

            {
                this.$context = context0;
                this.$fileKey = s;
                super(0);
            }

            public final File invoke() {
                return androidx.datastore.preferences.a.preferencesDataStoreFile(this.$context, this.$fileKey);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        return PreferenceDataStoreFactory.create$default(PreferenceDataStoreFactory.INSTANCE, null, null, null, preferencesGlanceStateDefinition$getDataStore$30, 7, null);
    }

    @Override  // androidx.glance.state.b
    public File getLocation(Context context0, String s) {
        return androidx.datastore.preferences.a.preferencesDataStoreFile(context0, s);
    }

    public final void setCoroutineScope(V v0) {
        PreferencesGlanceStateDefinition.a = v0;
    }
}


package androidx.datastore.preferences;

import S0.b;
import U7.a;
import U7.l;
import X7.f;
import android.content.Context;
import androidx.datastore.core.i;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;
import kotlinx.coroutines.V;

public final class PreferenceDataStoreSingletonDelegate implements f {
    public final String a;
    public final b b;
    public final l c;
    public final V d;
    public final Object e;
    public volatile i f;

    public PreferenceDataStoreSingletonDelegate(String s, b b0, l l0, V v0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(l0, "produceMigrations");
        A.checkNotNullParameter(v0, "scope");
        super();
        this.a = s;
        this.b = b0;
        this.c = l0;
        this.d = v0;
        this.e = new Object();
    }

    public i getValue(Context context0, z z0) {
        i i1;
        A.checkNotNullParameter(context0, "thisRef");
        A.checkNotNullParameter(z0, "property");
        i i0 = this.f;
        if(i0 == null) {
            Object object0 = this.e;
            __monitor_enter(object0);
            try {
                if(this.f == null) {
                    Context context1 = context0.getApplicationContext();
                    A.checkNotNullExpressionValue(context1, "applicationContext");
                    List list0 = (List)this.c.invoke(context1);
                    androidx.datastore.preferences.PreferenceDataStoreSingletonDelegate.getValue.1.1 preferenceDataStoreSingletonDelegate$getValue$1$10 = new a(this) {
                        final Context $applicationContext;

                        {
                            this.$applicationContext = context0;
                            PreferenceDataStoreSingletonDelegate.this = preferenceDataStoreSingletonDelegate0;
                            super(0);
                        }

                        public final File invoke() {
                            A.checkNotNullExpressionValue(this.$applicationContext, "applicationContext");
                            String s = PreferenceDataStoreSingletonDelegate.this.a;
                            return androidx.datastore.preferences.a.preferencesDataStoreFile(this.$applicationContext, s);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }
                    };
                    this.f = PreferenceDataStoreFactory.INSTANCE.create(this.b, list0, this.d, preferenceDataStoreSingletonDelegate$getValue$1$10);
                }
                i1 = this.f;
                A.checkNotNull(i1);
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            return i1;
        }
        return i0;
    }

    @Override  // X7.f
    public Object getValue(Object object0, z z0) {
        return this.getValue(((Context)object0), z0);
    }
}


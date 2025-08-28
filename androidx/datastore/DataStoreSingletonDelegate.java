package androidx.datastore;

import S0.b;
import U7.a;
import U7.l;
import X7.f;
import android.content.Context;
import androidx.datastore.core.i;
import androidx.datastore.core.j;
import androidx.datastore.core.okio.OkioStorage;
import androidx.datastore.core.okio.c;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;
import kotlinx.coroutines.V;
import okio.U;
import okio.x;

public final class DataStoreSingletonDelegate implements f {
    public final String a;
    public final c b;
    public final b c;
    public final l d;
    public final V e;
    public final Object f;
    public volatile i g;

    public DataStoreSingletonDelegate(String s, c c0, b b0, l l0, V v0) {
        A.checkNotNullParameter(s, "fileName");
        A.checkNotNullParameter(c0, "serializer");
        A.checkNotNullParameter(l0, "produceMigrations");
        A.checkNotNullParameter(v0, "scope");
        super();
        this.a = s;
        this.b = c0;
        this.c = b0;
        this.d = l0;
        this.e = v0;
        this.f = new Object();
    }

    public i getValue(Context context0, z z0) {
        i i1;
        A.checkNotNullParameter(context0, "thisRef");
        A.checkNotNullParameter(z0, "property");
        i i0 = this.g;
        if(i0 == null) {
            Object object0 = this.f;
            __monitor_enter(object0);
            try {
                if(this.g == null) {
                    Context context1 = context0.getApplicationContext();
                    androidx.datastore.DataStoreSingletonDelegate.getValue.1.1 dataStoreSingletonDelegate$getValue$1$10 = new a(this) {
                        final Context $applicationContext;

                        {
                            this.$applicationContext = context0;
                            DataStoreSingletonDelegate.this = dataStoreSingletonDelegate0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }

                        public final okio.V invoke() {
                            A.checkNotNullExpressionValue(this.$applicationContext, "applicationContext");
                            String s = DataStoreSingletonDelegate.this.a;
                            String s1 = androidx.datastore.a.dataStoreFile(this.$applicationContext, s).getAbsolutePath();
                            A.checkNotNullExpressionValue(s1, "applicationContext.dataS…le(fileName).absolutePath");
                            return U.get$default(okio.V.Companion, s1, false, 1, null);
                        }
                    };
                    OkioStorage okioStorage0 = new OkioStorage(x.SYSTEM, this.b, null, dataStoreSingletonDelegate$getValue$1$10, 4, null);
                    A.checkNotNullExpressionValue(context1, "applicationContext");
                    List list0 = (List)this.d.invoke(context1);
                    this.g = j.INSTANCE.create(okioStorage0, this.c, list0, this.e);
                }
                i1 = this.g;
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


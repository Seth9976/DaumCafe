package androidx.datastore.migrations;

import U7.a;
import U7.p;
import U7.q;
import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import androidx.datastore.core.g;
import java.io.IOException;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlin.r;

public final class SharedPreferencesMigration implements g {
    public final p a;
    public final q b;
    public final Context c;
    public final String d;
    public final l e;
    public final Set f;

    public SharedPreferencesMigration(a a0, q q0) {
        A.checkNotNullParameter(a0, "produceSharedPreferences");
        A.checkNotNullParameter(q0, "migrate");
        this(a0, null, null, q0, 6, null);
    }

    public SharedPreferencesMigration(a a0, Set set0, p p0, q q0) {
        A.checkNotNullParameter(a0, "produceSharedPreferences");
        A.checkNotNullParameter(set0, "keysToMigrate");
        A.checkNotNullParameter(p0, "shouldRunMigration");
        A.checkNotNullParameter(q0, "migrate");
        this(a0, set0, p0, q0, null, null);
    }

    public SharedPreferencesMigration(a a0, Set set0, p p0, q q0, int v, s s0) {
        if((v & 2) != 0) {
            set0 = b.getMIGRATE_ALL_KEYS();
        }
        if((v & 4) != 0) {
            p0 = new p() {
                int label;

                {
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.datastore.migrations.SharedPreferencesMigration.2(d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(object0, ((d)object1));
                }

                public final Object invoke(Object object0, d d0) {
                    return ((androidx.datastore.migrations.SharedPreferencesMigration.2)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    return O7.a.boxBoolean(true);
                }
            };
        }
        this(a0, set0, p0, q0);
    }

    public SharedPreferencesMigration(a a0, Set set0, p p0, q q0, Context context0, String s) {
        super();
        this.a = p0;
        this.b = q0;
        this.c = context0;
        this.d = s;
        this.e = n.lazy(a0);
        this.f = set0 == b.getMIGRATE_ALL_KEYS() ? null : s0.toMutableSet(set0);
    }

    public SharedPreferencesMigration(a a0, Set set0, q q0) {
        A.checkNotNullParameter(a0, "produceSharedPreferences");
        A.checkNotNullParameter(set0, "keysToMigrate");
        A.checkNotNullParameter(q0, "migrate");
        this(a0, set0, null, q0, 4, null);
    }

    public SharedPreferencesMigration(Context context0, String s, q q0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "sharedPreferencesName");
        A.checkNotNullParameter(q0, "migrate");
        this(context0, s, null, null, q0, 12, null);
    }

    public SharedPreferencesMigration(Context context0, String s, Set set0, p p0, q q0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "sharedPreferencesName");
        A.checkNotNullParameter(set0, "keysToMigrate");
        A.checkNotNullParameter(p0, "shouldRunMigration");
        A.checkNotNullParameter(q0, "migrate");
        this(new a(s) {
            final Context $context;
            final String $sharedPreferencesName;

            {
                this.$context = context0;
                this.$sharedPreferencesName = s;
                super(0);
            }

            public final SharedPreferences invoke() {
                SharedPreferences sharedPreferences0 = this.$context.getSharedPreferences(this.$sharedPreferencesName, 0);
                A.checkNotNullExpressionValue(sharedPreferences0, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
                return sharedPreferences0;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, set0, p0, q0, context0, s);
    }

    public SharedPreferencesMigration(Context context0, String s, Set set0, p p0, q q0, int v, s s1) {
        if((v & 4) != 0) {
            set0 = b.getMIGRATE_ALL_KEYS();
        }
        if((v & 8) != 0) {
            p0 = new p() {
                int label;

                {
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.datastore.migrations.SharedPreferencesMigration.3(d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(object0, ((d)object1));
                }

                public final Object invoke(Object object0, d d0) {
                    return ((androidx.datastore.migrations.SharedPreferencesMigration.3)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    return O7.a.boxBoolean(true);
                }
            };
        }
        this(context0, s, set0, p0, q0);
    }

    public SharedPreferencesMigration(Context context0, String s, Set set0, q q0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "sharedPreferencesName");
        A.checkNotNullParameter(set0, "keysToMigrate");
        A.checkNotNullParameter(q0, "migrate");
        this(context0, s, set0, null, q0, 8, null);
    }

    @Override  // androidx.datastore.core.g
    public Object cleanUp(d d0) {
        l l0 = this.e;
        SharedPreferences.Editor sharedPreferences$Editor0 = ((SharedPreferences)l0.getValue()).edit();
        Set set0 = this.f;
        if(set0 == null) {
            sharedPreferences$Editor0.clear();
        }
        else {
            for(Object object0: set0) {
                sharedPreferences$Editor0.remove(((String)object0));
            }
        }
        if(!sharedPreferences$Editor0.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if(((SharedPreferences)l0.getValue()).getAll().isEmpty()) {
            Context context0 = this.c;
            if(context0 != null) {
                String s = this.d;
                if(s != null) {
                    androidx.datastore.migrations.a.deleteSharedPreferences(context0, s);
                }
            }
        }
        if(set0 != null) {
            set0.clear();
        }
        return L.INSTANCE;
    }

    @Override  // androidx.datastore.core.g
    public Object migrate(Object object0, d d0) {
        c c0 = new c(((SharedPreferences)this.e.getValue()), this.f);
        return this.b.invoke(c0, object0, d0);
    }

    @Override  // androidx.datastore.core.g
    public Object shouldMigrate(Object object0, d d0) {
        SharedPreferencesMigration sharedPreferencesMigration0;
        androidx.datastore.migrations.SharedPreferencesMigration.shouldMigrate.1 sharedPreferencesMigration$shouldMigrate$10;
        if(d0 instanceof androidx.datastore.migrations.SharedPreferencesMigration.shouldMigrate.1) {
            sharedPreferencesMigration$shouldMigrate$10 = (androidx.datastore.migrations.SharedPreferencesMigration.shouldMigrate.1)d0;
            int v = sharedPreferencesMigration$shouldMigrate$10.label;
            if((v & 0x80000000) == 0) {
                sharedPreferencesMigration$shouldMigrate$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        SharedPreferencesMigration.this = sharedPreferencesMigration0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SharedPreferencesMigration.this.shouldMigrate(null, this);
                    }
                };
            }
            else {
                sharedPreferencesMigration$shouldMigrate$10.label = v ^ 0x80000000;
            }
        }
        else {
            sharedPreferencesMigration$shouldMigrate$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    SharedPreferencesMigration.this = sharedPreferencesMigration0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SharedPreferencesMigration.this.shouldMigrate(null, this);
                }
            };
        }
        Object object1 = sharedPreferencesMigration$shouldMigrate$10.result;
        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(sharedPreferencesMigration$shouldMigrate$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                sharedPreferencesMigration$shouldMigrate$10.L$0 = this;
                sharedPreferencesMigration$shouldMigrate$10.label = 1;
                object1 = this.a.invoke(object0, sharedPreferencesMigration$shouldMigrate$10);
                if(object1 == object2) {
                    return object2;
                }
                sharedPreferencesMigration0 = this;
                break;
            }
            case 1: {
                sharedPreferencesMigration0 = (SharedPreferencesMigration)sharedPreferencesMigration$shouldMigrate$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(!((Boolean)object1).booleanValue()) {
            return O7.a.boxBoolean(false);
        }
        Set set0 = sharedPreferencesMigration0.f;
        l l0 = sharedPreferencesMigration0.e;
        if(set0 == null) {
            Map map0 = ((SharedPreferences)l0.getValue()).getAll();
            A.checkNotNullExpressionValue(map0, "sharedPrefs.all");
            return map0.isEmpty() ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
        }
        SharedPreferences sharedPreferences0 = (SharedPreferences)l0.getValue();
        if(!(set0 instanceof Collection) || !set0.isEmpty()) {
            for(Object object3: set0) {
                if(sharedPreferences0.contains(((String)object3))) {
                    return O7.a.boxBoolean(true);
                }
                if(false) {
                    break;
                }
            }
        }
        return O7.a.boxBoolean(false);
    }
}


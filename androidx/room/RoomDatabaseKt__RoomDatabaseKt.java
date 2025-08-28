package androidx.room;

import A1.b;
import U7.p;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;

public abstract class RoomDatabaseKt__RoomDatabaseKt {
    public static final Object useReaderConnection(RoomDatabase roomDatabase0, p p0, d d0) {
        return j.withContext(roomDatabase0.getCoroutineScope().getCoroutineContext(), new p(roomDatabase0, p0, null) {
            final p $block;
            final RoomDatabase $this_useReaderConnection;
            int label;

            {
                this.$this_useReaderConnection = roomDatabase0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.room.RoomDatabaseKt__RoomDatabaseKt.useReaderConnection.2(this.$this_useReaderConnection, this.$block, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.room.RoomDatabaseKt__RoomDatabaseKt.useReaderConnection.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = this.$this_useReaderConnection.useConnection$room_runtime_release(true, this.$block, this);
                        return object0 == object1 ? object1 : object0;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
    }

    public static final Object useWriterConnection(RoomDatabase roomDatabase0, p p0, d d0) {
        androidx.room.RoomDatabaseKt__RoomDatabaseKt.useWriterConnection.1 roomDatabaseKt__RoomDatabaseKt$useWriterConnection$10;
        if(d0 instanceof androidx.room.RoomDatabaseKt__RoomDatabaseKt.useWriterConnection.1) {
            roomDatabaseKt__RoomDatabaseKt$useWriterConnection$10 = (androidx.room.RoomDatabaseKt__RoomDatabaseKt.useWriterConnection.1)d0;
            int v = roomDatabaseKt__RoomDatabaseKt$useWriterConnection$10.label;
            if((v & 0x80000000) == 0) {
                roomDatabaseKt__RoomDatabaseKt$useWriterConnection$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return Z.useWriterConnection(null, null, this);
                    }
                };
            }
            else {
                roomDatabaseKt__RoomDatabaseKt$useWriterConnection$10.label = v ^ 0x80000000;
            }
        }
        else {
            roomDatabaseKt__RoomDatabaseKt$useWriterConnection$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return Z.useWriterConnection(null, null, this);
                }
            };
        }
        Object object0 = roomDatabaseKt__RoomDatabaseKt$useWriterConnection$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(roomDatabaseKt__RoomDatabaseKt$useWriterConnection$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                m m0 = roomDatabase0.getCoroutineScope().getCoroutineContext();
                androidx.room.RoomDatabaseKt__RoomDatabaseKt.useWriterConnection.2 roomDatabaseKt__RoomDatabaseKt$useWriterConnection$20 = new p(roomDatabase0, p0, null) {
                    final p $block;
                    final RoomDatabase $this_useWriterConnection;
                    int label;

                    {
                        this.$this_useWriterConnection = roomDatabase0;
                        this.$block = p0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.room.RoomDatabaseKt__RoomDatabaseKt.useWriterConnection.2(this.$this_useWriterConnection, this.$block, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.room.RoomDatabaseKt__RoomDatabaseKt.useWriterConnection.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                object0 = this.$this_useWriterConnection.useConnection$room_runtime_release(false, this.$block, this);
                                return object0 == object1 ? object1 : object0;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return object0;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                roomDatabaseKt__RoomDatabaseKt$useWriterConnection$10.L$0 = roomDatabase0;
                roomDatabaseKt__RoomDatabaseKt$useWriterConnection$10.label = 1;
                object0 = j.withContext(m0, roomDatabaseKt__RoomDatabaseKt$useWriterConnection$20, roomDatabaseKt__RoomDatabaseKt$useWriterConnection$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                roomDatabase0 = (RoomDatabase)roomDatabaseKt__RoomDatabaseKt$useWriterConnection$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        roomDatabase0.getInvalidationTracker().refreshAsync();
        return object0;
    }

    public static final void validateAutoMigrations(RoomDatabase roomDatabase0, androidx.room.j j0) {
        A.checkNotNullParameter(roomDatabase0, "<this>");
        A.checkNotNullParameter(j0, "configuration");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        Set set0 = roomDatabase0.getRequiredAutoMigrationSpecClasses();
        int v = j0.autoMigrationSpecs.size();
        boolean[] arr_z = new boolean[v];
        Iterator iterator0 = set0.iterator();
        while(true) {
            int v1 = -1;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            kotlin.reflect.d d0 = (kotlin.reflect.d)object0;
            int v2 = j0.autoMigrationSpecs.size() - 1;
            if(v2 >= 0) {
                while(true) {
                    if(d0.isInstance(j0.autoMigrationSpecs.get(v2))) {
                        arr_z[v2] = true;
                        v1 = v2;
                        break;
                    }
                    if(v2 - 1 < 0) {
                        break;
                    }
                    --v2;
                }
            }
            if(v1 < 0) {
                throw new IllegalArgumentException(("A required auto migration spec (" + d0.getQualifiedName() + ") is missing in the database configuration.").toString());
            }
            linkedHashMap0.put(d0, j0.autoMigrationSpecs.get(v1));
        }
        int v3 = j0.autoMigrationSpecs.size() - 1;
        if(v3 >= 0) {
            while(v3 < v && arr_z[v3]) {
                if(v3 - 1 < 0) {
                    goto label_31;
                }
                --v3;
            }
            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
        }
    label_31:
        for(Object object1: roomDatabase0.createAutoMigrations(linkedHashMap0)) {
            b b0 = (b)object1;
            if(!j0.migrationContainer.contains(b0.startVersion, b0.endVersion)) {
                j0.migrationContainer.addMigration(b0);
            }
        }
    }

    public static final void validateMigrationsNotRequired(Set set0, Set set1) {
        A.checkNotNullParameter(set0, "migrationStartAndEndVersions");
        A.checkNotNullParameter(set1, "migrationsNotRequiredFrom");
        if(!set0.isEmpty()) {
            for(Object object0: set0) {
                int v = ((Number)object0).intValue();
                if(set1.contains(v)) {
                    throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: " + v).toString());
                }
                if(false) {
                    break;
                }
            }
        }
    }

    public static final void validateTypeConverters(RoomDatabase roomDatabase0, androidx.room.j j0) {
        A.checkNotNullParameter(roomDatabase0, "<this>");
        A.checkNotNullParameter(j0, "configuration");
        Map map0 = roomDatabase0.getRequiredTypeConverterClassesMap$room_runtime_release();
        boolean[] arr_z = new boolean[j0.typeConverters.size()];
        for(Object object0: map0.entrySet()) {
            kotlin.reflect.d d0 = (kotlin.reflect.d)((Map.Entry)object0).getKey();
            for(Object object1: ((List)((Map.Entry)object0).getValue())) {
                kotlin.reflect.d d1 = (kotlin.reflect.d)object1;
                int v = j0.typeConverters.size() - 1;
                if(v >= 0) {
                    while(true) {
                        if(d1.isInstance(j0.typeConverters.get(v))) {
                            arr_z[v] = true;
                            goto label_21;
                        }
                        if(v - 1 < 0) {
                            break;
                        }
                        --v;
                    }
                }
                v = -1;
            label_21:
                if(v < 0) {
                    throw new IllegalArgumentException(("A required type converter (" + d1.getQualifiedName() + ") for " + d0.getQualifiedName() + " is missing in the database configuration.").toString());
                }
                roomDatabase0.addTypeConverter$room_runtime_release(d1, j0.typeConverters.get(v));
            }
        }
        int v1 = j0.typeConverters.size() - 1;
        if(v1 >= 0) {
            while(arr_z[v1]) {
                if(v1 - 1 < 0) {
                    return;
                }
                --v1;
            }
            throw new IllegalArgumentException("Unexpected type converter " + j0.typeConverters.get(v1) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
        }
    }
}


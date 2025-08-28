package androidx.datastore.preferences.core;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.okio.c;
import androidx.datastore.preferences.PreferencesProto.Value.ValueCase;
import androidx.datastore.preferences.g;
import androidx.datastore.preferences.j;
import androidx.datastore.preferences.l;
import androidx.datastore.preferences.m;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.Y0;
import java.io.InputStream;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import okio.n;

public final class i implements c {
    public static final i INSTANCE = null;
    public static final String fileExtension = "preferences_pb";

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public e getDefaultValue() {
        return f.createEmpty();
    }

    @Override  // androidx.datastore.core.okio.c
    public Object getDefaultValue() {
        return this.getDefaultValue();
    }

    @Override  // androidx.datastore.core.okio.c
    public Object readFrom(n n0, d d0) {
        InputStream inputStream0 = n0.inputStream();
        g g0 = androidx.datastore.preferences.c.Companion.readFrom(inputStream0);
        MutablePreferences mutablePreferences0 = f.createMutable(new androidx.datastore.preferences.core.d[0]);
        Map map0 = g0.getPreferencesMap();
        A.checkNotNullExpressionValue(map0, "preferencesProto.preferencesMap");
        for(Object object0: map0.entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            m m0 = (m)((Map.Entry)object0).getValue();
            A.checkNotNullExpressionValue(s, "name");
            A.checkNotNullExpressionValue(m0, "value");
            i.INSTANCE.getClass();
            PreferencesProto.Value.ValueCase preferencesProto$Value$ValueCase0 = m0.getValueCase();
            switch((preferencesProto$Value$ValueCase0 == null ? -1 : h.$EnumSwitchMapping$0[preferencesProto$Value$ValueCase0.ordinal()])) {
                case -1: {
                    throw new CorruptionException("Value case is null.", null, 2, null);
                }
                case 1: {
                    mutablePreferences0.set(androidx.datastore.preferences.core.g.booleanKey(s), Boolean.valueOf(m0.getBoolean()));
                    break;
                }
                case 2: {
                    mutablePreferences0.set(androidx.datastore.preferences.core.g.floatKey(s), m0.getFloat());
                    break;
                }
                case 3: {
                    mutablePreferences0.set(androidx.datastore.preferences.core.g.doubleKey(s), m0.getDouble());
                    break;
                }
                case 4: {
                    mutablePreferences0.set(androidx.datastore.preferences.core.g.intKey(s), m0.getInteger());
                    break;
                }
                case 5: {
                    mutablePreferences0.set(androidx.datastore.preferences.core.g.longKey(s), m0.getLong());
                    break;
                }
                case 6: {
                    androidx.datastore.preferences.core.c c0 = androidx.datastore.preferences.core.g.stringKey(s);
                    String s1 = m0.getString();
                    A.checkNotNullExpressionValue(s1, "value.string");
                    mutablePreferences0.set(c0, s1);
                    break;
                }
                case 7: {
                    androidx.datastore.preferences.core.c c1 = androidx.datastore.preferences.core.g.stringSetKey(s);
                    List list0 = m0.getStringSet().getStringsList();
                    A.checkNotNullExpressionValue(list0, "value.stringSet.stringsList");
                    mutablePreferences0.set(c1, s0.toSet(list0));
                    break;
                }
                case 8: {
                    androidx.datastore.preferences.core.c c2 = androidx.datastore.preferences.core.g.byteArrayKey(s);
                    byte[] arr_b = m0.getBytes().toByteArray();
                    A.checkNotNullExpressionValue(arr_b, "value.bytes.toByteArray()");
                    mutablePreferences0.set(c2, arr_b);
                    break;
                }
                case 9: {
                    throw new CorruptionException("Value not set.", null, 2, null);
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        return mutablePreferences0.toPreferences();
    }

    public Object writeTo(e e0, okio.m m0, d d0) {
        m m1;
        Map map0 = e0.asMap();
        androidx.datastore.preferences.e e1 = g.newBuilder();
        for(Object object0: map0.entrySet()) {
            androidx.datastore.preferences.core.c c0 = (androidx.datastore.preferences.core.c)((Map.Entry)object0).getKey();
            Object object1 = ((Map.Entry)object0).getValue();
            String s = c0.getName();
            if(object1 instanceof Boolean) {
                Y0 y00 = m.newBuilder().setBoolean(((Boolean)object1).booleanValue()).build();
                A.checkNotNullExpressionValue(y00, "newBuilder().setBoolean(value).build()");
                m1 = (m)y00;
            }
            else if(object1 instanceof Float) {
                Y0 y01 = m.newBuilder().setFloat(((Number)object1).floatValue()).build();
                A.checkNotNullExpressionValue(y01, "newBuilder().setFloat(value).build()");
                m1 = (m)y01;
            }
            else if(object1 instanceof Double) {
                Y0 y02 = m.newBuilder().setDouble(((Number)object1).doubleValue()).build();
                A.checkNotNullExpressionValue(y02, "newBuilder().setDouble(value).build()");
                m1 = (m)y02;
            }
            else if(object1 instanceof Integer) {
                Y0 y03 = m.newBuilder().setInteger(((Number)object1).intValue()).build();
                A.checkNotNullExpressionValue(y03, "newBuilder().setInteger(value).build()");
                m1 = (m)y03;
            }
            else if(object1 instanceof Long) {
                Y0 y04 = m.newBuilder().setLong(((Number)object1).longValue()).build();
                A.checkNotNullExpressionValue(y04, "newBuilder().setLong(value).build()");
                m1 = (m)y04;
            }
            else if(object1 instanceof String) {
                Y0 y05 = m.newBuilder().setString(((String)object1)).build();
                A.checkNotNullExpressionValue(y05, "newBuilder().setString(value).build()");
                m1 = (m)y05;
            }
            else if(object1 instanceof Set) {
                l l0 = m.newBuilder();
                androidx.datastore.preferences.i i0 = j.newBuilder();
                A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                Y0 y06 = l0.setStringSet(i0.addAllStrings(((Set)object1))).build();
                A.checkNotNullExpressionValue(y06, "newBuilder().setStringSe…                ).build()");
                m1 = (m)y06;
            }
            else {
                if(!(object1 instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: " + object1.getClass().getName());
                }
                Y0 y07 = m.newBuilder().setBytes(ByteString.copyFrom(((byte[])object1))).build();
                A.checkNotNullExpressionValue(y07, "newBuilder().setBytes(By….copyFrom(value)).build()");
                m1 = (m)y07;
            }
            e1.putPreferences(s, m1);
        }
        ((g)e1.build()).writeTo(m0.outputStream());
        return L.INSTANCE;
    }

    @Override  // androidx.datastore.core.okio.c
    public Object writeTo(Object object0, okio.m m0, d d0) {
        return this.writeTo(((e)object0), m0, d0);
    }
}


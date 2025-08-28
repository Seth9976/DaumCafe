package s0;

import android.os.PersistableBundle;

public abstract class l1 {
    public static o1 a(PersistableBundle persistableBundle0) {
        return new n1().setName(persistableBundle0.getString("name")).setUri(persistableBundle0.getString("uri")).setKey(persistableBundle0.getString("key")).setBot(persistableBundle0.getBoolean("isBot")).setImportant(persistableBundle0.getBoolean("isImportant")).build();
    }

    public static PersistableBundle b(o1 o10) {
        PersistableBundle persistableBundle0 = new PersistableBundle();
        persistableBundle0.putString("name", (o10.a == null ? null : o10.a.toString()));
        persistableBundle0.putString("uri", o10.c);
        persistableBundle0.putString("key", o10.d);
        persistableBundle0.putBoolean("isBot", o10.e);
        persistableBundle0.putBoolean("isImportant", o10.f);
        return persistableBundle0;
    }
}


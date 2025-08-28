package s0;

import android.app.Person;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

public final class o1 {
    public CharSequence a;
    public IconCompat b;
    public String c;
    public String d;
    public boolean e;
    public boolean f;

    @Override
    public boolean equals(Object object0) {
        if(!(object0 instanceof o1)) {
            return false;
        }
        String s = this.getKey();
        String s1 = ((o1)object0).getKey();
        return s != null || s1 != null ? Objects.equals(s, s1) : Objects.equals(Objects.toString(this.getName()), Objects.toString(((o1)object0).getName())) && Objects.equals(this.getUri(), ((o1)object0).getUri()) && Boolean.valueOf(this.isBot()).equals(Boolean.valueOf(((o1)object0).isBot())) && Boolean.valueOf(this.isImportant()).equals(Boolean.valueOf(((o1)object0).isImportant()));
    }

    public static o1 fromAndroidPerson(Person person0) {
        return m1.a(person0);
    }

    public static o1 fromBundle(Bundle bundle0) {
        Bundle bundle1 = bundle0.getBundle("icon");
        n1 n10 = new n1().setName(bundle0.getCharSequence("name"));
        return bundle1 == null ? n10.setIcon(null).setUri(bundle0.getString("uri")).setKey(bundle0.getString("key")).setBot(bundle0.getBoolean("isBot")).setImportant(bundle0.getBoolean("isImportant")).build() : n10.setIcon(IconCompat.createFromBundle(bundle1)).setUri(bundle0.getString("uri")).setKey(bundle0.getString("key")).setBot(bundle0.getBoolean("isBot")).setImportant(bundle0.getBoolean("isImportant")).build();
    }

    public static o1 fromPersistableBundle(PersistableBundle persistableBundle0) {
        return l1.a(persistableBundle0);
    }

    public IconCompat getIcon() {
        return this.b;
    }

    public String getKey() {
        return this.d;
    }

    public CharSequence getName() {
        return this.a;
    }

    public String getUri() {
        return this.c;
    }

    @Override
    public int hashCode() {
        String s = this.getKey();
        return s == null ? Objects.hash(new Object[]{this.getName(), this.getUri(), Boolean.valueOf(this.isBot()), Boolean.valueOf(this.isImportant())}) : s.hashCode();
    }

    public boolean isBot() {
        return this.e;
    }

    public boolean isImportant() {
        return this.f;
    }

    public String resolveToLegacyUri() {
        String s = this.c;
        if(s != null) {
            return s;
        }
        return this.a == null ? "" : "name:" + this.a;
    }

    public Person toAndroidPerson() {
        return m1.b(this);
    }

    public n1 toBuilder() {
        n1 n10 = new n1();  // 初始化器: Ljava/lang/Object;-><init>()V
        n10.a = this.a;
        n10.b = this.b;
        n10.c = this.c;
        n10.d = this.d;
        n10.e = this.e;
        n10.f = this.f;
        return n10;
    }

    public Bundle toBundle() {
        Bundle bundle0 = new Bundle();
        bundle0.putCharSequence("name", this.a);
        bundle0.putBundle("icon", (this.b == null ? null : this.b.toBundle()));
        bundle0.putString("uri", this.c);
        bundle0.putString("key", this.d);
        bundle0.putBoolean("isBot", this.e);
        bundle0.putBoolean("isImportant", this.f);
        return bundle0;
    }

    public PersistableBundle toPersistableBundle() {
        return l1.b(this);
    }
}


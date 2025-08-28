package s0;

import android.app.Person.Builder;
import android.app.Person;
import androidx.core.graphics.drawable.IconCompat;

public abstract class m1 {
    public static o1 a(Person person0) {
        n1 n10 = new n1().setName(person0.getName());
        return person0.getIcon() == null ? n10.setIcon(null).setUri(person0.getUri()).setKey(person0.getKey()).setBot(person0.isBot()).setImportant(person0.isImportant()).build() : n10.setIcon(IconCompat.createFromIcon(person0.getIcon())).setUri(person0.getUri()).setKey(person0.getKey()).setBot(person0.isBot()).setImportant(person0.isImportant()).build();
    }

    public static Person b(o1 o10) {
        Person.Builder person$Builder0 = new Person.Builder().setName(o10.getName());
        return o10.getIcon() == null ? person$Builder0.setIcon(null).setUri(o10.getUri()).setKey(o10.getKey()).setBot(o10.isBot()).setImportant(o10.isImportant()).build() : person$Builder0.setIcon(o10.getIcon().toIcon()).setUri(o10.getUri()).setKey(o10.getKey()).setBot(o10.isBot()).setImportant(o10.isImportant()).build();
    }
}


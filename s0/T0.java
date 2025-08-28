package s0;

import android.app.Notification.Builder;
import android.app.Person;
import android.os.Parcelable;

public abstract class t0 {
    public static Notification.Builder a(Notification.Builder notification$Builder0, Person person0) {
        return notification$Builder0.addPerson(person0);
    }

    public static Parcelable b(Person person0) {
        return person0;
    }
}


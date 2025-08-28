package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract.Contacts;
import java.io.FileNotFoundException;
import java.io.InputStream;

public final class w extends s {
    public static final UriMatcher e;

    static {
        UriMatcher uriMatcher0 = new UriMatcher(-1);
        w.e = uriMatcher0;
        uriMatcher0.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher0.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher0.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher0.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher0.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher0.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public w(ContentResolver contentResolver0, Uri uri0) {
        super(contentResolver0, uri0);
    }

    @Override  // com.bumptech.glide.load.data.s
    public final void a(Object object0) {
        ((InputStream)object0).close();
    }

    @Override  // com.bumptech.glide.load.data.s
    public final Object b(Uri uri0, ContentResolver contentResolver0) {
        Object object0;
        switch(w.e.match(uri0)) {
            case 3: {
                object0 = ContactsContract.Contacts.openContactPhotoInputStream(contentResolver0, uri0, true);
                break;
            }
            case 1: 
            case 5: {
                Uri uri1 = ContactsContract.Contacts.lookupContact(contentResolver0, uri0);
                if(uri1 == null) {
                    throw new FileNotFoundException("Contact cannot be found");
                }
                object0 = ContactsContract.Contacts.openContactPhotoInputStream(contentResolver0, uri1, true);
                break;
            }
            default: {
                object0 = contentResolver0.openInputStream(uri0);
            }
        }
        if(object0 == null) {
            throw new FileNotFoundException("InputStream is null for " + uri0);
        }
        return object0;
    }

    @Override  // com.bumptech.glide.load.data.s
    public Class getDataClass() {
        return InputStream.class;
    }
}


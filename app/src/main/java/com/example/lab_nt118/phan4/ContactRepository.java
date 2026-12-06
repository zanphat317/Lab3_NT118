package com.example.lab_nt118.phan4;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ContactRepository {

    private final ContactDao contactDao;
    private final LiveData<List<Contact>> allContacts;
    private final ExecutorService executorService;

    public ContactRepository(Application application) {
        AppDatabase database = AppDatabase.getDatabase(application);
        contactDao = database.contactDao();
        allContacts = contactDao.getAllContacts();
        executorService = Executors.newSingleThreadExecutor();
    }

    public LiveData<List<Contact>> getAllContacts() {
        return allContacts;
    }

    public void insert(Contact contact) {
        executorService.execute(() -> contactDao.insert(contact));
    }

    public void update(Contact contact) {
        executorService.execute(() -> contactDao.update(contact));
    }

    public void delete(Contact contact) {
        executorService.execute(() -> contactDao.delete(contact));
    }

    public void deleteAll() {
        executorService.execute(contactDao::deleteAll);
    }
}

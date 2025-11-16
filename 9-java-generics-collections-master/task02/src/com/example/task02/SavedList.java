package com.example.task02;

import java.io.*;
import java.util.AbstractList;
import java.util.ArrayList;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class SavedList<E extends Serializable> extends AbstractList<E> {
    private ArrayList<E> items;

    final private File file;

    public SavedList(File file){
        this.file = file;

        if (file.exists()){
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                items = (ArrayList<E>) ois.readObject();
            } catch (Exception e) {
                items = new ArrayList<>();
            }
        }else {
            items = new ArrayList<>();
        }
    }
    

    @Override
    public E get(int index) {
        return items.get(index);
    }

    @Override
    public E set(int index, E element) {
        E result =  items.set(index, element);
        saveToFile();
        return result;
    }

    @Override
    public int size() {
        return items.size();
    }

    @Override
    public void add(int index, E element) {
        items.add(index, element);
        saveToFile();

    }

    @Override
    public E remove(int index) {
        E result = items.remove(index);
        saveToFile();
        return  result;
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(items);
        } catch (Exception e) {

        }
    }


}

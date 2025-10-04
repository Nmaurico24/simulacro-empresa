package com.frc.isi.empresa.services.interfaces;

public interface ILookUpOrPresistService<T> {
    T getOrCreate(String key);  // key puede ser nombre, descripción, etc.
}

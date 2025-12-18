package es.cm.dam.dos.pmdm.practica14.datos;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public static final String NOMBRE_BD = "papeleria.db";
    public static final int VERSION_BD = 1;

    public DBHelper(Context context) {
        super(context, NOMBRE_BD, null, VERSION_BD);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // TODO: Crear tabla USUARIOS
        // campos: id_usuario (PK AUTOINCREMENT), usuario, contrasena, nombre

        // TODO: Crear tabla PRODUCTOS
        // campos: id_producto (PK AUTOINCREMENT), nombre, precio, descripcion

        // TODO: Crear tabla CARRITO
        // campos: id_carrito (PK AUTOINCREMENT), id_usuario (FK), id_producto (FK), cantidad

        // TODO: Insertar usuarios iniciales:
        // usuario1/contraseña1, usuario2/contraseña2 (o user1/pass1 según enunciado)

        // TODO: Insertar algunos productos de papelería de ejemplo
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // TODO: Borrar tablas si existen (DROP TABLE IF EXISTS ...) y llamar a onCreate(db)
    }
}

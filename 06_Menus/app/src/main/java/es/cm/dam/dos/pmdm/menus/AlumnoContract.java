package es.cm.dam.dos.pmdm.menus;

import android.provider.BaseColumns;

public final class AlumnoContract {

    private AlumnoContract(){}

    public static class AlumnoEntry implements BaseColumns {

        public static final String TABLE_NAME = "alumno";

        public static final String COLUMN_NOMBRE = "nombre";
        public static final String COLUMN_EDAD = "edad";
        public static final String COLUMN_CURSO = "curso";
    }
}

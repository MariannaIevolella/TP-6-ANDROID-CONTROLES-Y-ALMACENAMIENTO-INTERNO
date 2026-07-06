package OpenHelper;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.tp6_android_grupo10.Entidad.Persona;

public class OpenHelper extends SQLiteOpenHelper {
    public static String PersonasTable= "personas";
    public static String PersonasColumnaNombre= "nombre";
    public static String PersonasColumnaApellido= "apellido";
    public static String PersonasColumnaTelefono= "telefono";
    public static String PersonasColumnaTipoTelefono = "tipoTelefono";
    public static String PersonasColumnaEmail= "email";
    public static String PersonasColumnaTipoEmail = "tipoEmail";
    public static String PersonasColumnaDireccion= "direccion";
    public static String PersonasColumnaFechaNacimiento= "fechaNacimiento";
    public static String PersonasColumnaEstudios = "estudios";
    public static String PersonasColumnaIntereses = "intereses";
    public static String PersonasColumnaRecibeInfo = "recibeInfo";
    public OpenHelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
    super(context, name, factory, version);
    }
    public static final String PersonasCreacionTable =
            "CREATE TABLE IF NOT EXISTS personas (" +
                    "_ID INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nombre TEXT," +
                    "apellido TEXT," +
                    "telefono TEXT," +
                    "tipoTelefono TEXT," +
                    "email TEXT," +
                    "tipoEmail TEXT," +
                    "direccion TEXT," +
                    "fechaNacimiento TEXT, " +
                    "estudios TEXT, " +
                    "intereses TEXT, " +
                    "recibeInfo TEXT)";



    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = (PersonasCreacionTable);
        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS personas");
        onCreate(db);
    }

    public void abrir(){this.getWritableDatabase();}
    public void cerrar(){this.close();}

    //método insertar registros en la tabla
    public void insertarRegistro(Persona p){
        ContentValues valores = new ContentValues();
        valores.put(PersonasColumnaNombre, p.getNombre());
        valores.put(PersonasColumnaApellido, p.getApellido());
        valores.put(PersonasColumnaTelefono, p.getTelefono());
        valores.put(PersonasColumnaTipoTelefono, p.getTipoTelefono());
        valores.put(PersonasColumnaEmail, p.getEmail());
        valores.put(PersonasColumnaTipoEmail, p.getTipoEmail());
        valores.put(PersonasColumnaDireccion, p.getDireccion());
        valores.put(PersonasColumnaFechaNacimiento, p.getFechaNacimiento());
        valores.put(PersonasColumnaEstudios, p.getEstudios());
        valores.put(PersonasColumnaIntereses, p.getIntereses());
        valores.put(PersonasColumnaRecibeInfo, p.getRecibeInfo());
        this.getWritableDatabase().insert(PersonasTable, null, valores);
        this.close();
    }


    public Cursor obtenerContactoPorId(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM personas WHERE _ID = ?",
                new String[]{String.valueOf(id)}
        );
    }

    public boolean existeContacto(String nombre, String apellido, String telefono) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM personas WHERE nombre=? AND apellido=? AND telefono=?",
                new String[]{nombre, apellido, telefono}
        );

        boolean existe = cursor.getCount() > 0;
        cursor.close();

        return existe;
    }


}
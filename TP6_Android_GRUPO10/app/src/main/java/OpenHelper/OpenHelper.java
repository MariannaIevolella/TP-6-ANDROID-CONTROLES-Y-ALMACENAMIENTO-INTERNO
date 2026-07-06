package OpenHelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class OpenHelper extends SQLiteOpenHelper {


    public OpenHelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
    super(context, name, factory, version);
    }
    public static final String PersonasCreacionTable =
            "CREATE TABLE IF NOT EXISTS personas (" +
                    "ID INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nombre TEXT," +
                    "apellido TEXT," +
                    "telefono TEXT," +
                    "email TEXT," +
                    "direccion TEXT," +
                    "fechaNacimiento TEXT)";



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
}
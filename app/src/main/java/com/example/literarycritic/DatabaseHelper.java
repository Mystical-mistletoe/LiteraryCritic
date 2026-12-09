package com.example.literarycritic;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "book_literary_critic.db";
    private static final String TABLE_BOOKS = "books";
    private static final int DB_VERSION = 3;
    private static final String TABLE_USERS = "users";
    private static final String BOOK_COLUMNS =
            "_id, title, author, genre, year, " +
                    "pages, status, description, " +
                    "created_at";


    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USERS + " ("
                + "_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "username TEXT NOT NULL UNIQUE COLLATE NOCASE, "
                + "password_hash TEXT NOT NULL, "
                + "created_at INTEGER NOT NULL)");

        db.execSQL("CREATE TABLE " + TABLE_BOOKS + " ("
                + "_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "title TEXT NOT NULL, "
                + "author TEXT NOT NULL, "
                + "genre TEXT, "
                + "year INTEGER NOT NULL DEFAULT 0, "
                + "pages INTEGER NOT NULL DEFAULT 0, "
                + "status INTEGER NOT NULL DEFAULT 0, "
                + "description TEXT, "
                + "created_at INTEGER NOT NULL)"
        );
    }
    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        // включение внешних ключей, чтобы при удалении книги удалялись ее рецензии.
        db.setForeignKeyConstraintsEnabled(true);
    }
    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }
    public long registerUser(String username, String password)
    {
        String name = username == null ? "" : username.trim();
        ContentValues values = new ContentValues();
        values.put("username", name);
        values.put("password_hash", hashPassword(password));
        values.put("created_at", System.currentTimeMillis());
        return getWritableDatabase().insert(TABLE_USERS, null, values);
    }

    public long login(String username, String password)
    {
        String name = username == null ? "" : username.trim();
        Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT _id, password_hash FROM " + TABLE_USERS + " WHERE username = ?",
                new String[]{name});
        try {
            if (cursor.moveToFirst()) {
                String savedHash = cursor.getString(1);
                if (savedHash.equals(hashPassword(password))) {
                    return cursor.getLong(0);
                }
            }
            return 0;
        } finally {
            cursor.close();
        }
    }
    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(
                    (password == null ? "" : password).getBytes("UTF-8"));
            StringBuilder result = new StringBuilder();
            for (byte b : bytes) {
                result.append(String.format("%02x", b));
            }
            return result.toString();
        }
        catch (Exception e)
        {
            return "";
        }
    }

    //создание начальных пользователей
    public void seedDemoData() {
        if (countRows(TABLE_USERS) == 0) {
            registerUser("KATE", "12345678");
            registerUser("OMEL", "12345678");
        }


        if (countRows(TABLE_BOOKS) == 0) {
            Book book = new Book("Я хочу в школу", "Жвалевский и Пастернак");
            book.setGenre("Фантастика, сказка");
            book.setYear(2012);
            book.setPages(480);
            book.setStatus(Book.STATUS_READ);
            book.setDescription("Это фантастика, сказка и небывальщина. " +
                    "В этой книге вы не встретите инопланетян," +
                    " Бабу-ягу или, на худой конец, " +
                    "говорящих животных. Зато познакомитесь с" +
                    " удивительной школой, в которую ученики " +
                    "по утрам бегут с одной мыслью: «Поскорее " +
                    "бы!» В ней исполняются самые смелые мечты " +
                    "— от полета на воздушном шаре до путешествия " +
                    "на Эльбрус. В ней нет привычных «предметов» и " +
                    "«параллелей», но есть куча проектов и братство " +
                    "единомышленников. Словом, чудо, а не школа. " +
                    "Однако, как всякое чудо, оно очень хрупко. " +
                    "И в один непрекрасный день ученикам приходится " +
                    "встать грудью на защиту своей мечты.");
            addBook(book);
            Book girlFromEarth = new Book("Девочка с Земли", "Кир Булычёв");
            girlFromEarth.setGenre("Научная фантастика, детская литература");
            girlFromEarth.setYear(1974);
            girlFromEarth.setPages(240);
            girlFromEarth.setStatus(Book.STATUS_READ);
            girlFromEarth.setDescription("Повесть о девочке из будущего. " +
                    "Алиса Селезнёва, дочь знаменитого капитана «Пегаса», " +
                    "прилетает из конца XXI века в гости к прабабушке — " +
                    "в 1974 год. Ей предстоит познакомиться с миром, " +
                    "где космос пока остаётся мечтой, заполучить " +
                    "космический корабль и вместе с эльфийским " +
                    "астронавтом Риэлом отправиться в путешествие " +
                    "через пространства и времена. А ещё — столкнуться " +
                    "с авантюристом Могустовым, который мечтает " +
                    "присвоить чужое имущество и заполучить в свои руки " +
                    "редкую книгу о Шахерезаде и эльфах. Приключение, " +
                    "в котором встретились сказка и научная фантастика, " +
                    "а заодно — прошлое и будущее.");
            addBook(girlFromEarth);

            Book throughMirrors = new Book("Сквозь зеркала", "Кристель Дабо");
            throughMirrors.setGenre("Фэнтези");
            throughMirrors.setYear(2013);
            throughMirrors.setPages(512);
            throughMirrors.setStatus(Book.STATUS_READ);
            throughMirrors.setDescription("Первая книга цикла «Путешественница сквозь миры». " +
                    "Офелия — дочь знатной семьи зеркальщиков из Анконии. " +
                    "Она умеет путешествовать сквозь зеркала и читать " +
                    "прошлое предметов, стоит лишь к ним прикоснуться. " +
                    "Но её совсем не радует весть о том, что теперь она " +
                    "обещана в жёны Ториэлю — наследнику клана Полынь " +
                    "из соседнего полюса Аркадии, где правит недоверие " +
                    "и семейные узы крепче законов. Вместе со своей " +
                    "любимицей — духом-компаньоном Береном — Офелии " +
                    "предстоит пройти через чужой враждебный мир, где " +
                    "за каждом зеркале может скрываться ловушка, а за " +
                    "каждым знакомым — предатель. И постараться раскрыть " +
                    "тайну, из-за которой её семье грозит гибель.");
            addBook(throughMirrors);
        }
    }

    //сколько строк в таблице
    private int countRows(String table) {
        Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT COUNT(*) FROM " + table, null);
        try {
            return cursor.moveToFirst() ? cursor.getInt(0) : 0;
        } finally {
            cursor.close();
        }
    }

    public List<Book> getBooks() {
        List<Book> books = new ArrayList<>();

        Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT " + BOOK_COLUMNS + " FROM " + TABLE_BOOKS
                        + " ORDER BY created_at DESC, _id DESC",
                null);

        try {
            while (cursor.moveToNext()) {
                Book book = readBook(cursor);
                loadRating(book);
                books.add(book);
            }
        } finally {
            cursor.close();
        }
        return books;
    }

    public Book getBook(long bookId) {
        Cursor cursor = getReadableDatabase().rawQuery(
                "SELECT " + BOOK_COLUMNS + " FROM " + TABLE_BOOKS
                        + "  WHERE _id = ?",
                    new String[]{String.valueOf(bookId)});
        try {
            while (cursor.moveToFirst()) {
                Book book = readBook(cursor);
                loadRating(book);
                return book;
            }
            return null;
        } finally {
            cursor.close();
        }
    }

    //средняя оценка и кол-во рецензий одной книги
    private void loadRating(Book book) {

    }

    private Book readBook(Cursor cursor) {
        Book book = new Book();
        book.setId(cursor.getLong(cursor.getColumnIndexOrThrow("_id")));
        book.setTitle(cursor.getString(cursor.getColumnIndexOrThrow("title")));
        book.setAuthor(cursor.getString(cursor.getColumnIndexOrThrow("author")));
        book.setGenre(cursor.getString(cursor.getColumnIndexOrThrow("genre")));
        book.setYear(cursor.getInt(cursor.getColumnIndexOrThrow("year")));
        book.setPages(cursor.getInt(cursor.getColumnIndexOrThrow("pages")));
        book.setStatus(cursor.getInt(cursor.getColumnIndexOrThrow("status")));
        book.setDescription(cursor.getString(cursor.getColumnIndexOrThrow("description")));
        book.setCreatedAt(cursor.getLong(cursor.getColumnIndexOrThrow("created_at")));
        return book;
    }

    public long addBook(Book book) {
        ContentValues values = bookValues(book);
        values.put("created_at", System.currentTimeMillis());
        return getWritableDatabase().insert(TABLE_BOOKS, null, values);
    }

    private ContentValues bookValues(Book book) {
        ContentValues values = new ContentValues();
        values.put("title", book.getTitle());
        values.put("author", book.getAuthor());
        values.put("genre", book.getGenre());
        values.put("year", book.getYear());
        values.put("pages", book.getPages());
        values.put("status", book.getStatus());
        values.put("description", book.getDescription());
        return values;
    }


}

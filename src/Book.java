import java.util.Scanner;

/**
 * Класс Book представляет одну книгу в библиотеке.
 * Содержит основные атрибуты книги и проверки корректности вводимых данных.
 */
public class Book {
    private String title;
    private long id;
    private String author;
    private int year;
    private String genre;

    // Конструктор по умолчанию
    public Book(){}

    //Сеттеры
    public void setTitle(String title){
        this.title = title;
    }

    /**
     * Устанавливает уникальный ID книги.
     * Проверяет, что ID состоит из 5 цифр и не отрицателен.
     */
    public void setId(long id) {
        String idStr = String.valueOf(id);
        if (id < 0) throw new IllegalArgumentException("Ошибка: id не может быть отрицательным");
        if (idStr.length() != 5) throw new IllegalArgumentException("Ошибка: id должно содержать 5 цифр");
        this.id = id;
    }

    /**
     * Устанавливает автора книги.*/
    public void setAuthor(String author){
        this.author = author;
    }

    /**
     * Устанавливает год издания книги.
     * Проверяет, что год положительный и не превышает 2025.
     */
    public void setYear(int year){
        Scanner in = new Scanner(System.in);
        boolean good = false;
        while(!good) {
            if (year < 1) {
                System.out.println("Ошибка: год издания не может быть отрицательным или равным нулю. Попробуйте заново.");
                year = in.nextInt();
                in.nextLine();
            }
            else if(year > 2025){
                System.out.println("Ошибка: год издания не может превышать 2025 год.");
                year = in.nextInt();
                in.nextLine();
            }
            else{
                this.year = year;
                good = true;

            }
        }
    }

    /**
     * Устанавливает жанр книги.
     */
    public void setGenre(String genre){
        this.genre = genre;
    }

    //Геттеры
    public String getTitle(){
        return title;
    }
    public long getId(){
        return id;
    }
    public String getAuthor(){
        return author;
    }
    public int getYear(){
        return year;
    }
    public String getGenre(){
        return genre;
    }
}





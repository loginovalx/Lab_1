import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import  java.io.FileReader;

/**
 * Класс Library управляет коллекцией книг.
 * Реализует функции добавления, редактирования, поиска и работы с файлами.
 */
public class Library {
    Scanner in = new Scanner(System.in);
    private ArrayList<Book> lib = new ArrayList<Book>();

    /**
     * Проверка и установка ID книги с обработкой ошибок.
     */
    private void idAddChange(Book book)
    {
        while (true) {
            System.out.println("Введите уникальное id книги (5 цифр):");
            if (in.hasNextLong()) {
                long id = in.nextLong();
                try {
                    book.setId(id);
                    break; // ввод корректный — выходим из цикла
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else {
                System.out.println("Ошибка: введите число.");
                in.next(); // очищаю неверный ввод
            }
        }
    }

    /**
     * Проверка и установка года издания книги с обработкой ошибок.
     */
    private void yearAddChange(Book book){
        while (true) {
            System.out.println("Введите год издания книги:");
            if (in.hasNextInt()) {
                try {
                    book.setYear(in.nextInt());
                    break; // ввод корректный — выходим из цикла
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else {
                System.out.println("Ошибка: введите корректный год.");
                in.next(); // очищаю неверный ввод
            }
        }
    }

    // Добавление книги в список
    private void addBookToArray(Book value){
        lib.add(value);
    }

    /**
     * Добавление новой книги через консольный ввод.
     */
    public void addBook() {
        Book book = new Book();

        System.out.println("Введите название книги:");
        book.setTitle(in.nextLine());

        // Ввод и проверка ID
        idAddChange(book);
        in.nextLine();

        //Ввод автора
        System.out.println("Введите автора книги:");
        book.setAuthor(in.nextLine());

        // Ввод и проверка года
        yearAddChange(book);
        in.nextLine();

        // Ввод жанра
        System.out.println("Введите жанр книги:");
        book.setGenre(in.nextLine());

        addBookToArray(book);
    }







    /**
     * Поиск индекса книги по её ID.
     * @return индекс книги в списке или -1, если не найдена.
     */
    public int findBookIndex(int id) {
        for (int i = 0; i < lib.size(); i++) {
            if (lib.get(i).getId() == id)  {
                return i;
            }
        }
            return -1;
    }

    /**
     * Редактирование информации о книге по её индексу.
     */
    public void changeBookInfo(int index){
        if(index == -1){
            System.out.println("Книги с таким id не найдено.");
        }
        else {
            boolean editmenu = true; //сделаю цикл, чтобы не вылетало сразу из меню редактирования
            while (editmenu) {
                System.out.println("Меню редактирования книги " +"'" + lib.get(index).getTitle() + "'");
                System.out.println("Что вы хотите изменить?");
                System.out.println("1. Название книги");
                System.out.println("2. id книги");
                System.out.println("3. Автора книги");
                System.out.println("4. Год издания книги");
                System.out.println("5. Жанр книги");
                System.out.println("0. Выйти из меню редактирования");
                System.out.println("Введите номер команды:");
                int change = in.nextInt();
                in.nextLine();
                switch (change) {
                    case 0:
                        System.out.println("Книга успешно отредактирована");
                        System.out.println("Выход из меню...");
                        editmenu = false;
                        break;

                    case 1:
                        System.out.println("Введите новое название книги:");
                        lib.get(index).setTitle(in.nextLine());
                        System.out.println("Название книги успешно изменено. Перехожу в меню редактирования книги");
                        break;

                    case 2:
                        idAddChange(lib.get(index));
                        System.out.println("Название книги успешно изменено. Перехожу в меню редактирования книги");
                        break;

                    case 3:
                        System.out.println("Введите нового автора книги:");
                        lib.get(index).setAuthor(in.nextLine());
                        break;

                    case 4:
                        yearAddChange(lib.get(index));
                        break;

                    case 5:
                        System.out.println("Введите новый жанр книги:");
                        lib.get(index).setGenre(in.nextLine());
                        break;

                    default:
                        System.out.println("Некорректный пункт меню.");
                }
            }
        }
    }


    /**
     * Вывод списка всех книг библиотеки.
     */
    public void get_lib()
    {
        if(lib.isEmpty())
        {
            System.out.println("Список книг пустой...");
        }
        else {
            System.out.println("Список книг:");
            for (int i = 0; i < lib.size(); i++) {
                System.out.print("книга " + "№" + i + ".  ");
                System.out.print("название: " + "'" + lib.get(i).getTitle() + "'" + ";  ");
                System.out.print("id: " + lib.get(i).getId() + ";  ");
                System.out.print("автор: " + lib.get(i).getAuthor() + ";  ");
                System.out.print("год издания: " + lib.get(i).getYear() + ";  ");
                System.out.print("жанр: " + lib.get(i).getGenre() + "." + "\n");
            }
        }
    }

    // Печать одной книги по индексу
    private void printBook(int index){
        System.out.println("Информация о книге:");
        System.out.println("Название: " + "'" + lib.get(index).getTitle() + "'" + ";");
        System.out.println("id: " + lib.get(index).getId() + ";");
        System.out.println("Автор: " + lib.get(index).getAuthor() + ";");
        System.out.println("Год издания: " + lib.get(index).getYear() + ";");
        System.out.println("Жанр: " + lib.get(index).getGenre() + ".");
        System.out.println();
    }

    /**
     * Поиск книги по ID и вывод информации о ней.
     */
    public void findBook(int id)
    {
        int index = findBookIndex(id);
        if(index == -1)
        {
            System.out.println("Книга с id == " + id + " не найдена.");
        }
        else{
            printBook(index);
        }
    }

    /**
     * Сохранение списка книг в файл.
     */
    public void saveToFile(String filename) {
        try {
            FileWriter writer = new FileWriter(filename);
            for (Book b : lib) {
                writer.write(
                        b.getTitle() + ";  " +
                                b.getId() + ";  " +
                                b.getAuthor() + ";  " +
                                b.getYear() + ";  " +
                                b.getGenre() + "\n"
                );
            }
            writer.close();
            System.out.println("Данные сохранены в файл: " + filename);
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении файла.");
        }
    }

    /**
     * Меню поиска книги по различным атрибутам.
     */
    public void attribute() {
        System.out.println("___Меню поиска книги по атрибутам___");
        System.out.println("1. Найти книгу по названию");
        System.out.println("2. Найти книгу по автору");
        System.out.println("3. Найти книгу по году издания");
        System.out.println("4. Найти книгу по жанру");
        System.out.println("0. Выйти из меню поиска");
        System.out.println("Поиск книги по id осуществляется в меню библиотеки (пункт 4).");
        System.out.println("Введите номер команды:");
        int find = in.nextInt();
        in.nextLine(); // очистка буфера

        boolean found = false; // чтобы потом сказать, если ничего не нашли

        switch (find) {
            case 0:
                System.out.println("Выход из поиска...");
                break;

            case 1:
                System.out.println("Введите название книги:");
                String title = in.nextLine();
                for (int i = 0; i < lib.size(); i++) {
                    if (lib.get(i).getTitle().equalsIgnoreCase(title)) {
                        printBook(i);
                        found = true;
                    }
                }
                break;

            case 2:
                System.out.println("Введите автора:");
                String author = in.nextLine();
                for (int i = 0; i < lib.size(); i++) {
                    if (lib.get(i).getAuthor().equalsIgnoreCase(author)) {
                        printBook(i);
                        found = true;
                    }
                }
                break;

            case 3:
                System.out.println("Введите год издания:");
                int year = in.nextInt();
                for (int i = 0; i < lib.size(); i++) {
                    if (lib.get(i).getYear() == year) {
                        printBook(i);
                        found = true;
                    }
                }
                break;

            case 4:
                System.out.println("Введите жанр:");
                String genre = in.nextLine();
                for (int i = 0; i < lib.size(); i++) {
                    if (lib.get(i).getGenre().equalsIgnoreCase(genre)) {
                        printBook(i);
                        found = true;
                    }
                }
                break;

            default:
                System.out.println("Неверный пункт меню.");
                break;
        }

        if (!found && find != 0) {
            System.out.println("Книг по данному запросу не найдено.");
        }
    }

    /**
     * Загрузка книг из текстового файла.
     */
    public void loadFromFile(String filename) {
        try {
            FileReader fr = new FileReader(filename);
            Scanner fileScanner = new Scanner(fr);
            lib.clear(); // очищаем библиотеку перед загрузкой

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(";");
                Book book = new Book();
                if (parts.length < 5) continue;
                String title = parts[0].trim();
                book.setTitle(title);
                int id = Integer.parseInt(parts[1].trim());
                book.setId(id);
                String author = parts[2].trim();
                book.setAuthor(author);
                int year = Integer.parseInt(parts[3].trim());
                book.setYear(year);
                String genre = parts[4].trim();
                book.setGenre(genre);
                addBookToArray(book);
            }

            fileScanner.close();
            fr.close();
            System.out.println("Данные успешно загружены из файла: " + filename);
        } catch (Exception e) {
            System.out.println("Ошибка при загрузке файла.");
        }
    }
}









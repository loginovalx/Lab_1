import java.util.Scanner;

/**
 * Главный класс программы.
 * Реализует текстовое меню для взаимодействия с пользователем.
 */
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Library lib = new Library();
        boolean play = true; //true до момента, пока user на нажмет кнопку выход

        while (play) {
            System.out.println("_____Меню библиотеки_____");
            System.out.println("1. Добавить книгу");
            System.out.println("2. Редактировать книгу");
            System.out.println("3. Вывести список книг");
            System.out.println("4. Найти книгу");
            System.out.println("5. Сохранить в файл");
            System.out.println("6. Загрузить из файла");
            System.out.println("7. Поиск книги по атрибутам");
            System.out.println("0. Выйти");
            System.out.println("Введите номер команды:");
            int choose = in.nextInt(); //кнопка, отвечающая за выбор действоия(от 0 до 7)

            switch (choose) {
                case 0:
                    play = false;
                    System.out.println("Выход из программы...");
                    break;

                case 1:
                    boolean play1 = true;
                    in.nextLine();
                    while (play1) {
                        lib.addBook();
                        System.out.println("Книга успешно добавлена.");
                        System.out.println("Нужно ли добавить ещё книгу? (Y/N)");
                        if (in.nextLine().equalsIgnoreCase("N")) {
                            play1 = false;
                        }
                    }
                    break;

                case 2:
                    boolean play2 = true;
                    in.nextLine();
                    while (play2) {
                        System.out.println("Введите уникальное id книги для редактирования (5 цифр слитно): ");
                        int index = lib.findBookIndex(in.nextInt());
                        lib.changeBookInfo(index);
                        System.out.println("Нужно ли отредактровать другую книгу? (Y/N)");
                        in.nextLine();
                        if (in.nextLine().equalsIgnoreCase("N")) {
                            play2 = false;
                        }

                    }
                    break;

                case 3:
                    in.nextLine();
                    lib.get_lib();
                    System.out.println("Для выхода в меню нажмите Enter.");
                    in.nextLine();
                    break;

                case 4:
                    boolean play3 = true;
                    while (play3) {
                        System.out.println("Введите уникальное id книги для поиска(5 цифр слитно): ");
                        lib.findBook(in.nextInt());
                        in.nextLine();
                        System.out.println("Нужно ли найти другую книгу? (Y/N)");
                        if (in.nextLine().equalsIgnoreCase("N")) {
                            play3 = false;
                        }
                    }
                    break;

                case 5:
                    in.nextLine();
                    System.out.println("Введите имя файла для сохранения (например: library.txt):");
                    String filename = in.nextLine();
                    lib.saveToFile(filename);
                    break;

                case 6:
                    in.nextLine();
                    System.out.println("Введите имя файла для загрузки (например: library.txt):");
                    String loadFile = in.nextLine();
                    lib.loadFromFile(loadFile);
                    break;

                case 7:
                    in.nextLine();
                    lib.attribute();
                    System.out.println("Для выхода в меню нажмите Enter.");
                    in.nextLine();
                    break;

                default:
                    System.out.println("Некорректный пункт меню.");


            }
        }
        in.close();
    }
}

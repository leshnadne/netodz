//Импорт
import java.util.Scanner;
import ru.netology.service.CustomsService;

public class Main{

    //Разделитель
    public static void divider(){
        System.out.println("_______________________");
    }
    //Пробел 
    public static void space(){
        System.out.println();
    }

    //Мейн
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        divider();
        space();
        System.out.println("Калькулятор пошлины ");
        System.out.println("Здравствуйте!)");

        divider();
        space();
        System.out.print("Введите цену товара (в руб.): ");
        int priceInput = scanner.nextInt();

        divider();
        space();
        System.out.print("Введите вес товара (в кг): ");
        int weightInput = scanner.nextInt();

        double x = CustomsService.calculateCustoms(priceInput, weightInput);

        divider();
        space();
        System.out.println("Размер пошлины составит: " + (int)x + " руб.");
        space();

        scanner.close();

    }
}
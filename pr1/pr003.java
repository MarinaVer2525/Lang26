//Возникновение и перехват исключения ArrayIndexOutOfBoundsException
public class pr003 {
    public static void main(String [] args) {
        int[] nums =  new int[4];
        try {
            System.out.println("Перед генерацией исключения");
            //Генериируем исключение, связанное с выходом за границы массива
            nums[2] = 10;
            System.out.println("Неотображаемая строка");
        }
        catch (ArrayIndexOutOfBoundsException exc) {
            //Перехват исключения
            System.out.println("Попытка обращения за пределы границ массива");
        }
        System.out.println("Выполнение программы после catch");
    }
}
